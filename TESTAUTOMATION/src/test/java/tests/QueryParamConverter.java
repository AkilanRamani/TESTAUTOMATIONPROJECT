package tests;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class QueryParamConverter {

	public static void main(String[] args) {
        // Step 1: Create a Map for query parameters
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("seed", "");
        queryParams.put("ajaxid", "offertype");

        // Step 2: Convert Map to query string
        String queryString = toQueryString(queryParams);
        
        // Print the result
        System.out.println(queryString);
    }

    public static String toQueryString(Map<String, String> params) {
        StringBuilder sb = new StringBuilder();

        Set<Map.Entry<String, String>> entrySet = params.entrySet();
        for (Map.Entry<String, String> entry : entrySet) {
            if (sb.length() > 0) {
                sb.append("&");
            }

            String key = encode(entry.getKey());
            String value = encode(entry.getValue());
            sb.append(key)
              .append("=")
              .append(value);
        }

        return sb.toString();
    }

    private static String encode(String value) {
        if (value == null) {
            return "";
        }
        try {
        System.out.println(	URLEncoder.encode(value, StandardCharsets.UTF_8.toString()));
        	
            return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Encoding not supported", e);
        }
    }
}
