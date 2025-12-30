package objectMapperJackson;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonNodeComparison {
	
	public static void main(String[] args) {
        try {
            // Initialize ObjectMapper
            ObjectMapper objectMapper = new ObjectMapper();

            // Example of JSON before update
        String    beforeUpdateJson = "{\r\n"
        		+ "    \"status\": \"success\",\r\n"
        		+ "    \"message\": \"Offer Name : tes345  updated  successfully.\",\r\n"
        		+ "    \"data\": 166\r\n"
        		+ "}";

            // Example of JSON after update
       String     afterUpdateJson = "{\r\n"
       		+ "    \"status\": \"success\",\r\n"
       		+ "    \"message\": \"Offer Name : tes34589  updated  successfully.\",\r\n"
       		+ "    \"data\": 168\r\n"
       		+ "}";

            // Step 1: Convert both JSON strings into JsonNode objects
            JsonNode beforeUpdateNode = objectMapper.readTree(beforeUpdateJson);
            JsonNode afterUpdateNode = objectMapper.readTree(afterUpdateJson);

            // Step 2: Compare the two JsonNode objects
            if (beforeUpdateNode.equals(afterUpdateNode)) {
                System.out.println("Both JSON objects are equal.");
            } else {
                System.out.println("JSON objects are different.");
                // Optional: Print differences
                compareJsonNodes(beforeUpdateNode, afterUpdateNode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Step 3: Method to compare and print differences between two JsonNode objects
	private static void compareJsonNodes(JsonNode beforeUpdateNode, JsonNode afterUpdateNode) {
	    if (!beforeUpdateNode.equals(afterUpdateNode)) {
	        System.out.println("Differences between before and after update:");

	        beforeUpdateNode.fieldNames().forEachRemaining(fieldName -> {
	            JsonNode beforeValue = beforeUpdateNode.get(fieldName);
	            JsonNode afterValue = afterUpdateNode.get(fieldName);

	            // Recursively handle nested JsonNode objects
	            if (beforeValue.isObject() && afterValue.isObject()) {
	                System.out.println("Nested Field: " + fieldName);
	                compareJsonNodes(beforeValue, afterValue);
	            } else if (!beforeValue.equals(afterValue)) {
	                System.out.println("Field: " + fieldName);
	                System.out.println("Before Update: " + beforeValue);
	                System.out.println("After Update: " + afterValue);
	            }
	        });
	    }
	
	
	}
}

