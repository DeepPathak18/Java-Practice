public class JoinExample {
    public static void main(String[] args) {
        System.out.println("Main thread started.");

        Thread dataProcessingThread = new Thread(() -> {
            System.out.println("Data processing started...");
            try {
                // Simulate a long task
                Thread.sleep(3000); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Data processing finished.");
        });

        dataProcessingThread.start();

        // try {
        //     // The main thread will now wait here until dataProcessingThread is finished.
        //     dataProcessingThread.join(); 
        // } catch (InterruptedException e) {
        //     e.printStackTrace();
        // }

        System.out.println("Main thread finished.");
    }
}