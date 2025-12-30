package PerformanceTestAutomation;



import java.io.FileNotFoundException;


import com.opencsv.exceptions.CsvValidationException;

public class payloadParser {
	  public static void main(String[] args) throws CsvValidationException, FileNotFoundException {
		  
		  Thread sleepingThread = new Thread(() -> {
	            try {
	                System.out.println("Thread is going to sleep...");
	                Thread.sleep(5000); // Thread sleeps for 5 seconds
	                System.out.println("Thread woke up naturally.");
	            } catch (InterruptedException e) {
	                System.out.println("Thread was interrupted during sleep.");
	            }
	        });

	        // Start the thread
	        sleepingThread.start();

	        // Wait a moment before interrupting the sleeping thread
	        try {
	            Thread.sleep(2000); // Main thread sleeps for 2 seconds
	        } catch (InterruptedException e) {
	            System.out.println("Main thread was interrupted.");
	        }

	        // Interrupt the sleeping thread while it's still sleeping
	        System.out.println("Main thread is interrupting the sleeping thread.");
	        sleepingThread.interrupt();
	    }
		         
	    }
