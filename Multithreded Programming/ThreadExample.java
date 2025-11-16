class NumberThread extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Number: " + i);
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            System.out.println("NumberThread interrupted!");
        }
    }
}
class AlphabetRunnable implements Runnable {
    public void run() {
        try {
            for (char ch = 'A'; ch <= 'E'; ch++) {
                System.out.println("Alphabet: " + ch);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("AlphabetRunnable interrupted!");
        }
    }
}
public class ThreadExample
 {
    public static void main(String[] args) {
        NumberThread t1 = new NumberThread();
        Thread t2 = new Thread(new AlphabetRunnable());
        t1.start();
        t2.start();
        System.out.println("24CE095-Deep Pathak");
    }
}
