package tests;

public class URLSubStringTest {
	
	  public static void main(String[] args) {
	        // Define the URL
	        String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/";
	        
	        // Define the substring to find
	        String searchString = "/offer";
	        
	        // Find the index of the substring "/offer"
	        int index = url.indexOf(searchString);
	        
	        // Check if the substring was found
	        if (index != -1) {
	            // Extract the substring starting from that index
	            String result = url.substring(0 ,index);
	            
	            // Print the result
	            System.out.println("Substring starting from index " + index + ": " + result);
	        } else {
	            // Handle the case where the substring was not found
	            System.out.println("Substring \"" + searchString + "\" not found in the URL.");
	        }
	    }

}
