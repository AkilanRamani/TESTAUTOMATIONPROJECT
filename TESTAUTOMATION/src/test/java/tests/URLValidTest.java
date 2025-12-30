package tests;

import java.net.URI;
import java.net.URISyntaxException;

public class URLValidTest {
	 public static void main(String[] args) {
	        String[] urisToTest = {
	            "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/outlet-specific?offerId=0&process=outletspecific"
	        };

	        for (String uriString : urisToTest) {
	            System.out.println("Testing URI: " + uriString);
	            boolean isValid = isValidURI(uriString);
	            System.out.println("Is valid: " + isValid);
	            System.out.println();
	        }
	    }
	
	
	
	public static boolean isValidURI(String uriString) {
	    try {
	        URI uri = new URI(uriString);
	       System.out.println( uri.getHost());
	        // Check if scheme is present and valid
	        if (uri.getScheme() == null || !(uri.getScheme().equals("http") || uri.getScheme().equals("https"))) {
	            return false;
	            //false || true => true -> false .
	        }
	        // Optionally check for a host if needed
	        if (uri.getHost() == null) {
	            return false;
	        }
	        return true; // If all checks pass, it's considered valid
	    } catch (URISyntaxException e) {
	        System.out.println("URISyntaxException: " + e.getMessage());
	        return false;
	    }
	}


}
