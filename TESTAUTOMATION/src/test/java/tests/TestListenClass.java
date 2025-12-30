package tests;

import static org.testng.Assert.assertEquals;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

@Listeners(tests.MyListeners.class)
public class TestListenClass {

	Response res = null;
	String responseBody = null;
	RequestSpecification httpRequest = null;


	@Test
	public void fetchOutletDetails() {

		res = getResBody();

		System.out.println("The test is : " + res.asPrettyString());

		assertEquals(200, res.getStatusCode());

		JsonPath jp = new JsonPath(res.asPrettyString());
		String o = (String) jp.get("data[0].outletName");
		Assert.assertEquals("ARUN SUPERMARKET", o);
		int id = (int) jp.get("data[0].outletId");

		Assert.assertEquals(101, id);
	}

	@Test
	public void test() {

		res = getResBody1();
		System.out.println(res.asPrettyString());

	}

	public String getCookieID() {
		return "JSESSIONID=F4A05A70EA987F6BDB5253CB1AC2293A.jvm1;";

	}

	public Response getResBody() {

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer";

		httpRequest = RestAssured.given();
		httpRequest.header("Cookie", "JSESSIONID=96212875291F308BC76254D4ECD0A510.jvm1;");
		res = httpRequest.request(Method.GET, "/outlet-specific?offerId=0&process=outletspecific");

		System.out.println("Status received" + res.getStatusLine());
		// System.out.println("Response" + res.asPrettyString());

		return res;

	}

	public Response getResBody1() {

		RestAssured.baseURI = "https://reqres.in";

		httpRequest = RestAssured.given();
		// httpRequest.header("Cookie","JSESSIONID=96212875291F308BC76254D4ECD0A510.jvm1;");
		res = httpRequest.request(Method.GET, "/api/users?page=2");

		System.out.println("Status received" + res.getStatusLine());
		// System.out.println("Response" + res.asPrettyString());

		return res;

	}

	public Response saveOffer() throws IOException {
		
		 JSONObject offerRequest = new JSONObject();

	        // Mode
	        offerRequest.put("mode", "ADD");

	        // offerPromotionModel
	        JSONObject offerPromotionModel = new JSONObject();
	        offerPromotionModel.put("isParent", 1);
	        offerPromotionModel.put("familyName", "Item - Disc %");
	        offerPromotionModel.put("familyId", 5);
	        offerPromotionModel.put("verticalName", "SUPER MARKET");
	        offerPromotionModel.put("familyType", "Dis %");
	        offerPromotionModel.put("familyDesc", "Buy X and Y and get N % discount offer on X");
	        offerPromotionModel.put("offerName", getString()); //generateSecureRandomString(20).
	        offerPromotionModel.put("offerTypeId", 1);
	        offerPromotionModel.put("applySpan", 1);
	        offerPromotionModel.put("itemUomWiseOffer", 0);
	        offerPromotionModel.put("offerOnEachItem", 1);
	        offerPromotionModel.put("offerOnMrp", 0);
	        offerPromotionModel.put("batchWiseOffer", 0);
	        offerPromotionModel.put("blockSalesReturn", 0);
	        offerPromotionModel.put("allowMaxQuantity", 0);
	        offerPromotionModel.put("smsDesc", "");
	        offerPromotionModel.put("offerId", 71);
	        offerPromotionModel.put("productPackType", 1);
	        offerPromotionModel.put("offerPackType", 1);
	        offerPromotionModel.put("schemeType", 1);
	        offerPromotionModel.put("offerNature", 1);

	        offerRequest.put("offerPromotionModel", offerPromotionModel);

	        // offerBillGridModel
	        JSONObject offerBillGridModel = new JSONObject();
	        offerBillGridModel.put("offerExtraQty", 0);
	        offerBillGridModel.put("offerExtraCondition", 1);

	        offerRequest.put("offerBillGridModel", offerBillGridModel);

	        // offerScheduleGetModel
	        JSONObject offerScheduleGetModel = new JSONObject();
	        offerScheduleGetModel.put("offerPeriod", 1);
	        offerScheduleGetModel.put("happyDays", 0);
	        offerScheduleGetModel.put("happyHours", 0);
	        offerScheduleGetModel.put("offerForFirstNCustomers", 0);
	        offerScheduleGetModel.put("nCustomers", 0);
	        offerScheduleGetModel.put("customerType", 0);
	        offerScheduleGetModel.put("everyNBill", 0);
	        offerScheduleGetModel.put("offerOnNextShopping", 0);
	        offerScheduleGetModel.put("isCustCatOff", 0);
	        offerScheduleGetModel.put("applyForCust", 0);
	        offerScheduleGetModel.put("overrideOffer", 0);
	        offerScheduleGetModel.put("custSpecificOffer", 0);
	        offerScheduleGetModel.put("loyaltySlab", 0);
	        offerScheduleGetModel.put("happyDates", 0);
	        offerScheduleGetModel.put("offerSalesPeriod", 0);
	        offerScheduleGetModel.put("offerToDate", "2024-07-15 12:40:54");
	        offerScheduleGetModel.put("offerFromDate", "2024-07-14 12:40:54");
	        offerScheduleGetModel.put("salesPeriodMin", "2024-07-13T07:10:54.117Z");
	        offerScheduleGetModel.put("salesPeriodFrom", "");
	        offerScheduleGetModel.put("salesPeriodTo", "");
	        offerScheduleGetModel.put("loyaltyPoint", 0);

	        // happyDayDetails
	        JSONArray happyDayDetails = new JSONArray();
	        JSONObject sunday = new JSONObject();
	        sunday.put("dayNumber", 1);
	        sunday.put("dayName", "Sunday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(sunday);
	        
	        JSONObject monday = new JSONObject();
	        sunday.put("dayNumber", 2);
	        sunday.put("dayName", "Monday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(monday);
	        
	        JSONObject tuesday = new JSONObject();
	        sunday.put("dayNumber", 3);
	        sunday.put("dayName", "Tuesday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(tuesday);
	        
	        JSONObject wednesday = new JSONObject();
	        sunday.put("dayNumber", 4);
	        sunday.put("dayName", "Wednesday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(wednesday);
	        
	        JSONObject thursday  = new JSONObject();
	        sunday.put("dayNumber", 5);
	        sunday.put("dayName", "Thursday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(thursday);
	        
	        JSONObject friday  = new JSONObject();
	        sunday.put("dayNumber", 6);
	        sunday.put("dayName", "Friday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(friday);
	        
	        JSONObject saturday  = new JSONObject();
	        sunday.put("dayNumber", 7);
	        sunday.put("dayName", "Saturday");
	        sunday.put("dayStatus", 0);
	        happyDayDetails.put(saturday);
	        

	        offerScheduleGetModel.put("happyDayDetails", happyDayDetails);

	        // happyHourDetails
	        JSONArray happyHourDetails = new JSONArray();
	        JSONObject happyHour = new JSONObject();
	        happyHour.put("happyHourFrom", "00:00");
	        happyHour.put("happyHourTo", "00:00");
	        happyHour.put("uniqueIndex", 0);
	        happyHourDetails.put(happyHour);

	        offerScheduleGetModel.put("happyHourDetails", happyHourDetails);
	        offerScheduleGetModel.put("happyHourUniqueIndex", 0);

	        // customerTypeDetails
	        JSONArray customerTypeDetails = new JSONArray();
	        JSONObject defaultCustomerType = new JSONObject();
	        defaultCustomerType.put("customerTypeId", 0);
	        defaultCustomerType.put("isApplicable", 0);
	        defaultCustomerType.put("customerTypeName", "DEFAULT");
	        customerTypeDetails.put(defaultCustomerType);

	        JSONObject defaultCustomerType1 = new JSONObject();
	        defaultCustomerType.put("customerTypeId", 1);
	        defaultCustomerType.put("isApplicable", 0);
	        defaultCustomerType.put("customerTypeName", "NORMAL");
	        customerTypeDetails.put(defaultCustomerType1);
	        
	        JSONObject defaultCustomerType12 = new JSONObject();
	        defaultCustomerType.put("customerTypeId", 3);
	        defaultCustomerType.put("isApplicable", 0);
	        defaultCustomerType.put("customerTypeName", "AAA");
	        customerTypeDetails.put(defaultCustomerType12);
	        
	        JSONObject defaultCustomerType123 = new JSONObject();
	        defaultCustomerType.put("customerTypeId", 8);
	        defaultCustomerType.put("isApplicable", 0);
	        defaultCustomerType.put("customerTypeName", "CUST TYPE RE");
	        customerTypeDetails.put(defaultCustomerType123);
	        
	        offerScheduleGetModel.put("customerTypeDetails", customerTypeDetails);
	        
	        JSONArray nbilldetails = new JSONArray();
	        JSONObject billdetails = new JSONObject();
	        billdetails.put("nBillNumber", 0);
	        billdetails.put("onEvery", 0);
	        
	        nbilldetails.put(billdetails);
	        
	        offerScheduleGetModel.put("everyNBillDetails",nbilldetails );
	        offerScheduleGetModel.put("startDay", 0);
	        offerScheduleGetModel.put("endDay", 0);

	        offerRequest.put("offerScheduleGetModel", offerScheduleGetModel);

	        // offerOutletSpecificHdrModel
	        JSONObject offerOutletSpecificHdrModel = new JSONObject();

	        // offerOutletSpecificModels
	        JSONArray offerOutletSpecificModels = new JSONArray();

	        JSONObject outlet1 = new JSONObject();
	        outlet1.put("outletId", 101);
	        outlet1.put("outletName", "ARUN SUPERMARKET");
	        outlet1.put("confirmation", 1);
	        outlet1.put("status", 1);
	        outlet1.put("sendOutlet", 1);
	        outlet1.put("areaName", "NA");
	        outlet1.put("vatAreaName", "CHENNAI");
	        outlet1.put("toolsConfig", "Hi arun");
	        offerOutletSpecificModels.put(outlet1);

	        JSONObject outlet2 = new JSONObject();
	        outlet2.put("outletId", 102);
	        outlet2.put("outletName", "DHEVA SUPERMARKET");
	        outlet2.put("confirmation", 1);
	        outlet2.put("status", 1);
	        outlet2.put("sendOutlet", 1);
	        outlet2.put("areaName", "NA");
	        outlet2.put("vatAreaName", "CHENNAI");
	        outlet2.put("toolsConfig", "tools31");
	        offerOutletSpecificModels.put(outlet2);

	        offerOutletSpecificHdrModel.put("offerOutletSpecificModels", offerOutletSpecificModels);

	        offerRequest.put("offerOutletSpecificHdrModel", offerOutletSpecificHdrModel);

	        // offerProductsRequestModel
	        JSONObject offerProductsRequestModel = new JSONObject();
	        offerProductsRequestModel.put("offerProductRequestModels", new JSONArray());

	        offerRequest.put("offerProductsRequestModel", offerProductsRequestModel);

	        // offerIssuesRequestModel
	        JSONObject offerIssuesRequestModel = new JSONObject();
	        offerIssuesRequestModel.put("offerIssueRequestModels", new JSONArray());

	        offerRequest.put("offerIssuesRequestModel", offerIssuesRequestModel);

	        // offerCustomersHdrModel
	        JSONObject offerCustomersHdrModel = new JSONObject();
	        offerCustomersHdrModel.put("offerCustomersModels", new JSONArray());

	        offerRequest.put("offerCustomersHdrModel", offerCustomersHdrModel);

	        // offerCustCatHdrModel
	        JSONObject offerCustCatHdrModel = new JSONObject();
	        offerCustCatHdrModel.put("offerCustCatModels", new JSONArray());

	        offerRequest.put("offerCustCatHdrModel", offerCustCatHdrModel);
	        String jsonString = offerRequest.toString();
	        RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
	       
			httpRequest = RestAssured.given();
			 httpRequest.header("Cookie", "JSESSIONID=4AA3E3A6BB0AFC27CDB093AF99804361.jvm1;");
			 httpRequest.header("Content-Type", "application/json");
			 res = httpRequest.body(jsonString).when().post("/rest/offer/save").thenReturn();

			//System.out.println("Status received" + r.getStatusLine());
			// System.out.println("Response" + r.asPrettyString());
			return res;      
	       
	}
	
	@Test
	public void readingFileFromExtFile() throws IOException {
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
        Path path = Paths.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerData.json");
        //File f = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerData.json");
        String content = Files.readString(path);
		httpRequest = RestAssured.given();
		 httpRequest.header("Cookie", "JSESSIONID=4AA3E3A6BB0AFC27CDB093AF99804361.jvm1;");
		 httpRequest.header("Content-Type", "application/json");
		 res = httpRequest.body(content).when().post("/rest/offer/save").thenReturn();

		System.out.println("Status received" + res.getStatusLine());
		 System.out.println("Response" + res.asPrettyString());
		
	}
	

	public Response passingRequestUsingJsonFile() throws IOException {
		
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
       
      
        
        StringBuffer content = new StringBuffer();
        try (FileReader reader = new FileReader("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerData.json");
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        //String content = Files.readString(path);
		httpRequest = RestAssured.given();
		 httpRequest.header("Cookie", "JSESSIONID=4AA3E3A6BB0AFC27CDB093AF99804361.jvm1;");
		 httpRequest.header("Content-Type", "application/json");
		 res = httpRequest.body(content.toString()).when().post("/rest/offer/save").thenReturn();

		System.out.println("Status received" + res.getStatusLine());
		 System.out.println("Response" + res.asPrettyString());
		
		return res;
	
		 }
		
	


	@Test
	public void saveOff() throws IOException {
		 res =saveOffer();
		System.out.println(res.asPrettyString());
	
	}

	@Test
	public void getOfferDetails() throws IOException {
		 res =passingRequestUsingJsonFile();
		System.out.println(res.asPrettyString());
	
	}
	public String randomStringGeneration() {
		final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	    final int LENGTH = 10;
	    Random random = new Random();
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();	
	}

	
	public String getString() {
	return  UUID.randomUUID().toString();
    
}
	
	@Test
	public void flatOfferFilter() throws JsonProcessingException, JSONException {
		
		        // Create the main JSON object
		        JSONObject mainJson = new JSONObject();
		        
		        // Add simple key-value pairs
		        mainJson.put("screenCode", "flatOffer");
		        mainJson.put("screenName", "Flat Offer");
		        mainJson.put("filterMaxHistory", 10);
		        mainJson.put("replaceIfExists", true);

		        // Create the filterInfo JSONArray
		        JSONArray filterInfoArray = new JSONArray();
		        
		        // Create first filterInfo JSONObject
		        JSONObject filter1 = new JSONObject();
		        filter1.put("filterValue", "1N60000005");
		        filter1.put("filterValueDescription", "ARUN SUPERMARKET");
		        filter1.put("filterName", "Supplier");
		        filter1.put("filterCode", "supplier");
		        
		        // Add first filterInfo JSONObject to the array
		        filterInfoArray.put(filter1);
		        
		        // Create second filterInfo JSONObject
		        JSONObject filter2 = new JSONObject();
		        JSONArray filterValues = new JSONArray();
		        filterValues.put(5);
		        filterValues.put(6);
		        filter2.put("filterValue", filterValues);
		        
		        JSONArray filterValueDescriptions = new JSONArray();
		        filterValueDescriptions.put("CHOCOLATE ITEM 102");
		        filterValueDescriptions.put("CHOCOLATE ITEM 103");
		        filter2.put("filterValueDescription", filterValueDescriptions);
		        
		        filter2.put("filterName", "Items");
		        filter2.put("filterCode", "items");
		        
		        // Add second filterInfo JSONObject to the array
		        filterInfoArray.put(filter2);
		        
		        // Add the filterInfo JSONArray to the main JSON object
		        mainJson.put("filterInfo", filterInfoArray);
		        
		       String fullReqBody =  mainJson.toString();
		      
	            RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";
	 	       
				httpRequest = RestAssured.given();
				 httpRequest.header("Cookie",  "JSESSIONID=4AA3E3A6BB0AFC27CDB093AF99804361.jvm1;");
				 httpRequest.header("Content-Type", "application/json");
				 res = httpRequest.body(fullReqBody).when().post("rest/hq/filter/flatoffer").thenReturn();
                System.out.println( res.asPrettyString());
                
                Assert.assertEquals(res.getStatusCode(), 200);
	
	
	}
	
	@Test
	public void flatOfferFilterDetails() {
		try {
            // Create instances of model classes
            FilterInfo filter1 = new FilterInfo();
            filter1.setFilterValue("1N60000005");
            filter1.setFilterValueDescription("ARUN SUPERMARKET");
            filter1.setFilterName("Supplier");
            filter1.setFilterCode("supplier");

            FilterInfo filter2 = new FilterInfo();
            filter2.setFilterValue(Arrays.asList(5, 6));
            filter2.setFilterValueDescription(Arrays.asList("CHOCOLATE ITEM 102", "CHOCOLATE ITEM 103"));
            filter2.setFilterName("Items");
            filter2.setFilterCode("items");

            RequestPayload requestPayload = new RequestPayload();
            requestPayload.setScreenCode("flatOffer");
            requestPayload.setScreenName("Flat Offer");
            requestPayload.setFilterMaxHistory(10);
            requestPayload.setReplaceIfExists(true);
            requestPayload.setFilterInfo(Arrays.asList(filter1, filter2));

            ObjectMapper objectMapper = new ObjectMapper();

            // Serialize the object to a JSON string
            String jsonPayload = objectMapper.writeValueAsString(requestPayload);

            // Send a POST request using Rest Assured
            Response response = RestAssured.given()
                .contentType("application/json").header("Cookie","JSESSIONID=4AA3E3A6BB0AFC27CDB093AF99804361.jvm1;" )
                .body(jsonPayload) // Pass the JSON string as the body
                .post("http://10.63.39.201:8181/RayMedi_HQ/rest/hq/filter/flatoffer"); // Replace with your URL

            // Print the response for debugging
            System.out.println("Response Body: " + response.getBody().asString());

            // Assert response status code
            Assert.assertEquals(response.getStatusCode(), 200); // or other expected status code

        } catch (Exception e) {
            e.printStackTrace();
        }
		
	}
		


	    public static String generateSecureRandomString(int length) {
	    	 final SecureRandom RANDOM = new SecureRandom();
	        byte[] bytes = new byte[length]; // bytes of 20 length.
	        RANDOM.nextBytes(bytes);

	        try {
	            MessageDigest digest = MessageDigest.getInstance("SHA-256");
	            byte[] hash = digest.digest(bytes);
	            System.out.println("The length is :" + hash);
	            StringBuilder sb = new StringBuilder();
	            for (byte b : hash) {
	            	
	                sb.append(String.format("%02x", b));
	            }
	            return sb.toString().substring(0, length);
	        } catch (NoSuchAlgorithmException e) {
	            throw new RuntimeException("SHA-256 algorithm not found", e);
	        }
	    }

	    public class FilterInfo {
	        @JsonProperty("filterValue")
	        private Object filterValue; // Can be a single value or a list

	        @JsonProperty("filterValueDescription")
	        private Object filterValueDescription; // Can be a single value or a list

	        @JsonProperty("filterName")
	        private String filterName;

	        @JsonProperty("filterCode")
	        private String filterCode;

	        // Getters and setters
	        public Object getFilterValue() { return filterValue; }
	        public void setFilterValue(Object filterValue) { this.filterValue = filterValue; }

	        public Object getFilterValueDescription() { return filterValueDescription; }
	        public void setFilterValueDescription(Object filterValueDescription) { this.filterValueDescription = filterValueDescription; }

	        public String getFilterName() { return filterName; }
	        public void setFilterName(String filterName) { this.filterName = filterName; }

	        public String getFilterCode() { return filterCode; }
	        public void setFilterCode(String filterCode) { this.filterCode = filterCode; }
	    }

	    public class RequestPayload {
	        @JsonProperty("screenCode")
	        private String screenCode;

	        @JsonProperty("screenName")
	        private String screenName;

	        @JsonProperty("filterMaxHistory")
	        private int filterMaxHistory;

	        @JsonProperty("replaceIfExists")
	        private boolean replaceIfExists;

	        @JsonProperty("filterInfo")
	        private List<FilterInfo> filterInfo;

	        // Getters and setters
	        public String getScreenCode() { return screenCode; }
	        public void setScreenCode(String screenCode) { this.screenCode = screenCode; }

	        public String getScreenName() { return screenName; }
	        public void setScreenName(String screenName) { this.screenName = screenName; }

	        public int getFilterMaxHistory() { return filterMaxHistory; }
	        public void setFilterMaxHistory(int filterMaxHistory) { this.filterMaxHistory = filterMaxHistory; }

	        public boolean isReplaceIfExists() { return replaceIfExists; }
	        public void setReplaceIfExists(boolean replaceIfExists) { this.replaceIfExists = replaceIfExists; }

	        public List<FilterInfo> getFilterInfo() { return filterInfo; }
	        public void setFilterInfo(List<FilterInfo> filterInfo) { this.filterInfo = filterInfo; }
	    }
	
}