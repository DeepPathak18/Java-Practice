import java.util.*;
import java.util.concurrent.*;

class LBoard {
    private final ConcurrentSkipListMap<Integer, Set<String>> brd = 
        new ConcurrentSkipListMap<>(Collections.reverseOrder());

    public void addScore(String usr, int scr) {
        brd.compute(scr, (k, v) -> {
            if (v == null) v = ConcurrentHashMap.newKeySet();
            v.add(usr);
            return v;
        });

        if (brd.size() > 10) {
            brd.pollLastEntry();
        }
    }

    public void show() {
        System.out.println("\n=== Leaderboard (Top 10) ===");
        int rk = 1;
        for (Map.Entry<Integer, Set<String>> e : brd.entrySet()) {
            for (String usr : e.getValue()) {
                System.out.println("#" + rk + " " + usr + " → " + e.getKey());
                rk++;
                if (rk > 10) return;
            }
        }
    }
}

class Cdr implements Runnable {
    private final LBoard lb;
    private final String nm;
    private final Random rnd = new Random();

    public Cdr(LBoard lb, String nm) {
        this.lb = lb;
        this.nm = nm;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int scr = rnd.nextInt(1000);
                lb.addScore(nm, scr);
                Thread.sleep(rnd.nextInt(2000));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class LBoardApp {
    public static void main(String[] args) {
        LBoard lb = new LBoard();
        ExecutorService exec = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 5; i++) {
            exec.execute(new Cdr(lb, "Coder" + i));
        }

        Timer tmr = new Timer();
        tmr.schedule(new TimerTask() {
            @Override
            public void run() {
                lb.show();
            }
        }, 0, 3000);
        
        System.out.println("24CE095_Deep Pathak");
    }
}
