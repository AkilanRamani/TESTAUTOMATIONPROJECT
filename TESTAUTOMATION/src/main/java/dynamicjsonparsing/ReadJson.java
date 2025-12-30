package dynamicjsonparsing;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ReadJson {

	public static void main(String[] args) {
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

        try {
            // Parse JSON string to Java objects
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonNode = mapper.readTree(jsonString);

            // Extract data object
            JsonNode dataNode = jsonNode.get("data");

            // Map data object to Data class
            DataModel data = mapper.treeToValue(dataNode, DataModel.class); // It works like a Setter Method which assigns the value.

            // Access fields using getters
            System.out.println("Outlets: " + data.getOutlets());
            System.out.println("Item Name: " + data.getCsListItem().get(0).getItemName());
            System.out.println("Status: " + jsonNode.get("status").asText());
            System.out.println("Message: " + jsonNode.get("message").asText());
          System.out.println( "ParentItemList: " + data.getParentItemList());
          
      

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	}


