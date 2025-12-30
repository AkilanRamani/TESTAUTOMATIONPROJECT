package tests;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UrlProcessor {
	
	 public static void main(String[] args) {
		 String queryParam = "q=catID==2";

	        // Separate the key and value
	        String[] result = separateKeyValue(queryParam);

	        // Print the results
	        if (result != null) {
	            System.out.println("Key: " + result[0]);
	            System.out.println("Value: " + result[1]);
	        } else {
	            System.out.println("The query parameter does not contain an '=' character.");
	        }
	    }

	    // Method to separate the key and value from a query parameter string
	    public static String[] separateKeyValue(String param) {
	        // Split the string at the first occurrence of '='
	        int index = param.indexOf('=');

	        // Check if '=' is found
	        if (index != -1) {
	            String key = param.substring(0, index);
	            String value = param.substring(index + 1);
	            return new String[] { key, value };
	        } else {
	            // Return null if '=' is not found
	            return null;
	        }
	    }
}
