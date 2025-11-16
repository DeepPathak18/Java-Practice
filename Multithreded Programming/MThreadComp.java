import java.util.*;
import java.util.concurrent.*;

class CompTsk implements Callable<String> {
    private final String dat;

    public CompTsk(String dat) {
        this.dat = dat;
    }

    @Override
    public String call() {
        StringBuilder sb = new StringBuilder();
        int cnt = 1;
        for (int i = 1; i <= dat.length(); i++) {
            if (i < dat.length() && dat.charAt(i) == dat.charAt(i - 1)) {
                cnt++;
            } else {
                sb.append(dat.charAt(i - 1)).append(cnt);
                cnt = 1;
            }
        }
        return sb.toString();
    }
}

public class MThreadComp {

    public static List<String> split(String dat, int chnks) {
        List<String> prts = new ArrayList<>();
        int sz = dat.length() / chnks;
        for (int i = 0; i < chnks; i++) {
            int st = i * sz;
            int en = (i == chnks - 1) ? dat.length() : (i + 1) * sz;
            prts.add(dat.substring(st, en));
        }
        return prts;
    }

    public static void main(String[] args) throws Exception {
        String dat = "AAAABBBCCDAAAAAEEEFFGGGGGGGGHHHIIIIJ" +
                     "KKKLLLLMMMMMNNNNN" +
                     "OOOOOOOOOOPPPPPPPPPQQQQQQQQQ";

        int nThrds = 4;
        ExecutorService exec = Executors.newFixedThreadPool(nThrds);

        List<String> chnks = split(dat, nThrds);
        List<Future<String>> res = new ArrayList<>();
        long sTime = System.currentTimeMillis();

        for (String chnk : chnks) {
            res.add(exec.submit(new CompTsk(chnk)));
        }

        StringBuilder compRes = new StringBuilder();
        for (Future<String> f : res) {
            compRes.append(f.get());
        }

        long eTime = System.currentTimeMillis();
        exec.shutdown();

        System.out.println("Original Data: " + dat);
        System.out.println("Compressed Data: " + compRes.toString());
        System.out.println("Time Taken with " + nThrds + " threads: " + (eTime - sTime) + " ms");

        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
