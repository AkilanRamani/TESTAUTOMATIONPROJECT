package jsondatareading;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import java.util.Map.Entry;

import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchema;
import com.github.fge.jsonschema.main.JsonSchemaFactory;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import jsondatareading.JsonParserRead.CsListItem;
import jsondatareading.JsonParserRead.Data;

public class DynamicJsonDataParsing {
	
	
	@Test
	 public void dataParsingWithPOJOConversion() {
	        String jsonString = "{\n" +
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

	        // Parse JSON and get data object
	        Data data = parseJson(jsonString);

	        // Access parsed data
	        System.out.println("Outlets: " + data.getOutlets());
	        System.out.println("Allow Less SP: " + data.isAllowLessSp());
	        

	        // Access csListItem array
	        List<CsListItem> csListItems = data.getCsListItem();
	        for (CsListItem item : csListItems) {
	            System.out.println("Item Name: " + item.getItemName());
	            System.out.println("Item Code: " + item.getItemCode());
	            System.out.println("Old MRP: " + item.getOldMRP());
	            System.out.println("New MRP: " + item.getNewMRP());
	            System.out.println("Item Name: " + item.getOldSP());
	            System.out.println("Item Code: " + item.getNewSP());
	            System.out.println("Old MRP: " + item.getCompId());
	            System.out.println("New MRP: " + item.getPurchasePrice());
	            System.out.println("Item Name: " + item.getBatchNum());
	            System.out.println("Item Code: " + item.getEanCode());
	            System.out.println("Old MRP: " + item.getNewMinSP());
	            System.out.println("New MRP: " + item.getNewMinSPCC());
	            System.out.println("Item Name: " + item.getAdditionalAmt());
	            System.out.println("Item Code: " + item.getChangeId());
	            System.out.println("Old MRP: " + item.getSubValueMRP());
	            System.out.println("New MRP: " + item.getSubValueSP());
	             
	            
	        }
	        
	     DataResponse da =   parseData(jsonString);
	   System.out.println(da.getMessage());
	   System.out.println(da.getStatus());
      
	        // Access parentItemList array (as Object)
	        List<Object> parentItemList = data.getParentItemList();
	       // for (Object item : parentItemList) {
	        	//System.out.println("AA");
	            System.out.println("Parent Item: " + parentItemList );
	        }
	
	
	@Test
	public void testFieldValue() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		try {
            // Parse JSON string to Java object
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(jsonObject);

            // Navigate to csListItem array and validate each item
            JsonNode csListItemArray = jsonNode.path("data").path("csListItem");
            for (JsonNode itemNode : csListItemArray) {
                validateField(itemNode, "oldMRP", 100.0);
                validateField(itemNode, "newMRP", 100.0);
                validateField(itemNode, "purchasePrice", 80.0); // Example maximum limit for purchasePrice
                // Add more validations as needed
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

	private void validateField(JsonNode itemNode, String string, double d) {
		 if (itemNode.has(string)) {
	            double fieldValue = itemNode.get(string).asDouble();
	            if (fieldValue > d) {
	                System.out.println("Error: " + string + " exceeds maximum allowed value of " + d);
	            } else {
	                System.out.println(string + " is within the allowed range.");
	            }
	        } else {
	            System.out.println("Error: " + string + " field is missing in JSON data.");
	        }
	    }
	
	@Test
	public void maxCharLimitAllowance() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		
		ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(jsonObject);

        // Navigate to csListItem array
        JsonNode csListItem = rootNode.path("data").path("csListItem");

        // Define maximum character limit
        int maxCharacterLimit = 250;

        // Iterate through each item in csListItem array
        for (JsonNode item : csListItem) {
            // Get itemName as string
            String itemName = item.path("itemName").asText();

            // Check length of itemName
            if (itemName.length() > maxCharacterLimit) {
                System.out.println("itemName exceeds maximum character limit: " + itemName);
                // Handle the case where itemName exceeds the limit
                // For example, truncate the value or take other actions
            }
            else {
            	 System.out.println("itemName Does Not exceeds maximum character limit: " + itemName);
            	
            }
        }
}
	
	@Test
	public void jsonSchValidation() throws FileNotFoundException, IOException {
		  try ( FileInputStream schemaInputStream = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\dataschema.json")) {
	            JSONObject rawSchema = new JSONObject(new JSONTokener(schemaInputStream));
	            Schema schema = SchemaLoader.load(rawSchema);

	            // Load JSON data from file
	            try (InputStream dataInputStream = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\data.json")) {
	                JSONObject jsonData = new JSONObject(new JSONTokener(dataInputStream));

	                // Validate JSON against schema
	                schema.validate(jsonData);
	                System.out.println("Validation successful!");

	}
		  }
		
	}
	@Test
	public void checkAnFieldExistenceAndLimitValue() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
        
	 ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(jsonObject);

        // Navigate to csListItem array
        JsonNode csListItemArray = rootNode.path("data").path("csListItem");

        // Define maximum character limit for itemName
        int maxCharacterLimit = 250;

        // Iterate through each item in csListItem array
        for (JsonNode item : csListItemArray) {
            // Check if itemName exists
            if (item.has("itemName")) {
                // Get itemName as string
                String itemName = item.path("itemName").asText();

                // Check length of itemName
                if (itemName.length() > maxCharacterLimit) {
                    System.out.println("itemName '" + itemName + "' exceeds maximum character limit of " + maxCharacterLimit);
                    // Handle the case where itemName exceeds the limit
                    // For example, truncate the value or take other actions
                } else {
                    System.out.println("itemName '" + itemName + "' is within character limit");
                }
            } else {
                System.out.println("itemName is missing in one of the csListItem objects");
                
            }
        }


	}

	@Test
	public void charLimitDataPosting() throws IOException {
		 ObjectMapper mapper = new ObjectMapper();

	        // Example JSON structure
	        ObjectNode dataNode = mapper.createObjectNode();
	        dataNode.put("outlets", "6,4,5,7");

	        // Example csListItem
	        ObjectNode csListItemNode = mapper.createObjectNode();
	        csListItemNode.put("itemCode", "29");
	        csListItemNode.put("itemName", "AAVIN CURD 1 LTRS");
	        csListItemNode.put("oldMRP", "81");
	        csListItemNode.put("newMRP", "81");
	        csListItemNode.put("oldSP", "81");
	        csListItemNode.put("newSP", "0.0");
	        csListItemNode.put("compId", "");
	        csListItemNode.put("purchasePrice", "59.9853");
	        csListItemNode.put("batchNum", "NA");
	        csListItemNode.put("eanCode", "");
	        csListItemNode.put("newMinSP", "0");
	        csListItemNode.put("newMinSPCC", "0");
	        csListItemNode.put("additionalAmt", "");
	        csListItemNode.put("changeId", "0");
	        csListItemNode.put("subValueMRP", 0.0);
	        csListItemNode.put("subValueSP", 0.0);

	        dataNode.putArray("csListItem").add(csListItemNode);
	        dataNode.putArray("parentItemList");
	        dataNode.put("allowLessSp", false);

	        ObjectNode rootNode = mapper.createObjectNode(); 
	        rootNode.set("data", dataNode);
	        rootNode.put("status", "success");

	        // Example message
	        String message = "Change Selling Data Fetched successfully ";
	        // Define maximum character limit
	        int maxMessageLength = 255;

	        // Validate message length
	        if (message.length() > maxMessageLength) { //
	            // If message exceeds limit, truncate it
	            message = message.substring(0, maxMessageLength);
	        }

	        // Add message to JSON object
	        rootNode.put("message", message);

	        // Convert JSON object to string and print
	        try {
	            String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);
	            System.out.println(json);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	  
	}
	
	@Test
	public void charLimtAllowanceForStringTextNodes() throws JsonProcessingException {
		
		 ObjectMapper mapper = new ObjectMapper();

	        // Example JSON structure
	        ObjectNode dataNode = mapper.createObjectNode();
	        dataNode.put("outlets", "6,4,5,7");

	        // Example csListItem
	        ObjectNode csListItemNode = mapper.createObjectNode();
	        csListItemNode.put("itemCode", "29");
	        csListItemNode.put("itemName", "AAVIN CURD 1 LTRS");
	        csListItemNode.put("oldMRP", "81");
	        csListItemNode.put("newMRP", "81");
	        csListItemNode.put("oldSP", "81");
	        csListItemNode.put("newSP", "0.0");
	        csListItemNode.put("compId", "");
	        csListItemNode.put("purchasePrice", "59.9853");
	        csListItemNode.put("batchNum", "NA");
	        csListItemNode.put("eanCode", "");
	        csListItemNode.put("newMinSP", "0");
	        csListItemNode.put("newMinSPCC", "0");
	        csListItemNode.put("additionalAmt", "");
	        csListItemNode.put("changeId", "0");
	        csListItemNode.put("subValueMRP", 0.0);
	        csListItemNode.put("subValueSP", 0.0);

	        dataNode.putArray("csListItem").add(csListItemNode);
	        dataNode.putArray("parentItemList");
	        dataNode.put("allowLessSp", false);

	        ObjectNode rootNode = mapper.createObjectNode();

	        // Example status
	        String status = "success";

	        // Define maximum character limit for status
	        int maxStatusLength = 50;

	        // Validate status presence and length
	        if (status != null && !status.isEmpty() && status.length() <= maxStatusLength) { //5<=50
	            rootNode.put("status", status);
	        } else {
	            // Handle the case where status is missing or exceeds the limit
	            System.err.println("Invalid status value: " + status);
	            // You may choose to throw an exception or set a default value
	            rootNode.put("status", "unknown");
	        }
	        rootNode.set("data", dataNode);
	        rootNode.put("message", "Change Selling Data Fetched successfully");

	        String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);
	        System.out.println(json);
	}

	@Test
	public void inputValueLimitExceedenceValidation() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(jsonObject);

        // Navigate to csListItem array
        JsonNode csListItem = rootNode.path("data").path("csListItem");
        
        // Define maximum limit
        String maxLimit = "999999999.9999";
        double maxLimitDouble = Double.parseDouble(maxLimit);
        
        

        // Iterate through each item in csListItem array
        for (JsonNode item : csListItem) {
        	System.out.println("Team");
            // Get oldMRP as integer (assuming it should be a number)
            String oldMRP = item.path("oldMRP").asText(); // use asInt() to convert to integer
            System.out.println(oldMRP);
            double maxLimitDouble1 = Double.parseDouble(oldMRP);
            
            // Check if oldMRP exceeds maxLimit
            if (maxLimitDouble1 > maxLimitDouble) {
                System.out.println("oldMRP exceeds maximum limit: " + oldMRP);
    }
            else {
            	  System.out.println("oldMRP  Does Not exceeds maximum limit: " + oldMRP);
            	
            }

        }
}
	
	@Test
	public void inputLimitValidationUsingBigDecimal() throws IOException {
		
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		try {
			  ObjectMapper objectMapper = new ObjectMapper();
		        JsonNode rootNode = objectMapper.readTree(jsonObject);

		        // Navigate to csListItem array
		        JsonNode csListItem = rootNode.path("data").path("csListItem");
		        
		        // Define maximum limit
		        String maxLimit = "999999999.9999";
		        BigDecimal maxLimitBigDecimal = new BigDecimal(maxLimit);
		        
		        

		        // Iterate through each item in csListItem array
		        for (JsonNode item : csListItem) {
		        	//System.out.println("Team");
		            // Get oldMRP as integer (assuming it should be a number)
		            String oldMRP = item.path("oldMRP").asText(); // use asInt() to convert to integer
		            System.out.println(oldMRP);
		            BigDecimal aBigDecimal = new BigDecimal(oldMRP);
		            int comparisonResult = aBigDecimal.compareTo(maxLimitBigDecimal);
		           
		            if (comparisonResult > 0) { //1>0
		                System.out.println(oldMRP + " is greater than maxLimitBigDecimal "+ maxLimit );
		            } else if (comparisonResult < 0) { // -1<0
		                System.out.println(oldMRP + " is lesser than maxLimitBigDecimal "+ maxLimit + "and does not exceed the maximum limit");
		            } else {
		                System.out.println("Both strings are numerically equal");
		            }
		        }    } catch (NumberFormatException e) {
		            System.err.println("Error: One of the strings is not a valid numeric format.");
		            e.printStackTrace();
		        }

		        }
	
	
	
	@Test
	public void jsonSchemaValidation() throws IOException, ProcessingException {
		
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		
	            // Parse JSON string to Java object
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(jsonObject);

	            // Load schema file
	            File schemaFile = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\schema.json");
	            JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
	            JsonSchema schema = factory.getJsonSchema(schemaFile.toURI().toString());

	            // Validate JSON against schema
	            ProcessingReport  processReport =      schema.validate(jsonNode);
	            if(processReport.isSuccess()) {

	            System.out.println("JSON is valid against the schema.");

	       
	    } else {
	    	System.out.println("JSON is Not valid against the schema.");
	    }

	}
	
	@Test
	public void typeDataValidationForJsonNodes() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		 //
		   ObjectMapper mapper = new ObjectMapper();
	        try {
	            JsonNode jsonNode = mapper.readTree(jsonObject);

	            // Validate fields
	            validateJson(jsonNode);

	            System.out.println("JSON validation successful.");
	        } catch (Exception e) {
	            System.err.println("Error parsing or validating JSON: " + e.getMessage());
	        }
	    }

	    private static void validateJson(JsonNode jsonNode) {
	      
	        if (jsonNode.has("data")) {
	            JsonNode dataNode = jsonNode.get("data");

	            validateStringField(dataNode, "outlets");

	            
	            if (dataNode.has("csListItem")) { //true 
	                JsonNode csListItemNode = dataNode.get("csListItem");
	                if (csListItemNode.isArray()) { // true
	                    for (JsonNode itemNode : csListItemNode) {
	                       
	                        validateItemNode(itemNode);
	                    }
	                }
	            }

	           
	            validateArrayField(dataNode, "parentItemList"); 

	            validateBooleanField(dataNode, "allowLessSp"); 
	        }

	       
	        validateStringField(jsonNode, "status");

	     
	        validateStringField(jsonNode, "message");

	    }

	    private static void validateItemNode(JsonNode itemNode) {
	        // Validate fields within each item in 'csListItem'
	        validateStringField(itemNode, "itemCode");
	        validateStringField(itemNode, "itemName");
	        validateStringField(itemNode, "oldMRP");
	        validateStringField(itemNode, "newMRP");
	        validateStringField(itemNode, "oldSP");
	        validateStringField(itemNode, "newSP");
	        validateStringField(itemNode, "compId");
	        validateStringField(itemNode, "purchasePrice");
	        validateStringField(itemNode, "batchNum");
	        validateStringField(itemNode, "eanCode");
	        validateStringField(itemNode, "newMinSP");
	        validateStringField(itemNode, "newMinSPCC");
	        validateStringField(itemNode, "additionalAmt");
	        validateStringField(itemNode, "changeId");
	        validateNumberField(itemNode, "subValueMRP");
	        validateNumberField(itemNode, "subValueSP");
	    }

	    private static void validateStringField(JsonNode node, String fieldName) {
	        if (!node.has(fieldName) || !node.get(fieldName).isTextual()) {
	            throw new IllegalArgumentException("Field '" + fieldName + "' is missing or not a string.");
	        }
	       
	    }

	    private static void validateNumberField(JsonNode node, String fieldName) {
	        if (!node.has(fieldName) || !node.get(fieldName).isNumber()) {
	            throw new IllegalArgumentException("Field '" + fieldName + "' is missing or not a number.");
	        }
	        
	    }

	    private static void validateBooleanField(JsonNode node, String fieldName) {
	        if (!node.has(fieldName) || !node.get(fieldName).isBoolean()) {
	            throw new IllegalArgumentException("Field '" + fieldName + "' is missing or not a boolean.");
	        }
	        
	    }

	    private static void validateArrayField(JsonNode node, String fieldName) {
	        if (!node.has(fieldName) || !node.get(fieldName).isArray()) {
	            throw new IllegalArgumentException("Field '" + fieldName + "' is missing or not an array.");
	        }
	       
	    }
		

	
	
	@Test
	public void checkTypeOfJsonFieldAndValueExistence() throws IOException {
		

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		 try {
	            // Parse JSON string to Java object
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(jsonObject);

	            // Check each field in the 'data' object
	            if (jsonNode.has("data") && !jsonNode.get("data").isNull()) {
	                JsonNode dataNode = jsonNode.get("data");
	                checkField(dataNode, "outlets");
	                checkField(dataNode, "csListItem");
	                checkField(dataNode, "parentItemList");
	                checkField(dataNode, "allowLessSp");
	            } else {
	                System.out.println("'data' object is null or missing.");
	            }

	            // Check other top-level fields
	            checkField(jsonNode, "status");
	            checkField(jsonNode, "message");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	 private static void checkField(JsonNode jsonNode, String fieldName) {
	    	//	System.out.println("the node is :  " +jsonNode);
	        if (jsonNode.has(fieldName)) {
	            JsonNode fieldNode = jsonNode.get(fieldName);
	           // System.out.println("the node is :  " +jsonNode);
	            if (!fieldNode.isNull()) { // false => True
	                System.out.println(fieldName + " exists and has a non-null value:");
	                System.out.println("Value: " + fieldNode);
	                // Check type of fieldNode
	                if (fieldNode.isTextual()) {
	                    System.out.println("Type: String");
	                } else if (fieldNode.isNumber()) {
	                    System.out.println("Type: Number");
	                } else if (fieldNode.isBoolean()) {
	                    System.out.println("Type: Boolean");
	                } else if (fieldNode.isObject()) {
	                    System.out.println("Type: Object");
	                } else if (fieldNode.isArray()) {
	                    System.out.println("Type: Array");
	                }
	                System.out.println();
	            } else {
	                System.out.println(fieldName + " exists but is null.");
	            }
	        } else {
	            System.out.println(fieldName + " does not exist.");
	        }
	    } 
	
	
	  public static DataResponse parseData(String jsonString) {
	    	
    	  JSONObject jsonObject = new JSONObject(jsonString);
    	
    	String o =   jsonObject.getString("status");
         String ob =   jsonObject.getString("message");
         DataResponse response = new DataResponse();
         response.setMessage(o);
         response.setStatus(ob);
		return response;
    }
	
	  public static Data parseJson(String jsonString) {
	        Data data = new Data();

	        try {
	            // Parse the JSON string
	            JSONObject jsonObject = new JSONObject(jsonString);

	            // Parse 'data' object
	            JSONObject dataObject = jsonObject.getJSONObject("data");
	            data.setOutlets(dataObject.getString("outlets"));
	            data.setAllowLessSp(dataObject.getBoolean("allowLessSp"));
	            
	         String o =   jsonObject.getString("status");
	         String ob =   jsonObject.getString("message");
	         DataResponse response = new DataResponse();
	         response.setMessage(o);
	         response.setStatus(ob);
	         

	            // Parse 'csListItem' array
	            JSONArray csListItemArray = dataObject.getJSONArray("csListItem");
	            List<CsListItem> csListItems = new ArrayList<>();
	            for (int i = 0; i < csListItemArray.length(); i++) { //0<1
	                JSONObject itemObject = csListItemArray.getJSONObject(i); //Getting the JSON Object.
	                CsListItem item = new CsListItem(); //Object of CSLISTIEM Class.
	                item.setItemCode(itemObject.getString("itemCode"));
	                item.setItemName(itemObject.getString("itemName"));
	                item.setOldMRP(itemObject.getString("oldMRP"));
	                item.setNewMRP(itemObject.getString("newMRP"));
	                item.setOldSP(itemObject.getString("oldSP"));
	                item.setNewSP(itemObject.getString("newSP"));
	                item.setCompId(itemObject.getString("compId"));
	                item.setPurchasePrice(itemObject.getString("purchasePrice"));
	                item.setBatchNum(itemObject.getString("batchNum"));
	                item.setEanCode(itemObject.getString("eanCode"));
	                item.setNewMinSP(itemObject.getString("newMinSP"));
	                item.setNewMinSPCC(itemObject.getString("newMinSPCC"));
	                item.setAdditionalAmt(itemObject.getString("additionalAmt"));
	                item.setChangeId(itemObject.getString("changeId"));
	                item.setSubValueMRP(itemObject.getDouble("subValueMRP"));
	                item.setSubValueSP(itemObject.getDouble("subValueSP"));
	                csListItems.add(item); // adding CSList on to ListCsItem.
	                System.out.println(csListItems);
	            }
	            data.setCsListItem(csListItems);
	        

	            // Parse 'parentItemList' array (assuming it's an array of Objects)
	            JSONArray parentItemListArray = dataObject.getJSONArray("parentItemList");
	           if( parentItemListArray.length()==0) {
	        	 List<Object> object =   parentItemListArray.toList();
	        	 data.setParentItemList(object);
	            
	           }  
	        
	        } catch (Exception e) {
	            e.printStackTrace(); // Hane JSON exceptions as needed
	        }

	        return data;
	    }
	  
	  @Test
	  public void JsonValueExistenceCheck() throws IOException {
		  
			String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
			String jsonObject = readJsonFileUsingFiles(filePath);

	        try {
	            // Create ObjectMapper instance
	            ObjectMapper objectMapper = new ObjectMapper();

	            // Parse JSON string into JsonNode
	            JsonNode jsonNode = objectMapper.readTree(jsonObject);

	            // Check if a specific value exists in the JSON data
	            String valueToFind = "AAVIN CURD 1 LTRS";
	            boolean valueExists = checkValueExistence(jsonNode, valueToFind);

	            if (valueExists) {
	                System.out.println("Value '" + valueToFind + "' exists in the JSON data.");
	            } else {
	                System.out.println("Value '" + valueToFind + "' does not exist in the JSON data.");
	            }

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
		  
		  
	  }
	  
	  @Test
	  public void checkTheValuePresenceInJsonArray() throws IOException {
		  String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
			String jsonObject = readJsonFileUsingFiles(filePath);
			String itemCodeToCheck = "29";

	        try {
	            // Parse JSON string to Java object
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(jsonObject);

	            // Check if csListItem array contains itemCodeToCheck
	            if (jsonNode.has("data")) {
	                JsonNode csListItem = jsonNode.get("data").get("csListItem");
	                if (csListItem.isArray()) {
	                    boolean found = false;
	                    for (JsonNode item : csListItem) {
	                        if (item.has("itemCode") && item.get("itemCode").asText().equals(itemCodeToCheck)) {
	                            found = true;
	                            break;
	                        }
	                    }
	                    if (found) {
	                        System.out.println("Item with itemCode " + itemCodeToCheck + " found in csListItem array.");
	                    } else {
	                        System.out.println("Item with itemCode " + itemCodeToCheck + " not found in csListItem array.");
	                    }
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
		
	  @Test
	  public void checkAnArrayNonNull() throws IOException {
		  String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
			String jsonObject = readJsonFileUsingFiles(filePath);
			try {
	            // Parse JSON string to Java object
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(jsonObject);

	            // Check if csListItem array is non-null and contains at least one element
	            if (jsonNode.has("data")) {
	                JsonNode csListItem = jsonNode.get("data").get("csListItem");
	                if (csListItem != null && csListItem.isArray() && csListItem.size() > 0) {
	                    System.out.println("csListItem array is non-null and contains elements.");
	                } else {
	                    System.out.println("csListItem array is null or empty.");
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		  
	  }
	  
	  @Test
	  public void checkJsonObjectIsNonNull() throws IOException {
		  String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
			String jsonObject = readJsonFileUsingFiles(filePath); 
			try {
	            // Parse JSON string to Java object
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(jsonObject);

	            // Check if the 'data' object is non-null
	            if (jsonNode.has("data") && !jsonNode.get("data").isNull()) {
	                System.out.println("'data' object is non-null.");
	            } else {
	                System.out.println("'data' object is null or missing.");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
		  
	  }
	  
	  private static boolean checkValueExistence(JsonNode jsonNode, String valueToFind) {
	        // Traverse through the JSON data to find the value
	        if (jsonNode.isObject()) { // true 
	            // Check each field in the object
	            for (JsonNode field : jsonNode) {
	            //	System.out.println(field);
	                if (checkValueExistence(field, valueToFind)) {
	                    return true;
	                }
	            }
	        } else if (jsonNode.isArray()) {
	            // Check each element in the array
	            for (JsonNode element : jsonNode) {
	            	System.out.println(element);
	                if (checkValueExistence(element, valueToFind)) {
	                    return true;
	                }
	            }
	        } else if (jsonNode.isTextual() && jsonNode.asText().equals(valueToFind)) {
	        	//System.out.println(jsonNode);
	            // Check if the node is a text node and its value equals to the valueToFind
	            return true;
	        }

	        return false;
	    }
	  
		
		@Test
		   public void jsonDataParsing() throws IOException {
			String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

			String json = readJsonFileUsingBufferedReader(filePath);
			 JSONObject jsonObject = new JSONObject(json);

		        // Traverse JSON dynamically
		        traverseJson(jsonObject);
			   
		   }
		
		@Test
		public void dataTypeValidationOfNodes() throws IOException {

			 String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

				String json = readJsonFileUsingBufferedReader(filePath);
				 ObjectMapper objectMapper = new ObjectMapper();

		            // Parse JSON string into JsonNode
		            JsonNode jsonNode = objectMapper.readTree(json);
		            checkDataTypeRecursively(jsonNode);
			
		}
		 
		 @Test
		 public void checkDataTypeRecursively(JsonNode jsonNode) throws IOException {
			 
			
		            Iterator<Entry<String, JsonNode>> fields = jsonNode.fields();
			        while (fields.hasNext()) {
			            Entry<String, JsonNode> entry = fields.next();
			            String fieldName = entry.getKey();
			            JsonNode fieldValue = entry.getValue();

			            // Determine data type of the field value
			            if (fieldValue.isTextual()) { // status
			                System.out.println(fieldName + " (Text/String): " + fieldValue.asText());
			            } else if (fieldValue.isBoolean()) {
			                System.out.println(fieldName + " (Boolean): " + fieldValue.asBoolean());
			            } else if (fieldValue.isInt()) {
			                System.out.println(fieldName + " (Integer): " + fieldValue.asInt());
			            } else if (fieldValue.isLong()) {
			                System.out.println(fieldName + " (Long): " + fieldValue.asLong());
			            } else if (fieldValue.isDouble()) {
			                System.out.println(fieldName + " (Double): " + fieldValue.asDouble());
			            } else if (fieldValue.isArray()) {
			                System.out.println(fieldName + " (Array)");
			                for (JsonNode arrayItem : fieldValue) {
			                    checkDataTypeRecursively(arrayItem); // Recursively check each array element
			                }
			            } else if (fieldValue.isObject()) {
			                System.out.println(fieldName + " (Object)");
			                checkDataTypeRecursively(fieldValue); // Recursively check nested object
			            } else if (fieldValue.isNull()) {
			                System.out.println(fieldName + " (Null)");
			            } else {
			                System.out.println(fieldName + " (Unknown data type)");
			            }
			        }

			
		 }
		

	@Test
	public static void dynamicDataParsing() throws IOException {

		JSONObject jsonOb;

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		System.out.println("The json Req data is : " + jsonObject);
		jsonOb = new JSONObject(jsonObject);
		System.out.println(jsonOb);
		parseJson(jsonOb);
		parseStringArray(jsonOb);
		parseEmptyArrayData(jsonOb);
		parseEmptyArrayDataFromArray(jsonOb);

	}
	
	@Test
	public void readJsonNodeUsingObjectMapper() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		String jsonObject = readJsonFileUsingFiles(filePath);
		  try {
	            // Parse JSON string to Java objects
	            ObjectMapper mapper = new ObjectMapper();
	            JsonNode jsonNode = mapper.readTree(jsonObject);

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


	@Test
	public void dataParsingUsingJson() throws IOException {

		JSONObject obj;
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);

		obj = new JSONObject(json);
		String pageName = obj.getJSONObject("data").getString("outlets");
		JSONObject object = obj.getJSONObject("data");

		System.out.println(pageName);

		JSONArray arr = object.getJSONArray("csListItem");
		for (int i = 0; i < arr.length(); i++) {
			String iemcode = arr.getJSONObject(i).getString("itemCode");
			String itemname = arr.getJSONObject(i).getString("itemName");
			String oldmrp = arr.getJSONObject(i).getString("oldMRP");
			String newmrp = arr.getJSONObject(i).getString("newMRP");
			String oldsp = arr.getJSONObject(i).getString("oldSP");
			String newsp = arr.getJSONObject(i).getString("newSP");
			String compid = arr.getJSONObject(i).getString("compId");
			String purchaseprice = arr.getJSONObject(i).getString("purchasePrice");
			String batchnum = arr.getJSONObject(i).getString("batchNum");
			String eancode = arr.getJSONObject(i).getString("eanCode");
			String newMinSp = arr.getJSONObject(i).getString("newMinSP");
			String newMinSpcc = arr.getJSONObject(i).getString("newMinSPCC");
			String additionalamt = arr.getJSONObject(i).getString("additionalAmt");
			String changeid = arr.getJSONObject(i).getString("changeId");
			int subvaluemrp = arr.getJSONObject(i).getInt("subValueMRP");
			int subvaluesp = arr.getJSONObject(i).getInt("subValueSP");

			System.out.println(iemcode);
			System.out.println(itemname);
			System.out.println(oldmrp);
			System.out.println(newmrp);
			System.out.println(oldsp);
			System.out.println(newsp);
			System.out.println(compid);
			System.out.println(purchaseprice);
			System.out.println(batchnum);
			System.out.println(eancode);
			System.out.println(newMinSp);
			System.out.println(newMinSpcc);
			System.out.println(additionalamt);
			System.out.println(changeid);
			System.out.println(subvaluemrp);
			System.out.println(subvaluesp);

			JSONArray array = object.getJSONArray("parentItemList");
			boolean value = object.getBoolean("allowLessSp");
			System.out.println(value);
			System.out.println(array);

			String status = obj.getString("status");
			String message = obj.getString("message");
			System.out.println(status);
			System.out.println(message);

		}
	}

	@Test
	public void dynamicJSONParsing() throws IOException {

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";
		JSONObject obj;

		String json = readJsonFileUsingBufferedReader(filePath);

		obj = new JSONObject(json);
		String pageName = obj.getJSONObject("data").getString("outlets");
		JSONObject object = obj.getJSONObject("data");

		System.out.println(pageName);

		JSONArray arr = object.getJSONArray("csListItem");

		Iterator<Object> iterator = arr.iterator();

		while (iterator.hasNext()) {

			Object obj1 = iterator.next();
			System.out.println(obj1);
		}

		JSONArray array = object.getJSONArray("parentItemList");
		boolean value = object.getBoolean("allowLessSp");
		System.out.println(value);
		System.out.println(array);

		String status = obj.getString("status");
		String message = obj.getString("message");
		System.out.println(status);
		System.out.println(message);
	}

	@Test
	public void dynamicJsonParsingUsingDataBind() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);

		ObjectMapper mapper = new ObjectMapper();
		DataResponse dataResponse = mapper.readValue(json, DataResponse.class);
		System.out.print(dataResponse.toString());

		// Now you can access the parsed data
		System.out.println("Status: " + dataResponse.getStatus());
		System.out.println("Message: " + dataResponse.getMessage());

		jsondatareading.Data data = dataResponse.getData();

		System.out.println("Outlets: " + data.getOutlets());

		List<jsondatareading.CsListItem> csListItems = data.getCsListItem();
		for (jsondatareading.CsListItem csListItem : csListItems) {
			System.out.println("Item Name: " + csListItem.getItemName());
			System.out.println("Old MRP: " + csListItem.getOldMRP());

		}
	}
	
	
	
	
	@Test
	public void dynamicJSONParse() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);
		JsonElement jsonElement = JsonParser.parseString(json);

		// Traverse JSON dynamically
		traverseJson(jsonElement);
		
	}
	
	@Test
	public void traverseNodesOfJson() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);
		JsonElement jsonElement = JsonParser.parseString(json);

		// Traverse JSON dynamically
		traverseJsonNodes(jsonElement);
		
	}
	
	@Test
	public void parseUsingJsonIterator() throws IOException {
		
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);
		 ObjectMapper mapper = new ObjectMapper();
		    JsonNode rootNode = mapper.readTree(json);

		    // Get the "data" object
		    JsonNode dataNode = rootNode.get("data");
		    
		    System.out.println("The Root is :" + dataNode);

		    // Iterate over entries of the "data" object
		    Iterator<Entry<String, JsonNode>> fields = dataNode.fields();
		    while (fields.hasNext()) {
		        Entry<String, JsonNode> entry = fields.next();
		        String key = entry.getKey();
		        JsonNode value = entry.getValue();
		        System.out.println("Key: " + key);
		        System.out.println("Value: " + value);
		        System.out.println(); // Empty line for separation
		
	}
	}
	
	@Test
	public void nodeDynamicTraversal() throws IOException {
		
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);
		 ObjectMapper mapper = new ObjectMapper();
	        JsonNode jsonNode = mapper.readTree(json);

	        // Traverse JSON dynamically
	        traverseJson(jsonNode);
		
	}
	
	@Test
	public void dynamicJsonParsing() throws IOException {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\reqJson.json";

		String json = readJsonFileUsingBufferedReader(filePath);
		ObjectMapper objectMapper = new ObjectMapper();
        try {
            // Parse the JSON string into a JsonNode
            JsonNode rootNode = objectMapper.readTree(json);

            // Access the "data" node
            JsonNode dataNode = rootNode.get("data");
            if (dataNode != null) {
                // Access the "outlets" node
                String outlets = dataNode.get("outlets").asText();
                System.out.println("Outlets: " + outlets);

                // Access the "csListItem" array
                JsonNode csListItemNode = dataNode.get("csListItem");
                if (csListItemNode.isArray()) {
                    for (JsonNode itemNode : csListItemNode) {
                        String itemCode = itemNode.get("itemCode").asText();
                        String itemName = itemNode.get("itemName").asText();
                        String oldMRP = itemNode.get("oldMRP").asText();
                        String newMRP = itemNode.get("newMRP").asText();
                        String oldSP = itemNode.get("oldSP").asText();
                        String newSP = itemNode.get("newSP").asText();
                        String purchasePrice = itemNode.get("purchasePrice").asText();
                       double l = itemNode.get("subValueMRP").asDouble();
                        

                        // Print the details of each item
                        System.out.println("Item Code: " + itemCode);
                        System.out.println("Item Name: " + itemName);
                        System.out.println("Old MRP: " + oldMRP);
                        System.out.println("New MRP: " + newMRP);
                        System.out.println("Old SP: " + oldSP);
                        System.out.println("New SP: " + newSP);
                        System.out.println("Purchase Price: " + purchasePrice);
                        System.out.println("subValueMRP Price: " + l);
                    }
                }

                // Access the "allowLessSp" node
                boolean allowLessSp = dataNode.get("allowLessSp").asBoolean();
                System.out.println("Allow Less SP: " + allowLessSp);
            }

            // Access the "status" and "message" nodes
            String status = rootNode.get("status").asText();
            String message = rootNode.get("message").asText();
            System.out.println("Status: " + status);
            System.out.println("Message: " + message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
	 private static void traverseJson(JsonNode jsonNode) {
	    	//System.out.println(jsonNode);
	        if (jsonNode.isObject()) {
	        
	            jsonNode.fields().forEachRemaining(entry -> {
	                String key = entry.getKey();
	                JsonNode value = entry.getValue();
	                System.out.print(key + ": ");
	                if (value.isTextual() || value.isFloat()|| value.isDouble() || value.isBoolean()) {
	                    System.out.println(value.asText());
	                } else if (value.isObject() || value.isArray()) {
	                    traverseJson(value);
	                }
	            });
	        } else if (jsonNode.isArray()) {//Array
	        	 
	        	if(jsonNode.isEmpty()) {
	        		System.out.println(jsonNode);
	        	}
	        	else {
	            jsonNode.forEach(element -> traverseJson(element));
	        }
	    }
	    }
	 
	
	
	private static void traverseJsonNodes(JsonElement jsonElement) {
		
		if (jsonElement.isJsonObject()) {
			JsonObject jsonObject = jsonElement.getAsJsonObject();
			//System.out.println("The jsonobject is :" + jsonElement);
			for (String key : jsonObject.keySet()) {
				JsonElement value = jsonObject.get(key); // data , CsListItem
				System.out.print(key + ": ");
				if (value.isJsonPrimitive()) { // jsonPrimitive it sense the value should be of Either String or Other
												// Primitive Types.

					System.out.println(value.getAsJsonPrimitive().getAsString());
				} else if (value.isJsonObject() || value.isJsonArray()) { // true since it is an array.
					traverseJson(value);
				}
			}
		} else if (jsonElement.isJsonArray()) { // true
			JsonArray jsonArray = jsonElement.getAsJsonArray();
			
			if(jsonArray.isEmpty()) {
				
				System.out.println(jsonArray);
			}
			else {

			for (JsonElement arrayElement : jsonArray) {

				traverseJson(arrayElement);
			}
		}
	}
}
	private static void traverseJson(JsonElement jsonElement) {
		if (jsonElement.isJsonObject()) { // true
			JsonObject jsonObject = jsonElement.getAsJsonObject();
			// System.out.println("The JSON Object is : " + jsonObject);
			for (String key : jsonObject.keySet()) {
				JsonElement value = jsonObject.get(key);
				// System.out.println("The value is : " + value);
				traverseJson(value);

			}
		} else if (jsonElement.isJsonArray()) { // true since it is JSON Array.
			JsonArray jsonArray = jsonElement.getAsJsonArray();
			if (jsonArray.isEmpty()) {

				System.out.println(jsonArray);
			}

			else {

				for (JsonElement element : jsonArray) {
					traverseJson(element);

				}
			}
		}

		else {

			// Handle primitive values
			System.out.println(jsonElement);
		}
	}
	
	  private static void traverseJson(JSONObject jsonObject) {
	    	
	        for (String key : jsonObject.keySet()) {
	        	
	            Object value = jsonObject.get(key);
	         //   System.out.println("The value is : " + value);

	            if (value instanceof JSONObject) { 
	               
	                traverseJson((JSONObject) value);
	            } else if (value instanceof JSONArray) { 
	            	
	            	JSONArray emparr =(JSONArray)value;
	            	int l =emparr.length();
	            	if(l==0) {
	            		
	            		System.out.println(key + ": " + value);
	            	}
	            	else {
	              
	                JSONArray array = (JSONArray) value; 
	                for (int i = 0; i <array.length(); i++) { //0<1
	                    traverseJson(array.getJSONObject(i));
	                }
	            } 
	         }
	            else {
	                System.out.println(key + ": " + value);
	            }
	            
	        }
	    }

	public static void parseJson(JSONObject jsonOb) {
		if (null != jsonOb) { // true

			Iterator<String> keys = jsonOb.keys();
			while (keys.hasNext()) {
				String key = keys.next();
				if (jsonOb.get(key) instanceof JSONObject) {
					parseJson((JSONObject) jsonOb.get(key));
				}
				if (jsonOb.get(key) instanceof JSONArray) {
					JSONArray jsonArray = (JSONArray) jsonOb.get(key);
					for (int i = 0; i < jsonArray.length(); i++) {
						Object jsonObj = jsonArray.get(i);
						if (jsonObj instanceof JSONObject) {
							parseJson((JSONObject) jsonObj);
						}
						checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
					}

				}

				checkFormatOfJSONKey(key, jsonOb.get(key), jsonOb);
			}

		}
	}

	public static void parseStringArray(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();
				if (jsonobject.get(key) instanceof JSONArray) {
					JSONArray jsonArray = (JSONArray) jsonobject.get(key);

					for (int i = 0; i < jsonArray.length(); i++) { // 0 < =0
						Object obj = jsonArray.get(i);

						checkFormatOfJsonArray(key, obj);

					}
				}
			}
		}
	}

	public static void parseEmptyArrayDataFromArray(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();

				if (jsonobject.get(key) instanceof JSONArray) {

					JSONArray jsonArray = (JSONArray) jsonobject.get(key);

					checkFormatOfArray(key, jsonArray, jsonobject);

				}

			}
		}
	}

	public static void parseEmptyArrayData(JSONObject jsonobject) {
		if (null != jsonobject) {

			Iterator<String> keys = jsonobject.keys();
			while (keys.hasNext()) {
				String key = keys.next();

				Object obj = jsonobject.get(key);
				System.out.println(obj);

				if (jsonobject.get(key) instanceof JSONObject) {

					JSONObject o = (JSONObject) jsonobject.get(key);

					Iterator<String> iterator = o.keys();
					String key1 = iterator.next();

					if (key1 instanceof Object) {

						JSONArray jsonArray = (JSONArray) o.get(key1);

						List<Object> listarray = jsonArray.toList();

						boolean emptyarray = listarray.isEmpty();
						if (emptyarray == true && listarray.size() == 0) {

							checkFormat(key1, listarray, o);

						}
						int jsonarraylength = jsonArray.length();

						for (int i = 0; i < jsonarraylength; i++) { // 0<=0
							Object jsonobj = jsonArray.get(i);
							System.out.println(jsonobj);
							checkFormatOfArray(key1, jsonArray, o);

						}

					}
				}
			}
		}
	}

	public static void checkFormatOfJSONKey(String key, Object obj, JSONObject jsonObject) {

		if (obj instanceof String) {
			System.out.println("key is  :" + key + " and value is :" + jsonObject.getString(key));

		}

		if (obj instanceof Boolean) {
			System.out.println("key is :" + key + " and value is :" + jsonObject.getBoolean(key));
		}
		if (obj instanceof Integer) {
			System.out.println("key is  :" + key + " and value is :" + jsonObject.getInt(key));
		}
		if (obj instanceof Long) {
			System.out.println("key is :" + key + " and value is :" + jsonObject.getLong(key));
		}
		if (obj instanceof BigDecimal) {
			System.out.println("key is :" + key + " and value is :" + jsonObject.getBigDecimal(key));
		}
		if (obj instanceof BigInteger) {
			System.out.println("key is :" + key + " and value is :" + jsonObject.getBigInteger(key));
		}

		
		if (obj instanceof Double) {
			System.out.println("key is  :" + key + " and value is :" + jsonObject.getDouble(key));
		}

	}

	public static void checkFormatOfJsonArray(String key, Object Object) {

		if (key instanceof String) {

			System.out.println("key is  :" + key + " and value is :" + Object);

		} else {

			System.out.println("key is  :" + key + " value is  empty:" + Object);
		}

	}

	public static void checkFormatOfArray(String key, JSONArray array, JSONObject obj) {

		if (array instanceof JSONArray && obj instanceof JSONObject) {

			JSONArray jsonArray = (JSONArray) obj.get(key);

			List<Object> list = jsonArray.toList();
			System.out.println(list);
			boolean b = list.isEmpty(); // true
			if (!b) {

				System.out.println("The key Node  is  :" + key + " and value of the Node is :" + array);

			} else {

				System.out.println("The key Node is   :" + key + " value of the Node is :" + array);
			}
		}

	}

	private static void checkFormat(String k, List<Object> listarray, JSONObject o) {
		if (listarray instanceof List) {

			boolean value = listarray.isEmpty();
			if (value) {

				System.out.println("The key Node is  :" + k + " and value is :" + listarray);
			} else {
				System.out.println("The key Node is  :" + k + " does not contain an empty value");
			}

		}
	}

	public static String readJsonFileUsingFiles(String filePath) throws IOException {
		byte[] encoded = Files.readAllBytes(Paths.get(filePath));
		return new String(encoded);
	}

	public static String readJsonFileUsingBufferedReader(String filePath) throws IOException {
		StringBuilder content = new StringBuilder();

		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				content.append(line);
			}
		}

		return content.toString();
	}
}
