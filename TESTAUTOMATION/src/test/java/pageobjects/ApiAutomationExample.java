package pageobjects;


import java.io.IOException;

import java.util.Arrays;


import org.apache.http.client.ClientProtocolException;

import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;



public class ApiAutomationExample {

	public static void main(String[] args) throws ClientProtocolException, IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();
		 
	        HttpGet httpGet = new HttpGet("https://reqres.in/api/users?page=2");

	        // Execute the request
	        org.apache.http.HttpResponse response = httpClient.execute(httpGet);

	        // Print response status
	        System.out.println("Response Status Code: " + response.getStatusLine().getStatusCode());

	        // Print response headers
	        System.out.println("Response Headers:");
	       //org.apache.http.Header[] header = response.getAllHeaders();
	      
	       
	   // Stream<org.apache.http.Header> h=    Arrays.stream(header);
	 // Header hs=  (Header)h;
	 
	 //String headername =  hs.getName();
	  //String headervalue =  hs.getValue();
	  
	        Arrays.stream(response.getAllHeaders())
	              .forEach(header -> System.out.println(header.getName() + ": " + header.getValue()));
	 

	        // Optionally, you can also get the response body
	        String responseBody = EntityUtils.toString(response.getEntity());
	        System.out.println("Response Body:");
	        System.out.println(responseBody);

	        // Ensure the response is fully consumed to release the connection
	      EntityUtils.consume(response.getEntity());

	}

}
