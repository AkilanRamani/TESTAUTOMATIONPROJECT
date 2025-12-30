package jsondatareading;

import org.json.JSONArray;
import org.json.JSONObject;

public class datalength {
	
	 public static void main(String[] args) {
	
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

     try {
         // Parse the JSON string
         JSONObject jsonObject = new JSONObject(jsonString);

         // Access 'data' object
         JSONObject dataObject = jsonObject.getJSONObject("data");

         // Access 'parentItemList' array
         JSONArray parentItemList = dataObject.getJSONArray("parentItemList");

         // Get length of 'parentItemList' array
         int parentItemListLength = parentItemList.length();

         // Print the length
         System.out.println("Length of 'parentItemList': " + parentItemListLength);

     } catch (Exception e) {
         e.printStackTrace(); // Handle JSON exceptions as needed
     }
 }

}
