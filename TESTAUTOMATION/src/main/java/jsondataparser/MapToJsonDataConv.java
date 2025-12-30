package jsondataparser;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONObject;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class MapToJsonDataConv {

	public static void main(String[] args) {
		  String json = "{\n" +
	                "  \"data\" : {\n" +
	                "    \"outlets\" : \"6,4,5,7\",\n" +
	                "    \"csListItem\" : [ {\n" +
	                "      \"itemCode\" : \"29\",\n" +
	                "      \"itemName\" : \"AAVIN CURD 1 LTRS\",\n" +
	                "      \"oldMRP\" : \"81\",\n" +
	                "      \"newMRP\" : \"81\",\n" +
	                "      \"oldSP\" : \"81\",\n" +
	                "      \"newSP\" : \"0.0\",\n" +
	                "      \"compId\" : \"\",\n" +
	                "      \"purchasePrice\" : \"59.9853\",\n" +
	                "      \"batchNum\" : \"NA\",\n" +
	                "      \"eanCode\" : \"\",\n" +
	                "      \"newMinSP\" : \"0\",\n" +
	                "      \"newMinSPCC\" : \"0\",\n" +
	                "      \"additionalAmt\" : \"\",\n" +
	                "      \"changeId\" : \"0\",\n" +
	                "      \"subValueMRP\" : 0.0,\n" +
	                "      \"subValueSP\" : 0.0\n" +
	                "    } ],\n" +
	                "    \"parentItemList\" : [],\n" +
	                "    \"allowLessSp\" : false\n" +
	                "  },\n" +
	                "  \"status\" : \"success\",\n" +
	                "  \"message\" : \"Change Selling Data Fetched successfully\"\n" +
	                "}";
		  try {
	            // Create ObjectMapper instance
	            ObjectMapper objectMapper = new ObjectMapper();

	            // Parse JSON string into JsonNode
	            JsonNode jsonNode = objectMapper.readTree(json);

	            // Check data type of each field
	            checkDataType(jsonNode);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    private static void checkDataType(JsonNode jsonNode) {
	        // Iterate through fields in the JSON
	        jsonNode.fields().forEachRemaining(entry -> {
	            String fieldName = entry.getKey();
	            JsonNode fieldValue = entry.getValue();

	            // Check data type of the field value
	            if (fieldValue.isTextual()) {
	                System.out.println(fieldName + " is a Text/String: " + fieldValue.asText());
	            } else if (fieldValue.isBoolean()) {
	                System.out.println(fieldName + " is a Boolean: " + fieldValue.asBoolean());
	            } else if (fieldValue.isInt()) {
	                System.out.println(fieldName + " is an Integer: " + fieldValue.asInt());
	            } else if (fieldValue.isLong()) {
	                System.out.println(fieldName + " is a Long: " + fieldValue.asLong());
	            } else if (fieldValue.isDouble()) {
	                System.out.println(fieldName + " is a Double: " + fieldValue.asDouble());
	            } else if (fieldValue.isArray()) {
	                System.out.println(fieldName + " is an Array with " + fieldValue.size() + " elements");
	                // Optionally, iterate through array elements and check their types
	            } else if (fieldValue.isObject()) {
	                System.out.println(fieldName + " is an Object" + fieldValue);
	                // Optionally, recursively check types within the object
	            } else if (fieldValue.isNull()) {
	                System.out.println(fieldName + " is Null");
	            } else {
	                System.out.println(fieldName + " has an unrecognized data type");
	            }
	        });

}

}