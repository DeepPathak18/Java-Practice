
class MyThread1 extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 1: " + i);
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("Thread 1 finished.");
    }
}

class MyThread2 implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 2: " + i);
            try {
                Thread.sleep(700); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
        System.out.println("Thread 2 finished.");
    }
}

public class SimpleThreadExample {
    public static void main(String[] args) {
        System.out.println("Main thread started...\n");

        // Create threads
        MyThread1 t1 = new MyThread1();
        Thread t2 = new Thread(new MyThread2());

        // Start threads
        t1.start();
        t2.start();

        // Main thread waits for both to finish
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nMain thread finished.");
    }
}
