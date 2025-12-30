package tests;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;

public class AppendAndDecodeQueryParam {
	
	public static void main(String[] args) {
        String baseURL = "http://10.63.39.201:8181/RayMedi_HQ/api/flatofferitems";
        String queryParamKey = "status";
        String queryParamValue = "==ACTIVE";

        try {
            // Encode the query parameter value
            String encodedQueryParamValue = URLEncoder.encode(queryParamValue, "UTF-8");
            System.out.println(encodedQueryParamValue);

            // Construct the full URL with the query parameter
            String fullEncodedURL = appendQueryParam(baseURL, queryParamKey, encodedQueryParamValue);

            // Decode the full URL
            String decodedURL = URLDecoder.decode(fullEncodedURL, "UTF-8");

            // Print the URLs
            System.out.println("Full Encoded URL: " + fullEncodedURL);
            System.out.println("Decoded URL: " + decodedURL);

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public static String appendQueryParam(String baseURL, String key, String value) {
        try {
            URI baseURI = new URI(baseURL);
            String query = baseURI.getQuery();
           
            String newQueryParam = key + "=" + value;
            System.out.println(newQueryParam);

            if (query == null || query.isEmpty()) {
                return baseURI.toString() + "?" + newQueryParam;
            } else {
                return baseURI.toString() + "&" + newQueryParam;
            }
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }

}
