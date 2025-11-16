import java.io.*;

class LineCnt extends Thread {
    private String fName;

    public LineCnt(String fName) {
        this.fName = fName;
    }

    @Override
    public void run() {
        int lCount = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fName))) {
            while (br.readLine() != null) {
                lCount++;
            }
            System.out.println(Thread.currentThread().getName() + " → " + fName + " has " + lCount + " lines.");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fName);
        } catch (IOException e) {
            System.out.println("Error reading file: " + fName);
        }
    }
}

public class MFR_App {
    public static void main(String[] args) {
        // Create dummy files for testing purposes
        try {
            new PrintWriter("f1.txt").append("line 1\nline 2").close();
            new PrintWriter("f2.txt").append("a\nb\nc\nd").close();
            new PrintWriter("f3.txt").append("single line").close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        LineCnt th1 = new LineCnt("f1.txt");
        LineCnt th2 = new LineCnt("f2.txt");
        LineCnt th3 = new LineCnt("f3.txt");

        th1.setName("Proc-1");
        th2.setName("Proc-2");
        th3.setName("Proc-3");

        th1.start();
        th2.start();
        th3.start();

        try {
            th1.join();
            th2.join();
            th3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All file processing completed.");
        System.out.println("\n\n24CE095_Deep Pathak");
    }
}
