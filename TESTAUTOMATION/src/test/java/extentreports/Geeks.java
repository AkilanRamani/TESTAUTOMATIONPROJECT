package extentreports;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Geeks {
	 public static void main(String[] args)
	    {
	        // Create a ConcurrentLinkedQueue
	        // using ConcurrentLinkedQueue()
	        // constructor
	        ConcurrentLinkedQueue<Integer>
	                q = new ConcurrentLinkedQueue<Integer>();

	        q.add(10);
	        q.add(20);
	        q.add(30);
	        q.add(40);

	        System.out.println("ConcurrentLinkedQueue: "
	                + q);

	        
	        // Remove and display the first element
	        // using poll() method
	        System.out.println("Head Element is: "
	                + q.poll());

	        // Displaying the existing ConcurrentLinkedQueue
	        System.out.println("ConcurrentLinkedQueue: "
	                + q);

	        // Get the size using size() method
	        System.out.println("Size: "
	                + q.size());
	    }
	}

