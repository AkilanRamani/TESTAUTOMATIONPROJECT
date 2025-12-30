package jsondatareading;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

public class DynamicJsonParsing {

	public static void main(String[] args) throws IOException {
        String jsonString = "{\r\n"
        		+ "  \"data\" : {\r\n"
        		+ "    \"outlets\" : \"6,4,5,7\",\r\n"
        		+ "    \"csListItem\" : [ {\r\n"
        		+ "      \"itemCode\" : \"29\",\r\n"
        		+ "      \"itemName\" : \"AAVIN CURD 1 LTRS\",\r\n"
        		+ "      \"oldMRP\" : \"81\",\r\n"
        		+ "      \"newMRP\" : \"81\",\r\n"
        		+ "      \"oldSP\" : \"81\",\r\n"
        		+ "      \"newSP\" : \"0.0\",\r\n"
        		+ "      \"compId\" : \"\",\r\n"
        		+ "      \"purchasePrice\" : \"59.9853\",\r\n"
        		+ "      \"batchNum\" : \"NA\",\r\n"
        		+ "      \"eanCode\" : \"\",\r\n"
        		+ "      \"newMinSP\" : \"0\",\r\n"
        		+ "      \"newMinSPCC\" : \"0\",\r\n"
        		+ "      \"additionalAmt\" : \"\",\r\n"
        		+ "      \"changeId\" : \"0\",\r\n"
        		+ "      \"subValueMRP\" : 0.0,\r\n"
        		+ "      \"subValueSP\" : 0.0\r\n"
        		+ "    } ],\r\n"
        		+ "    \"parentItemList\" : [],\r\n"
        		+ "    \"allowLessSp\" : false\r\n"
        		+ "  },\r\n"
        		+ "  \"status\" : \"success\",\r\n"
        		+ "  \"message\" : \"Change Selling Data Fetched successfully\"\r\n"
        		+ "\r\n"
        		+ "  }";
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            JsonNode rootNode = objectMapper.readTree(jsonString);
            parseJsonNode(rootNode, "");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void parseJsonNode(JsonNode node, String prefix) {
        if (node.isObject()) {
            Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> field = fields.next();
                parseJsonNode(field.getValue(), prefix + field.getKey() + ".");
                  //
            }
        } else if (node.isArray()) {
            ArrayNode arrayNode = (ArrayNode) node;
            for (int i = 0; i < arrayNode.size(); i++) {
                parseJsonNode(arrayNode.get(i), prefix + i + ".");
            }
        } else {
            System.out.println(prefix.substring(0, prefix.length() - 1) + ": " + node.asText());
        }
    }
}
