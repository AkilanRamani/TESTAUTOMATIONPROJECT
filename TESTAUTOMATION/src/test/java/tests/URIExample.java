package tests;

import java.net.URI;
import java.net.URISyntaxException;

public class URIExample {
  
	public static void main(String[] args) {
        try {
            // Create a URI with a query component
            URI uri = new URI("http://10.63.39.201:8181/RayMedi_HQ/api/flatofferitems?q=status%3D%3DACTIVE");

            // Get the query component
            String query = uri.getQuery();

            // Print the query component
            System.out.println("Query Component: " + query);

        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }
}
