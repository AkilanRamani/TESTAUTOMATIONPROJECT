package tests;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class UrlEncodeTest {

	public static void main(String[] args) {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/api/flatofferitems?status=ACTIVE";
		System.out.println(isURLValid(url));

	}
	
	 public static boolean isURLValid(String urlString) {
	       HttpURLConnection connection = null;
	       try {
	           URL url = new URL(urlString);
	           connection = (HttpURLConnection) url.openConnection();
	           connection.setRequestMethod("GET");
	           connection.setRequestProperty("Cookie", getCookieID());
	           connection.setConnectTimeout(5000); // Set timeout to 5 seconds
	           connection.setReadTimeout(5000);    // Set read timeout to 5 seconds

	           int responseCode = connection.getResponseCode();

	           // Check if the response code is in the range of 200-299
	           return (responseCode >= 200 && responseCode < 300);
	       } catch (IOException e) {
	           e.printStackTrace();
	           return false;
	       } finally {
	           if (connection != null) {
	               connection.disconnect();
	           }
	       }
	   }
	 public static String getCookieID() {
			return "JSESSIONID=9E701502755870A6DC10BB623FC0DD60.jvm1; ";

		}

}
