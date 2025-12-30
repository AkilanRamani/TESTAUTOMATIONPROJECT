
package tests;

import static org.testng.Assert.assertEquals;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.UUID;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

@Listeners(tests.MyListeners.class)
public class RestFulwebServiceTestAutomation {

	Properties prop = null;
	InputStream input = null;
	Response res = null;
	RequestSpecification httpRequest = null;
	HashMap<String, String> map = null;

	@Test
	public void test1() throws IOException {

		res = getResponseData1();
		System.out.println(res.asPrettyString());
		System.out.println("Response status code: " + res.getStatusCode());

		System.out.println("Response body: " + res.getBody().asString());

	}

	public Response getResponseData1() throws IOException {
		boolean isValid = false;
		map = new HashMap<String, String>();

		map.put("familyName", "");
		map.put("familyId", "");
		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		String[] urisToTest = { properties };

		for (String uriString : urisToTest) {
			System.out.println("Testing URI: " + uriString);
			isValid = isValidURI(uriString);
			System.out.println("Is valid: " + isValid);

		}
		if (isValid == true) {
			RestAssured.baseURI = properties;

			httpRequest = RestAssured.given();

			httpRequest.header("Cookie", getCookieID());
			httpRequest.queryParams(map);
			res = httpRequest.get("family");

			System.out.println("Status received" + res.getStatusLine());
			// System.out.println("Response" + res.asPrettyString());

		} else {
			System.out.println("URI is an invalid and cannot Proceed Further");
		}
		return res;
	}

	public static boolean isValidURI(String uriString) {
		try {
			URI uri = new URI(uriString);
			System.out.println(uri.getHost());
			// Check if scheme is present and valid
			if (uri.getScheme() == null || !(uri.getScheme().equals("http") || uri.getScheme().equals("https"))) {
				return false;
				// false || true => true -> false .
			}
			// Optionally check for a host if needed
			if (uri.getHost() == null) {
				return false;
			}
			return true; // If all checks pass, it's considered valid
		} catch (URISyntaxException e) {
			System.out.println("URISyntaxException: " + e.getMessage());
			return false;
		}
	}

	@Test
	public void test2() throws IOException {
		res = getResponseData2();

		System.out.println(res.asPrettyString());
		System.out.println("Response status code: " + res.getStatusCode());
		System.out.println("Response body: " + res.asPrettyString());

	}

	public Response getResponseData2() throws IOException {
		String K = null;
		String V = null;
		map = new HashMap<String, String>();

		map.put("offerName", "");

		for (Map.Entry<String, String> entry : map.entrySet()) {
			String key = entry.getKey();
			String value = entry.getValue();

			K = getKey(map, value);
			V = getValue(map, key);
		}
		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		RestAssured.baseURI = properties;
		httpRequest = RestAssured.given();

		httpRequest.header("Cookie", getCookieID());

		res = httpRequest.queryParams(K, V).get("parent-offer");

		return res;

	}

	@Test
	public void test3() throws IOException {
		res = getResponseData3();

		System.out.println("Response" + res.asPrettyString());
		assertEquals(200, res.getStatusCode());

		JsonPath jp = new JsonPath(res.asPrettyString());
		String o = (String) jp.get("data[0].outletName");
		Assert.assertEquals("ARUN SUPERMARKET", o);
		int id = (int) jp.get("data[0].outletId");

		Assert.assertEquals(101, id);

	}

	public Response getResponseData3() throws IOException {

		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		RestAssured.baseURI = properties;
		httpRequest = RestAssured.given();

		httpRequest.header("Cookie", getCookieID());
		res = httpRequest.request(Method.GET, "/outlet-specific?offerId=0&process=outletspecific");
		System.out.println("Status received" + res.getStatusLine());

		return res;
	}

	@Test
	public void test4() throws IOException {
		res = getResponseData4();
		System.out.println(res.asPrettyString());
		System.out.println("Response status code: " + res.getStatusCode());
		System.out.println("Response body: " + res.asPrettyString());

	}

	public Response getResponseData4() throws IOException {
		String queryParamKey = null;
		String keyvalparam = null;
		String fullEncodedURL = null;
		String decodedURL = null;
		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		String substring = "/rest";
		int indexPoint = properties.indexOf(substring);
		if (indexPoint != -1) { // 35!=-1
			System.out.println("The index of \"" + substring + "\" is: " + indexPoint);
		} else {
			System.out.println("\"" + substring + "\" not found in the URL.");
		}

		int endIndex = indexPoint;
		String r = getSubstringExcludingEndIndex(properties, endIndex);
		StringBuffer b = new StringBuffer(r);
		String result = b.append("/api/flatofferitems").toString();

		System.out.println("Substring excluding end index " + endIndex + ": " + result);

		String queryParam = "q=status%3D%3DACTIVE";
		// String value = queryParam.split("=", 2)[1];
		String decodedValue = URLDecoder.decode(queryParam, "UTF-8");
		System.out.println("Decoded Value: " + decodedValue);
		String[] parts = decodedValue.split("=", 2);
		if (parts.length > 1) {
			String value = parts[1];
			System.out.println("Extracted Value: " + value);
			String[] part = value.split("==", 2);
			if (part.length == 2) {
				queryParamKey = part[0];

				String queryParamValue = part[1];
				keyvalparam = new StringBuffer("==").append(queryParamValue).toString();

				System.out.println("Key: " + queryParamKey);
				System.out.println("Value: " + keyvalparam);
			} else {
				System.out.println("The input string does not contain '==' or has more than one delimiter.");
			}

		} else {
			System.out.println("No value found");
		}

		try {
			// Encode the query parameter value
			String encodedQueryParamValue = URLEncoder.encode(keyvalparam, "UTF-8");
			System.out.println("the val is : " + encodedQueryParamValue);

			// Construct the full URL with the query parameter
			fullEncodedURL = appendQueryParam(result, queryParamKey, encodedQueryParamValue);

			// Decode the full URL
			decodedURL = URLDecoder.decode(fullEncodedURL, "UTF-8");

			// Print the URLs
			System.out.println("Full Encoded URL: " + fullEncodedURL);
			System.out.println("Decoded URL: " + decodedURL);

		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		if (isURLValid(decodedURL)) {

			httpRequest = RestAssured.given();

			httpRequest.header("Cookie", getCookieID());

			res = httpRequest.request(Method.GET, decodedURL);
			System.out.println("Status received" + res.getStatusLine());

			System.out.println("Status received" + res.getStatusLine());

			System.out.println("Status received" + res.getStatusLine());
			System.out.println("Status received" + res.asPrettyString());
		} else {
			System.out.println("URL Is an Invalid and Broken");
		}
		return res;
	}

	public static String appendQueryParam(String baseURL, String key, String value) {
		try {
			URI baseURI = new URI(baseURL);
			String query = baseURI.getQuery();

			String newQueryParam = key + "=" + value;
			System.out.println(newQueryParam);

			if (query == null || query.isEmpty()) {
				return baseURI.toString() + "?" + newQueryParam;
			} else {
				return baseURI.toString() + "&" + newQueryParam;
			}
		} catch (URISyntaxException e) {
			e.printStackTrace();
			return null;
		}
	}

	@Test
	public void testingURL() throws IOException {

		String encodedString = "q=status%3D%3DACTIVE";
		String decodedString = null;

		try {

			decodedString = URLDecoder.decode(encodedString, "UTF-8");

			System.out.println("Decoded String: " + decodedString);
		} catch (UnsupportedEncodingException e) {
			// Handle the case where the encoding is not supported
			e.printStackTrace();
		}

		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		String substring = "/rest";
		int indexPoint = properties.indexOf(substring);
		if (indexPoint != -1) { // 35!=-1
			System.out.println("The index of \"" + substring + "\" is: " + indexPoint);
		} else {
			System.out.println("\"" + substring + "\" not found in the URL.");
		}

		int endIndex = indexPoint;
		String r = getSubstringExcludingEndIndex(properties, endIndex);
		StringBuffer b = new StringBuffer(r);
		String result = b.append("/api/flatofferitems").append("?").append(decodedString).toString();

		System.out.println("Substring excluding end index " + endIndex + ": " + result);

		httpRequest = RestAssured.given();

		httpRequest.header("Cookie", getCookieID());
		res = httpRequest.request(Method.GET, result);
		System.out.println("Status received" + res.getStatusLine());
		System.out.println("Status received" + res.asPrettyString());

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
		offerPromotionModel.put("offerName", getString()); // generateSecureRandomString(20).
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

		JSONObject thursday = new JSONObject();
		sunday.put("dayNumber", 5);
		sunday.put("dayName", "Thursday");
		sunday.put("dayStatus", 0);
		happyDayDetails.put(thursday);

		JSONObject friday = new JSONObject();
		sunday.put("dayNumber", 6);
		sunday.put("dayName", "Friday");
		sunday.put("dayStatus", 0);
		happyDayDetails.put(friday);

		JSONObject saturday = new JSONObject();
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

		offerScheduleGetModel.put("everyNBillDetails", nbilldetails);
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
		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		RestAssured.baseURI = properties;

		httpRequest = RestAssured.given();
		httpRequest.header("Cookie", getCookieID());
		httpRequest.header("Content-Type", "application/json");
		res = httpRequest.body(jsonString).when().post("save").thenReturn();

		// System.out.println("Status received" + r.getStatusLine());
		// System.out.println("Response" + r.asPrettyString());
		return res;

	}

	@Test
	public void saveOff() throws IOException {
		res = saveOffer();
		System.out.println(res.asPrettyString());

	}

	public Response passingRequestUsingJsonFile() throws IOException {

		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		RestAssured.baseURI = properties;

		StringBuffer content = new StringBuffer();
		try (FileReader reader = new FileReader(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerData.json");
				BufferedReader bufferedReader = new BufferedReader(reader)) {
			String line;
			while ((line = bufferedReader.readLine()) != null) {
				content.append(line).append(System.lineSeparator());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		// String content = Files.readString(path);
		httpRequest = RestAssured.given();
		httpRequest.header("Cookie", getCookieID());
		httpRequest.header("Content-Type", "application/json");
		res = httpRequest.body(content.toString()).when().post("save").thenReturn();

		System.out.println("Status received" + res.getStatusLine());
		System.out.println("Response" + res.asPrettyString());

		return res;

	}

	@Test
	public void updateOffer() throws IOException {
		res = passingRequestUsingJsonFile();
		System.out.println(res.asPrettyString());

	}

	@Test
	public void readingFileFromExtFile() throws IOException {
		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		RestAssured.baseURI = properties;

		Path path = Paths.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerData.json");
		// File f = new
		// File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerData.json");
		String content = Files.readString(path);
		httpRequest = RestAssured.given();
		httpRequest.header("Cookie", getCookieID());
		httpRequest.header("Content-Type", "application/json");
		res = httpRequest.body(content).when().post("save").thenReturn();

		System.out.println("Status received" + res.getStatusLine());
		System.out.println("Response" + res.asPrettyString());

	}

	public Response flatOfferFilter() throws JSONException, IOException {

		String result = null;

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

		String fullReqBody = mainJson.toString();

		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		String searchString = "/offer";

		// Find the index of the substring "/offer"
		int index = properties.indexOf(searchString);

		// Check if the substring was found
		if (index != -1) {
			// Extract the substring starting from that index
			result = properties.substring(0, index);

			// Print the result
			System.out.println("Substring starting from index " + index + ": " + result);
		} else {
			// Handle the case where the substring was not found
			System.out.println("Substring \"" + searchString + "\" not found in the URL.");
		}
		RestAssured.baseURI = result;

		httpRequest = RestAssured.given();
		httpRequest.header("Cookie", getCookieID());
		httpRequest.header("Content-Type", "application/json");
		res = httpRequest.body(fullReqBody).when().post("hq/filter/flatoffer").thenReturn();

		Assert.assertEquals(res.getStatusCode(), 200);
		return res;

	}

	@Test
	public void flatOfferFilterDetailsLoad() throws IOException {
		res = flatOfferFilter();
		Assert.assertEquals(res.getStatusCode(), 200);
		System.out.println(res.asPrettyString());

	}

	@Test
	public void flatOfferFilterDetailsFetch() throws IOException {
		res = flatOfferFilterDetails();
		Assert.assertEquals(res.getStatusCode(), 200);
		System.out.println(res.asPrettyString());
	}

	public Response flatOfferFilterDetails() {
		String result = null;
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

			prop = getPropertiesFromConfig();
			String properties = prop.getProperty("baseURI");
			String searchString = "/offer";

			// Find the index of the substring "/offer"
			int index = properties.indexOf(searchString);

			// Check if the substring was found
			if (index != -1) {
				// Extract the substring starting from that index
				result = properties.substring(0, index);

				// Print the result
				System.out.println("Substring starting from index " + index + ": " + result);
			} else {
				// Handle the case where the substring was not found
				System.out.println("Substring \"" + searchString + "\" not found in the URL.");
			}

			RestAssured.baseURI = result;

			httpRequest = RestAssured.given();
			httpRequest.header("Cookie", getCookieID());
			httpRequest.header("Content-Type", "application/json");
			res = httpRequest.body(jsonPayload).when().post("hq/filter/flatoffer").thenReturn();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;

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
		public Object getFilterValue() {
			return filterValue;
		}

		public void setFilterValue(Object filterValue) {
			this.filterValue = filterValue;
		}

		public Object getFilterValueDescription() {
			return filterValueDescription;
		}

		public void setFilterValueDescription(Object filterValueDescription) {
			this.filterValueDescription = filterValueDescription;
		}

		public String getFilterName() {
			return filterName;
		}

		public void setFilterName(String filterName) {
			this.filterName = filterName;
		}

		public String getFilterCode() {
			return filterCode;
		}

		public void setFilterCode(String filterCode) {
			this.filterCode = filterCode;
		}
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
		public String getScreenCode() {
			return screenCode;
		}

		public void setScreenCode(String screenCode) {
			this.screenCode = screenCode;
		}

		public String getScreenName() {
			return screenName;
		}

		public void setScreenName(String screenName) {
			this.screenName = screenName;
		}

		public int getFilterMaxHistory() {
			return filterMaxHistory;
		}

		public void setFilterMaxHistory(int filterMaxHistory) {
			this.filterMaxHistory = filterMaxHistory;
		}

		public boolean isReplaceIfExists() {
			return replaceIfExists;
		}

		public void setReplaceIfExists(boolean replaceIfExists) {
			this.replaceIfExists = replaceIfExists;
		}

		public List<FilterInfo> getFilterInfo() {
			return filterInfo;
		}

		public void setFilterInfo(List<FilterInfo> filterInfo) {
			this.filterInfo = filterInfo;
		}
	}

	public Response categoryFetchDetails() throws IOException {

		prop = getPropertiesFromConfig();
		String properties = prop.getProperty("baseURI");
		RestAssured.baseURI = properties;

		String substring = "/rest";
		int indexPoint = properties.indexOf(substring);
		if (indexPoint != -1) { // 35!=-1
			System.out.println("The index of \"" + substring + "\" is: " + indexPoint);
		} else {
			System.out.println("\"" + substring + "\" not found in the URL.");
		}

		int endIndex = indexPoint;
		String r = getSubstringExcludingEndIndex(properties, endIndex);
		StringBuffer b = new StringBuffer(r);
		String result = b.append("/api/listvalues").append("?q=catID==10").toString();

		System.out.println("Substring excluding end index " + endIndex + ": " + result);
		httpRequest = RestAssured.given();

		httpRequest.header("Cookie", getCookieID());

		res = httpRequest.request(Method.GET, result);

		return res;

	}

	@Test
	public void fetchCategoryListValues() throws IOException {
		res = categoryFetchDetails();
		Assert.assertEquals(res.getStatusCode(), 200);
		System.out.println(res.asPrettyString());
	}

	public boolean isURLValid(String urlString) {
		HttpURLConnection connection = null;
		try {
			URL url = new URL(urlString);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Cookie", getCookieID());
			connection.setConnectTimeout(5000); // Set timeout to 5 seconds
			connection.setReadTimeout(5000); // Set read timeout to 5 seconds

			int responseCode = connection.getResponseCode();

			// Check if the response code is in the range of 200-299
			return (responseCode >= 200 && responseCode < 300);
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	public static String getSubstringExcludingEndIndex(String url, int endIndex) {
		if (endIndex > url.length()) {
			endIndex = url.length();
		}
		return url.substring(0, endIndex);
	}

	public static <K, V> K getKey(Map<K, V> map, V value) {
		for (Map.Entry<K, V> entry : map.entrySet()) {
			if (value.equals(entry.getValue())) {
				return entry.getKey();
			}
		}
		return null; // Return null if value not found
	}

	public static <K, V> V getValue(Map<K, V> map, K key) {
		return map.get(key); // Returns null if key not found
	}

	public String getCookieID() {
		return "JSESSIONID=7C53AC59FEBC17B4A00025725D3C2DC0.jvm1;";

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
		return UUID.randomUUID().toString();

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

	public Properties getPropertiesFromConfig() throws IOException {
		prop = new Properties();

		try {
			// Load the properties file
			input = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\config.properties");
			prop.load(input);

		} catch (IOException ex) {
			ex.printStackTrace();
		} finally {
			if (input != null) {
				try {
					input.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		return prop;

	}

}
