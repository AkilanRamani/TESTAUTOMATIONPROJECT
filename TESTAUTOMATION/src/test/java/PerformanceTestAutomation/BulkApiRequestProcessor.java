package PerformanceTestAutomation;

public class BulkApiRequestProcessor {
	 public static void main(String[] args) {
		
	
    Thread thread = new Thread(() -> {
        try {
            System.out.println("Thread started and going to sleep for 5 seconds.");
            Thread.sleep(5000);  // Simulate a blocking operation
            System.out.println("Thread woke up normally.");
        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted! Exception caught: " + e);
        }
    });

    thread.start();  // Start the thread

    // Interrupt the thread after a short delay
    try {
        Thread.sleep(2000);  // Main thread waits for 2 seconds
        System.out.println("Interrupting the sleeping thread...");
        thread.interrupt();  // Interrupt the other thread
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}
}
