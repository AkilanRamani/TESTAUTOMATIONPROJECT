package jsondatareading;

import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonParser12 {

	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {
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

	        ObjectMapper mapper = new ObjectMapper();
	        DataResponse dataResponse = mapper.readValue(jsonString, DataResponse.class);
	        System.out.print(dataResponse.toString());
	      
	        // Now you can access the parsed data
	        System.out.println("Status: " + dataResponse.getStatus());
	        System.out.println("Message: " + dataResponse.getMessage());

	        Data data = dataResponse.getData();
	       
	        System.out.println("Outlets: " + data.getOutlets());

	        List<CsListItem> csListItems = data.getCsListItem();
	        for (CsListItem csListItem : csListItems) {
	            System.out.println("Item Name: " + csListItem.getItemName());
	            System.out.println("Old MRP: " + csListItem.getOldMRP());
	           
	        }
	    }

	}


