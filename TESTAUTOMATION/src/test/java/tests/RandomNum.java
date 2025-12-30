package tests;

import java.util.Random;

public class RandomNum {

	  public static void main(String[] args) {
	        // Create an instance of Random class
	        Random random = new Random();

	        // Generate a random number between 1 and 10
	        int randomNumber = random.nextInt(10) + 1;

	        // Print the random number generated
	        System.out.println("Random Number: " + randomNumber);
	    }
}
