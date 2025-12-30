package jsondataparser;



import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import jakarta.json.JsonException;






public class JSONExample {

	public static void main(String[] args) throws JsonException {
		/* FileWriter writer = null;
		    try {
		        writer = new FileWriter("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\jsontext.txt");
		    } catch (IOException e) {
		        // TODO Auto-generated catch block
		        e.printStackTrace();
		    }
		 JsonGenerator gen = Json.createGenerator(writer);
		 
		 //CreateGenerator method will Write the JSON String data Content.

		    gen.writeStartObject().write("name", "sample")
		        .writeStartArray("def")
		          .writeStartObject().write("setId", 1)
		             .writeStartArray("setDef")
		                .writeStartObject().write("name", "ABC").write("type", "STRING")
		                .writeEnd()
		                .writeStartObject().write("name", "XYZ").write("type", "STRING")
		                .writeEnd()
		            .writeEnd()
		          .writeEnd()
		            .writeStartObject().write("setId", 2)
		              .writeStartArray("setDef")
		                .writeStartObject().write("name", "abc").write("type", "STRING")
		                .writeEnd()
		                .writeStartObject().write("name", "xyz").write("type", "STRING")
		                .writeEnd()
		              .writeEnd()
		            .writeEnd()
		          .writeEnd()
		        .writeEnd();

		    gen.close(); */
		
	/*	JSONObject object = new JSONObject();
		object.put("name", "sample");
		JSONArray array = new JSONArray();

		JSONObject arrayElementOne = new JSONObject();
		arrayElementOne.put("setId", 1);
		JSONArray arrayElementOneArray = new JSONArray();

		JSONObject arrayElementOneArrayElementOne = new JSONObject();
		arrayElementOneArrayElementOne.put("name", "ABC");
		arrayElementOneArrayElementOne.put("type", "STRING");

		JSONObject arrayElementOneArrayElementTwo = new JSONObject();
		arrayElementOneArrayElementTwo.put("name", "XYZ");
		arrayElementOneArrayElementTwo.put("type", "STRING");

		arrayElementOneArray.put(arrayElementOneArrayElementOne);
		arrayElementOneArray.put(arrayElementOneArrayElementTwo);

		arrayElementOne.put("setDef", arrayElementOneArray);
		array.put(arrayElementOne);
		JSONObject obj = object.put("def", array);
		System.out.println(obj.toString()); */
		
		Gson gson = new Gson();

        // Create the main JSON object
        JsonObject mainJsonObjectPayload = new JsonObject();

        // Add properties to the main JSON object since id doesn't have child can add directly.

        mainJsonObjectPayload.addProperty("id", 0);

        // Create and add the nested "category" JSON object since category has two children as id,name
        JsonObject categoryObject = new JsonObject();
        categoryObject.addProperty("id", 0);
        categoryObject.addProperty("name", "string");
        //After that add category to main object as a simple key and value.
        mainJsonObjectPayload.add("category", categoryObject);

        // since id doesn't have child can add directly.
        mainJsonObjectPayload.addProperty("name", "doggie");

        // Create and add the "photoUrls" JSON array since "photoUrls"  value is an array with 1 element.
        JsonArray photoUrlsArray = new JsonArray();
        // Add array element
        photoUrlsArray.add("samurl");
        //After that add photoUrls to main object as a simple key and value.
        mainJsonObjectPayload.add("photoUrls", photoUrlsArray);

        // Create and add the "tags" JSON array, tags also same , it has 2 elements as id and name.
        JsonArray tagsArray = new JsonArray();
        JsonObject tagObject = new JsonObject();
        tagObject.addProperty("id", 666);
        tagObject.addProperty("name", "myname");
        tagsArray.add(tagObject);
        mainJsonObjectPayload.add("tags", tagsArray);


        // since id doesn't have child can add directly.
        mainJsonObjectPayload.addProperty("status", "available");

        // Convert the JSON object to a formatted string
        String gsonOutput= gson.toJson(mainJsonObjectPayload);

        // Print the formatted JSON output
        System.out.println(gsonOutput);

		}

	}


