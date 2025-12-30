package playwright;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class MethodAllowance {

	public static void main(String[] args) {
		String apiUrl = "https://reqres.in/api/users/2"; // Replace with your API endpoint

        try {
            URL url = new URL(apiUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET"); // Use OPTIONS method to check allowed methods
            connection.connect();

            // Retrieve the allowed HTTP methods from the response headers
            String allowedMethods = connection.getRequestMethod();

            System.out.println("Allowed HTTP Methods: " + allowedMethods);

            connection.disconnect();
        } catch (IOException e) {
            e.printStackTrace();

	} 
		
}
}
