package jsondatareading;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class JsonParserRead {
	
	 public static class Data {
	        private String outlets;
	        private List<CsListItem> csListItem;
	        private List<Object> parentItemList; // Assuming parentItemList is of type Object
	        private boolean allowLessSp;

	        // Getters and setters
	        public String getOutlets() {
	            return outlets;
	        }

	        public void setOutlets(String outlets) {
	            this.outlets = outlets;
	        }

	        public List<CsListItem> getCsListItem() {
	            return csListItem;
	        }

	        public void setCsListItem(List<CsListItem> csListItem) {
	            this.csListItem = csListItem;
	        }

	        public List<Object> getParentItemList() {
	            return parentItemList;
	        }

	        public void setParentItemList(List<Object> parentItemList) {
	            this.parentItemList = parentItemList;
	        }

	        public boolean isAllowLessSp() {
	            return allowLessSp;
	        }

	        public void setAllowLessSp(boolean allowLessSp) {
	            this.allowLessSp = allowLessSp;
	        }

			public String getStatus() {
				// TODO Auto-generated method stub
				return null;
			}

			public String getMessage() {
				// TODO Auto-generated method stub
				return null;
			}
	    }

	    // CsListItem class to represent items in csListItem array
	    public static class CsListItem {
	        private String itemCode;
	        private String itemName;
	        private String oldMRP;
	        private String newMRP;
	        private String oldSP;
	        private String newSP;
	        private String compId;
	        private String purchasePrice;
	        private String batchNum;
	        private String eanCode;
	        private String newMinSP;
	        private String newMinSPCC;
	        private String additionalAmt;
	        private String changeId;
	        private double subValueMRP;
	        private double subValueSP;

	        // Getters and setters
	        public String getItemCode() {
	            return itemCode;
	        }

	        public void setItemCode(String itemCode) {
	            this.itemCode = itemCode;
	        }

	        public String getItemName() {
	            return itemName;
	        }

	        public void setItemName(String itemName) {
	            this.itemName = itemName;
	        }

	        public String getOldMRP() {
	            return oldMRP;
	        }

	        public void setOldMRP(String oldMRP) {
	            this.oldMRP = oldMRP;
	        }

	        public String getNewMRP() {
	            return newMRP;
	        }

	        public void setNewMRP(String newMRP) {
	            this.newMRP = newMRP;
	        }

	        public String getOldSP() {
	            return oldSP;
	        }

	        public void setOldSP(String oldSP) {
	            this.oldSP = oldSP;
	        }

	        public String getNewSP() {
	            return newSP;
	        }

	        public void setNewSP(String newSP) {
	            this.newSP = newSP;
	        }

	        public String getCompId() {
	            return compId;
	        }

	        public void setCompId(String compId) {
	            this.compId = compId;
	        }

	        public String getPurchasePrice() {
	            return purchasePrice;
	        }

	        public void setPurchasePrice(String purchasePrice) {
	            this.purchasePrice = purchasePrice;
	        }

	        public String getBatchNum() {
	            return batchNum;
	        }

	        public void setBatchNum(String batchNum) {
	            this.batchNum = batchNum;
	        }

	        public String getEanCode() {
	            return eanCode;
	        }

	        public void setEanCode(String eanCode) {
	            this.eanCode = eanCode;
	        }

	        public String getNewMinSP() {
	            return newMinSP;
	        }

	        public void setNewMinSP(String newMinSP) {
	            this.newMinSP = newMinSP;
	        }

	        public String getNewMinSPCC() {
	            return newMinSPCC;
	        }

	        public void setNewMinSPCC(String newMinSPCC) {
	            this.newMinSPCC = newMinSPCC;
	        }

	        public String getAdditionalAmt() {
	            return additionalAmt;
	        }

	        public void setAdditionalAmt(String additionalAmt) {
	            this.additionalAmt = additionalAmt;
	        }

	        public String getChangeId() {
	            return changeId;
	        }

	        public void setChangeId(String changeId) {
	            this.changeId = changeId;
	        }

	        public double getSubValueMRP() {
	            return subValueMRP;
	        }

	        public void setSubValueMRP(double subValueMRP) {
	            this.subValueMRP = subValueMRP;
	        }

	        public double getSubValueSP() {
	            return subValueSP;
	        }

	        public void setSubValueSP(double subValueSP) {
	            this.subValueSP = subValueSP;
	        }
	    }

	    // Method to parse JSON string and extract data dynamically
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
	    
	    public static DataResponse parseData(String jsonString) {
	    	
	    	  JSONObject jsonObject = new JSONObject(jsonString);
	    	
	    	String o =   jsonObject.getString("status");
	         String ob =   jsonObject.getString("message");
	         DataResponse response = new DataResponse();
	         response.setMessage(o);
	         response.setStatus(ob);
			return response;
	    }
	  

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
	    
	    
	    }
	
	

