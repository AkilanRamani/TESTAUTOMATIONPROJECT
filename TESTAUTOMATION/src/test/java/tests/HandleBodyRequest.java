package tests;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class HandleBodyRequest {

	public static void main(String[] args) {
		String[] array = {
                "catValueCode=",
                "refOutlet=",
                "itemCode=4",
                "type=S",
                "hstock=false",
                "bulkType=",
                "applyFor=0",
                "catCode=",
                "spBasedOn=0",
                "isChildItems=false",
                "catName=",
                "refArea=",
                "productType=1",
                "base=0",
                "groupCode="
        };

        // Create ObjectMapper instance
        ObjectMapper mapper = new ObjectMapper();

        // Create an ObjectNode to build JSON object 
        ObjectNode jsonNode = mapper.createObjectNode();
        //ObjectNode which is Responsible For Creating and Structing the JSON Object.

        // Process each element in the array
        for (String pair : array) {
            // Split the pair into key and value
            String[] keyValue = pair.split("=", 2);
            if (keyValue.length == 2) { 
                // Add key-value pair to the JSON object
                jsonNode.put(keyValue[0], keyValue[1]);
            } else if (keyValue.length == 1) {
                // Handle cases where the value is empty
               jsonNode.put(keyValue[0], "");
            }
        

        // Convert ObjectNode to JSON string
        String jsonString = jsonNode.toString();
        System.out.println("JSON String: " + jsonString);
    }

	}
}

