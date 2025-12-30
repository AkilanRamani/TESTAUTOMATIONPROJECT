package jsondataparser;

import org.json.JSONObject;
import org.json.JSONTokener;

public class JsonParserExample {
	 public static void main(String[] args) {
	        try {
	            String jsonString = "{\"data\": {\"outlets\": \"6,4,5,7\"}}";

	            // Create a JSONTokener from the JSON String
	            JSONTokener tokener = new JSONTokener(jsonString);

	            // Parse the JSONTokener into a JSONObject or JSONArray
	            JSONObject jsonObject = new JSONObject(tokener);
	            // JSONArray jsonArray = new JSONArray(tokener);

	            // Use the parsed JSONObject or JSONArray
	            System.out.println(jsonObject.toString(4)); // Print JSON with indentation
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
}
