package jsondatareading;

import java.util.Iterator;
import java.util.Map.Entry;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonIteratorExample {
	
	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {
	
	String jsonString = "{\n" +
            "  \"data\": {\n" +
            "    \"outlets\": \"6,4,5,7\",\n" +
            "    \"csListItem\": [\n" +
            "      {\n" +
            "        \"itemCode\": \"29\",\n" +
            "        \"itemName\": \"AAVIN CURD 1 LTRS\",\n" +
            "        \"oldMRP\": \"81\",\n" +
            "        \"newMRP\": \"81\",\n" +
            "        \"oldSP\": \"81\",\n" +
            "        \"newSP\": \"0.0\",\n" +
            "        \"compId\": \"\",\n" +
            "        \"purchasePrice\": \"59.9853\",\n" +
            "        \"batchNum\": \"NA\",\n" +
            "        \"eanCode\": \"\",\n" +
            "        \"newMinSP\": \"0\",\n" +
            "        \"newMinSPCC\": \"0\",\n" +
            "        \"additionalAmt\": \"\",\n" +
            "        \"changeId\": \"0\",\n" +
            "        \"subValueMRP\": 0.0,\n" +
            "        \"subValueSP\": 0.0\n" +
            "      }\n" +
            "    ],\n" +
            "    \"parentItemList\": [],\n" +
            "    \"allowLessSp\": false\n" +
            "  },\n" +
            "  \"status\": \"success\",\n" +
            "  \"message\": \"Change Selling Data Fetched successfully\"\n" +
            "}";

    // Parse JSON string to JsonNode
    ObjectMapper mapper = new ObjectMapper();
    JsonNode rootNode = mapper.readTree(jsonString);

    // Get the "data" object
    JsonNode dataNode = rootNode.get("data");
    
  //  System.out.println("The Root is :" + dataNode);

    // Iterate over entries of the "data" object
    Iterator<Entry<String, JsonNode>> fields = dataNode.fields();
    while (fields.hasNext()) {
        Entry<String, JsonNode> entry = fields.next();
        System.out.println("the Entry is : " + entry);
        String key = entry.getKey();
        JsonNode value = entry.getValue();
        System.out.println("Key: " + key);
        System.out.println("Value: " + value);
        System.out.println(); // Empty line for separation
    }
}

}


