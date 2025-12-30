package objectMapperJackson;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import static org.hamcrest.Matchers.*;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import jakarta.json.Json;
import jakarta.json.JsonArrayBuilder;
import jakarta.json.JsonBuilderFactory;
import jakarta.json.JsonObject;
import jakarta.json.JsonObjectBuilder;

import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import org.everit.json.schema.Schema;
import org.everit.json.schema.SchemaException;
import org.everit.json.schema.loader.SchemaLoader;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.w3c.dom.Document;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;

import com.fasterxml.jackson.databind.InjectableValues;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.PropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import com.github.fge.jsonschema.core.exceptions.ProcessingException;
import com.github.fge.jsonschema.core.report.ProcessingReport;
import com.github.fge.jsonschema.main.JsonSchema;
import com.github.fge.jsonschema.main.JsonSchemaFactory;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.ConnectionConfig;
import io.restassured.config.DecoderConfig;
import io.restassured.config.DecoderConfig.ContentDecoder;
import io.restassured.config.EncoderConfig;
import io.restassured.config.FailureConfig;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.JsonConfig;
import io.restassured.config.ParamConfig;
import io.restassured.config.ParamConfig.UpdateStrategy;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.config.SessionConfig;
import io.restassured.http.ContentType;
import io.restassured.listener.ResponseValidationFailureListener;
import io.restassured.parsing.Parser;
import io.restassured.path.json.JsonPath;
import io.restassured.path.json.config.JsonPathConfig.NumberReturnType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import objectMapperJackson.PurchaseApproval.ApprovalDetails;

import static org.hamcrest.Matchers.equalTo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.testng.Assert.assertEquals;
import static org.hamcrest.MatcherAssert.assertThat;

import com.fasterxml.jackson.databind.SerializerProvider;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.PropertyFilter;

public class JacksonRestAssured {

	Properties prop = null;
	FileInputStream input = null;
	String baseUrl = null;
	String requestPayload = null;
	Response response = null;
	String responseBody = null;
	String filePath = null;
	ObjectMapper mapper = null;
	JsonNode node = null;
	Gson gson = null;

	public Properties getPropertiesFromConfig() throws IOException {
		prop = new Properties();

		try {
			// Load the properties file
			input = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\baseconfig.properties");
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

	@BeforeTest
	public void loadConfig() throws IOException {

		prop = getPropertiesFromConfig();
		baseUrl = prop.getProperty("baseurl");
		RestAssured.baseURI = baseUrl;

	}

	public String getAuthCookieID() {
		return "JSESSIONID=2EBCF39AB0057CEC22C5B2717A0C5DB6.jvm1;";

	}

	@Test
	public void testPostRequest() throws IOException {
		JSONObject offerPromotionModel = new JSONObject();
		offerPromotionModel.put("isParent", 1);
		offerPromotionModel.put("familyName", "Bill Offer - Free");
		offerPromotionModel.put("familyId", 3);
		offerPromotionModel.put("verticalName", "SUPER MARKET");
		offerPromotionModel.put("familyType", "Free");
		offerPromotionModel.put("familyDesc", "Purchase a range of bill amount and get X or Y item free");
		offerPromotionModel.put("offerName", "OfferModel-811289991");
		offerPromotionModel.put("offerTypeId", 1);
		offerPromotionModel.put("applySpan", 1);
		offerPromotionModel.put("itemUomWiseOffer", 0);
		offerPromotionModel.put("offerOnEachItem", 2);
		offerPromotionModel.put("offerOnMrp", 0);
		offerPromotionModel.put("batchWiseOffer", 0);
		offerPromotionModel.put("blockSalesReturn", 0);
		offerPromotionModel.put("allowMaxQuantity", 0);
		offerPromotionModel.put("smsDesc", "");
		offerPromotionModel.put("productPackType", 1);
		offerPromotionModel.put("offerPackType", 1);
		offerPromotionModel.put("schemeType", 1);
		offerPromotionModel.put("offerNature", 1);

		// Construct the offerBillGridModel
		JSONObject offerBillGridModel = new JSONObject();
		offerBillGridModel.put("condition", 1);
		offerBillGridModel.put("startAmount", 900);
		offerBillGridModel.put("endAmount", 0);
		offerBillGridModel.put("notifyAmount", 100);
		offerBillGridModel.put("offerExtraQty", 0);
		offerBillGridModel.put("offerExtraCondition", 1);

		// Construct the offerScheduleGetModel
		JSONObject offerScheduleGetModel = new JSONObject();
		offerScheduleGetModel.put("offerPeriod", 0);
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
		offerScheduleGetModel.put("happyDates", 1);
		offerScheduleGetModel.put("offerSalesPeriod", 0);
		offerScheduleGetModel.put("offerToDate", "");
		offerScheduleGetModel.put("offerFromDate", "");
		offerScheduleGetModel.put("salesPeriodMin", "2024-10-02T11:11:27.760Z");
		offerScheduleGetModel.put("salesPeriodFrom", "");
		offerScheduleGetModel.put("salesPeriodTo", "");
		offerScheduleGetModel.put("loyaltyPoint", 0);

		// Construct the happyDayDetails array
		JSONArray happyDayDetails = new JSONArray();
		String[] days = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };
		for (int i = 0; i < 7; i++) {
			JSONObject dayDetails = new JSONObject();
			dayDetails.put("dayNumber", i + 1);
			dayDetails.put("dayName", days[i]);
			dayDetails.put("dayStatus", 0);
			happyDayDetails.put(dayDetails);
		}
		offerScheduleGetModel.put("happyDayDetails", happyDayDetails);

		// Construct the offerOutletSpecificHdrModel
		JSONObject offerOutletSpecificHdrModel = new JSONObject();
		JSONArray offerOutletSpecificModels = new JSONArray();

		JSONObject outlet1 = new JSONObject();
		outlet1.put("outletId", 101);
		outlet1.put("outletName", "ARUN SUPERMARKET");
		outlet1.put("confirmation", 1);
		outlet1.put("status", 1);
		outlet1.put("sendOutlet", 1);
		outlet1.put("areaName", "NA");
		outlet1.put("vatAreaName", "CHENNAI");
		outlet1.put("toolsConfig", "tools41");
		offerOutletSpecificModels.put(outlet1);

		JSONObject outlet2 = new JSONObject();
		outlet2.put("outletId", 102);
		outlet2.put("outletName", "DHEVA SUPERMARKET");
		outlet2.put("confirmation", 1);
		outlet2.put("status", 1);
		outlet2.put("sendOutlet", 1);
		outlet2.put("areaName", "NA");
		outlet2.put("vatAreaName", "CHENNAI");
		outlet2.put("toolsConfig", "tools41");
		offerOutletSpecificModels.put(outlet2);

		offerOutletSpecificHdrModel.put("offerOutletSpecificModels", offerOutletSpecificModels);

		// Construct the offerIssuesRequestModel
		JSONObject offerIssuesRequestModel = new JSONObject();
		JSONArray offerIssueRequestModels = new JSONArray();

		JSONObject issue1 = new JSONObject();
		issue1.put("slNo", 1);
		issue1.put("offerValue", 123);
		issue1.put("offerFor", 1);
		issue1.put("offerApplyTo", 1);
		issue1.put("offerApplyToValue", "");

		JSONArray offerIssues1 = new JSONArray();
		JSONObject issueDetails1 = new JSONObject();
		issueDetails1.put("code", 991794);
		issueDetails1.put("catId", "");
		issueDetails1.put("convCode", "");
		issueDetails1.put("convType", "");
		issueDetails1.put("convFactor", "");
		issueDetails1.put("batchNo", "");
		offerIssues1.put(issueDetails1);

		issue1.put("offerIssues", offerIssues1);
		offerIssueRequestModels.put(issue1);

		JSONObject issue2 = new JSONObject();
		issue2.put("slNo", 2);
		issue2.put("offerValue", 890);
		issue2.put("offerFor", 1);
		issue2.put("offerApplyTo", 1);
		issue2.put("offerApplyToValue", "");

		JSONArray offerIssues2 = new JSONArray();
		JSONObject issueDetails2 = new JSONObject();
		issueDetails2.put("code", 98);
		issueDetails2.put("catId", "");
		issueDetails2.put("convCode", "");
		issueDetails2.put("convType", "");
		issueDetails2.put("convFactor", "");
		issueDetails2.put("batchNo", "");
		offerIssues2.put(issueDetails2);

		issue2.put("offerIssues", offerIssues2);
		offerIssueRequestModels.put(issue2);

		offerIssuesRequestModel.put("offerIssueRequestModels", offerIssueRequestModels);

		// Append new offerProductsRequestModel
		JSONObject offerProductsRequestModel = new JSONObject();
		offerProductsRequestModel.put("offerProductRequestModels", new JSONArray());

		// Append new offerCustomersHdrModel
		JSONObject offerCustomersHdrModel = new JSONObject();
		offerCustomersHdrModel.put("offerCustomersModels", new JSONArray());

		// Append new offerCustCatHdrModel
		JSONObject offerCustCatHdrModel = new JSONObject();
		offerCustCatHdrModel.put("offerCustCatModels", new JSONArray());

		// Assemble the main payload
		JSONObject payload = new JSONObject();
		payload.put("mode", "ADD");
		payload.put("offerPromotionModel", offerPromotionModel);
		payload.put("offerBillGridModel", offerBillGridModel);
		payload.put("offerScheduleGetModel", offerScheduleGetModel);
		payload.put("offerOutletSpecificHdrModel", offerOutletSpecificHdrModel);
		payload.put("offerIssuesRequestModel", offerIssuesRequestModel);
		payload.put("offerProductsRequestModel", offerProductsRequestModel); // Adding offerProductsRequestModel
		payload.put("offerCustomersHdrModel", offerCustomersHdrModel); // Adding offerCustomersHdrModel
		payload.put("offerCustCatHdrModel", offerCustCatHdrModel); // Adding offerCustCatHdrModel

		// Print the final payload
		requestPayload = payload.toString(4);

		// Making a POST request and verifying the response
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(requestPayload) // Convert JSON to String
				.when().post("offer/save").then().statusCode(200) // Verifying Status code
				.extract().response();

		// Print the response
		responseBody = response.getBody().asString();
		System.out.println(responseBody);
		
		Path filePath = Paths.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\jsoncomparison.json");
        byte[] fileBytes = Files.readAllBytes(filePath);  // Read file as bytes
        String content = new String(fileBytes);  // Convert bytes to string
        System.out.println(content);
		
		 Map<String, Object> map1 = jsonToMapComparison(content);
	        Map<String, Object> map2 = jsonToMapComparison(responseBody);

	       boolean areEqual = map1.equals(map2);
	        System.out.println("Are JSON objects equal? " + areEqual); 
		
		JSONObject jsonResponse = new JSONObject(responseBody);

		// Validate specific fields in the response
		response.then().body("message", equalTo("Offer Name : OfferModel-811289991  created  successfully."))
				.body("status", equalTo("success"));

		// Fetch the 'data' field (ID) from the response and validate
		int id = jsonResponse.getInt("data");
		response.then().body("data", equalTo(id));

		// Print the fetched ID
		System.out.println("Fetched ID: " + id);

		try {
			mapper = new ObjectMapper();

			// Deserialize JSON into Java Object
			OfferResponse offerResponse = mapper.readValue(responseBody, OfferResponse.class);

			// Print the deserialized object
			System.out.println("Deserialized Object: " + offerResponse);

			// Serialize back into JSON with pretty printing
			String jsonOutput = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(offerResponse);

			// Print the serialized JSON string
			System.out.println("Serialized JSON with pretty printing: \n" + jsonOutput);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Map<String, Object> jsonToMapComparison(String json) {
		Map<String, Object> map = new HashMap<>();
		
		String j = json.replaceAll("[{}\"]", "");
		
		 String[] pairs = j.split(", ");
		 
		 for (String pair : pairs) {
	            String[] keyValue = pair.split(":");
	            map.put(keyValue[0].trim(), keyValue[1].trim());
	        }
		 
		 
		  return map;

	}


	@Test
	public void testOfferRequest() {
		JSONObject payload = buildPayload();

		// Convert JSON to String and print the final payload
		requestPayload = payload.toString(4);
		System.out.println("Request Payload: \n" + requestPayload);

		// Making a POST request and verifying the response
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(requestPayload).when().post("offer/save").then().statusCode(200).extract().response();

		// Print the response
		responseBody = response.getBody().asString();
		System.out.println("Response Body: \n" + responseBody);

		// Deserialize and process response
		processResponse(responseBody, response);
	}

	private JSONObject buildPayload() {
		JSONObject payload = new JSONObject();
		payload.put("mode", "ADD");
		payload.put("offerPromotionModel", buildOfferPromotionModel());
		payload.put("offerBillGridModel", buildOfferBillGridModel());
		payload.put("offerScheduleGetModel", buildOfferScheduleGetModel());
		payload.put("offerOutletSpecificHdrModel", buildOfferOutletSpecificHdrModel());
		payload.put("offerIssuesRequestModel", buildOfferIssuesRequestModel());
		payload.put("offerProductsRequestModel", new JSONObject().put("offerProductRequestModels", new JSONArray()));
		payload.put("offerCustomersHdrModel", new JSONObject().put("offerCustomersModels", new JSONArray()));
		payload.put("offerCustCatHdrModel", new JSONObject().put("offerCustCatModels", new JSONArray()));
		return payload;
	}

	private JSONObject buildOfferPromotionModel() {
		JSONObject offerPromotionModel = new JSONObject();
		offerPromotionModel.put("isParent", 1);
		offerPromotionModel.put("familyName", "Bill Offer - Free");
		offerPromotionModel.put("familyId", 3);
		offerPromotionModel.put("verticalName", "SUPER MARKET");
		offerPromotionModel.put("familyType", "Free");
		offerPromotionModel.put("familyDesc", "Purchase a range of bill amount and get X or Y item free");
		offerPromotionModel.put("offerName", "TOffer-8112899");
		offerPromotionModel.put("offerTypeId", 1);
		offerPromotionModel.put("applySpan", 1);
		offerPromotionModel.put("itemUomWiseOffer", 0);
		offerPromotionModel.put("offerOnEachItem", 2);
		offerPromotionModel.put("offerOnMrp", 0);
		offerPromotionModel.put("batchWiseOffer", 0);
		offerPromotionModel.put("blockSalesReturn", 0);
		offerPromotionModel.put("allowMaxQuantity", 0);
		offerPromotionModel.put("smsDesc", "");
		offerPromotionModel.put("productPackType", 1);
		offerPromotionModel.put("offerPackType", 1);
		offerPromotionModel.put("schemeType", 1);
		offerPromotionModel.put("offerNature", 1);
		return offerPromotionModel;
	}

	private JSONObject buildOfferBillGridModel() {
		JSONObject offerBillGridModel = new JSONObject();
		offerBillGridModel.put("condition", 1);
		offerBillGridModel.put("startAmount", 900);
		offerBillGridModel.put("endAmount", 0);
		offerBillGridModel.put("notifyAmount", 100);
		offerBillGridModel.put("offerExtraQty", 0);
		offerBillGridModel.put("offerExtraCondition", 1);
		return offerBillGridModel;
	}

	private JSONObject buildOfferScheduleGetModel() {
		JSONObject offerScheduleGetModel = new JSONObject();
		offerScheduleGetModel.put("offerPeriod", 0);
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
		offerScheduleGetModel.put("happyDates", 1);
		offerScheduleGetModel.put("offerSalesPeriod", 0);
		offerScheduleGetModel.put("offerToDate", "");
		offerScheduleGetModel.put("offerFromDate", "");
		offerScheduleGetModel.put("salesPeriodMin", "2024-10-02T11:11:27.760Z");
		offerScheduleGetModel.put("salesPeriodFrom", "");
		offerScheduleGetModel.put("salesPeriodTo", "");
		offerScheduleGetModel.put("loyaltyPoint", 0);

		// Add happyDayDetails
		JSONArray happyDayDetails = new JSONArray();
		String[] days = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };
		for (int i = 0; i < 7; i++) {
			JSONObject dayDetails = new JSONObject();
			dayDetails.put("dayNumber", i + 1);
			dayDetails.put("dayName", days[i]);
			dayDetails.put("dayStatus", 0);
			happyDayDetails.put(dayDetails);
		}
		offerScheduleGetModel.put("happyDayDetails", happyDayDetails);
		return offerScheduleGetModel;
	}

	private JSONObject buildOfferOutletSpecificHdrModel() {
		JSONObject offerOutletSpecificHdrModel = new JSONObject();
		JSONArray offerOutletSpecificModels = new JSONArray();

		// Add outlet details
		offerOutletSpecificModels.put(buildOutletModel(101, "ARUN SUPERMARKET"));
		offerOutletSpecificModels.put(buildOutletModel(102, "DHEVA SUPERMARKET"));

		offerOutletSpecificHdrModel.put("offerOutletSpecificModels", offerOutletSpecificModels);
		return offerOutletSpecificHdrModel;
	}

	private JSONObject buildOutletModel(int outletId, String outletName) {
		JSONObject outletModel = new JSONObject();
		outletModel.put("outletId", outletId);
		outletModel.put("outletName", outletName);
		outletModel.put("confirmation", 1);
		outletModel.put("status", 1);
		outletModel.put("sendOutlet", 1);
		outletModel.put("areaName", "NA");
		outletModel.put("vatAreaName", "CHENNAI");
		outletModel.put("toolsConfig", "tools41");
		return outletModel;
	}

	private JSONObject buildOfferIssuesRequestModel() {
		JSONObject offerIssuesRequestModel = new JSONObject();
		JSONArray offerIssueRequestModels = new JSONArray();

		// Add issue details
		offerIssueRequestModels.put(buildIssueModel(1, 123, 991794));
		offerIssueRequestModels.put(buildIssueModel(2, 890, 98));

		offerIssuesRequestModel.put("offerIssueRequestModels", offerIssueRequestModels);
		return offerIssuesRequestModel;
	}

	private JSONObject buildIssueModel(int slNo, int offerValue, int code) {
		JSONObject issueModel = new JSONObject();
		issueModel.put("slNo", slNo);
		issueModel.put("offerValue", offerValue);
		issueModel.put("offerFor", 1);
		issueModel.put("offerApplyTo", 1);
		issueModel.put("offerApplyToValue", "");

		JSONArray offerIssues = new JSONArray();
		JSONObject issueDetails = new JSONObject();
		issueDetails.put("code", code);
		issueDetails.put("catId", "");
		issueDetails.put("convCode", "");
		issueDetails.put("convType", "");
		issueDetails.put("convFactor", "");
		issueDetails.put("batchNo", "");
		offerIssues.put(issueDetails);

		issueModel.put("offerIssues", offerIssues);
		return issueModel;
	}

	private void processResponse(String responseBody, Response response) {
		try {
			mapper = new ObjectMapper();

			// Deserialize JSON into Java Object
			OfferResponse offerResponse = mapper.readValue(responseBody, OfferResponse.class);
			System.out.println("Deserialized Object: " + offerResponse);

			// Serialize back into JSON with pretty printing
			String jsonOutput = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(offerResponse);
			System.out.println("Serialized JSON with pretty printing: \n" + jsonOutput);

			// Validate specific fields in the response
			response.then().body("message", equalTo("Offer Name : TOffer-8112899  created  successfully."))
					.body("status", equalTo("success"));

			// Fetch the 'data' field (ID) from the response and validate
			int id = offerResponse.getData();
			response.then().body("data", equalTo(id));
			System.out.println("Fetched ID: " + id);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void productJSONProcessor() {
		try {
			RestAssured.registerParser("text/plain", Parser.JSON);
			// Step 1: Create the Product object
			Product product = createProduct();

			// Step 2: Write the Product object directly to a file
			writeProductToFile(product,
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\changesellingproduct.json");

			// Step 3: Serialize the Product object to JSON for the first POST request
			requestPayload = serializeProductToJson(product);
			sendPostRequestWithPayload(requestPayload);

			// Step 4: Read JSON from file and send POST request
			readJsonFromFileAndSendPostRequest(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\changesellingproduct.json");

			// Step 5: Validate the response
			validateResponse(response);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private Product createProduct() {
		Product product = new Product();
		product.setProductType("1");
		product.setType("S");
		product.setBase("0");
		product.setGroupCode("");
		product.setBulkType("");
		product.setSpBasedOn("0");
		product.setApplyFor("0");
		product.setRefOutlet("");
		product.setRefArea("");
		product.setCatCode("");
		product.setCatValueCode("");
		product.setItemCode("98");
		product.setChildItems(true);
		product.setHstock(true);
		product.setCatName("");
		return product;
	}

	private String serializeProductToJson(Product product) throws Exception {
		mapper = new ObjectMapper();
		String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		System.out.println("Serialized JSON: " + json);
		return json;
	}

	private void writeProductToFile(Product product, String filePath) throws Exception {
		mapper = new ObjectMapper();
		mapper.writerWithDefaultPrettyPrinter().writeValue(Paths.get(filePath).toFile(), product);
		System.out.println("Written Product object to file: " + filePath);
	}

	private void sendPostRequestWithPayload(String payload) {
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(payload).post("trans/priceupdate/get/cs-items"); // Replace with your actual API endpoint

		// Print the response
		printResponse(response);
	}

	private void readJsonFromFileAndSendPostRequest(String filePath) throws Exception {
		String fileContent = new String(Files.readAllBytes(Paths.get(filePath)));
		System.out.println("Read JSON from file: " + fileContent);
		sendPostRequestWithPayload(fileContent);
	}

	private void printResponse(Response response) {
		System.out.println("Response Code: " + response.getStatusCode());
		String responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Check content type
		String contentType = response.getContentType();
		if (contentType.contains("application/json") || contentType.contains("text/plain")) {
			// Parse as JSON if appropriate
			try {
				mapper = new ObjectMapper();
				Object jsonResponse = mapper.readTree(responseBody);
				System.out.println("Parsed JSON: " + jsonResponse);
			} catch (Exception e) {
				System.out.println("Failed to parse response body as JSON.");
			}
		} else {
			System.out.println("Unexpected content type: " + contentType);
		}
	}

	private void validateResponse(Response response) {
		response.then().assertThat().statusCode(200) // Check that the response status code is 200
				.body("status", equalTo("success")) // Assert the 'status' field
				.body("message", equalTo("Change Selling Data Fetched successfully")) // Assert the 'message' field
				.body("data.outlets", equalTo("102,101")) // Assert the 'outlets' field
				.body("data.csListItem", hasSize(1)) // Assert that 'csListItem' has 1 item
				.body("data.csListItem[0].itemCode", equalTo("98")) // Assert the 'itemCode' of the first item
				.body("data.csListItem[0].itemName", equalTo("APR16")) // Assert the 'itemName'
				.body("data.csListItem[0].oldMRP", equalTo("345")) // Assert the 'oldMRP'
				.body("data.csListItem[0].newMRP", equalTo("345")) // Assert the 'newMRP'
				.body("data.csListItem[0].oldSP", equalTo("340")) // Assert the 'oldSP'
				.body("data.csListItem[0].newSP", equalTo("0.0")) // Assert the 'newSP'
				.body("data.csListItem[0].purchasePrice", equalTo("100")) // Assert the 'purchasePrice'
				.body("data.csListItem[0].batchNum", equalTo("NA")) // Assert the 'batchNum'
				.body("data.allowLessSp", equalTo(false)); // Assert the 'allowLessSp' field
	}

	@Test
	private void SimpleDataBindingExample() {
		filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\csrequestdata.json";

		try {
			// Step 1: Create and serialize a Product object to JSON
			Product product = createProduct();
			serializeToJson(product, filePath);

			// Step 2: Read JSON from the file
			Product deserializedProduct = deserializeFromJson(filePath);

			// Step 3: Send POST request with the deserialized Product as JSON payload
			response = sendPostRequestWithPayload(deserializedProduct);
			responseBody = response.getBody().asPrettyString();
			System.out.println(responseBody);
			// Step 4: Print the response
			printResponse(response);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void serializeToJson(Product product, String filePath) throws IOException {
		mapper = new ObjectMapper();
		mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), product);
		System.out.println("Serialized Product to JSON file: " + filePath);
	}

	private Product deserializeFromJson(String filePath) throws IOException {
		mapper = new ObjectMapper();
		Product product = mapper.readValue(new File(filePath), Product.class);
		System.out.println("Deserialized Product from JSON file: " + filePath);
		return product;
	}

	private Response sendPostRequestWithPayload(Product product) {
		mapper = new ObjectMapper();

		try {
			requestPayload = mapper.writeValueAsString(product);
		} catch (IOException e) {
			throw new RuntimeException("Failed to serialize product to JSON", e);
		}

		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID()) // Replace
				// with
				// actual
				// authentication
				// method
				.body(requestPayload).post("trans/priceupdate/get/cs-items"); // Replace with your actual API endpoint

		return response;
	}

	@Test
	public void TreeModelExample() {

		try {
			// Step 1: Create ObjectMapper and read JSON from a file
			mapper = new ObjectMapper();
			File jsonFile = new File(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savecsreqdata.json"); // Specify
			// the
			// file
			// path
			node = mapper.readTree(jsonFile);

			// Optionally modify the JSON Tree (if needed)
			node = node.get("changeSellingListItem").get(0);
			if (node instanceof ObjectNode) {
				((ObjectNode) node).put("newSP", 343); // Modify if needed
			}

			// Serialize the updated tree back into JSON String
			requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(node);

			// Step 2: Send the updated JSON as a POST request using Rest Assured
			response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("/trans/priceupdate/save");

			// Print the response for debugging
			System.out.println("Response Code: " + response.getStatusCode());
			System.out.println("Response Body: " + response.getBody().asString());

			// Step 3: Validate the response status
			String status = response.jsonPath().getString("status");

			if ("success".equals(status)) {
				// Assert success case
				response.then().body("status", equalTo("success"));
				System.out.println("API call succeeded!");
			} else if ("error".equals(status)) {
				// Handle error case
				String errorMessage = response.jsonPath().getString("message");
				System.out.println("API call failed with error: " + errorMessage);
				// Optionally, you can assert the error message or further handle the failure
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void JsonTreeTraversalExample() {
		try {
			// Register the JSON parser
			RestAssured.registerParser("text/plain", Parser.JSON);

			// Step 1: Create ObjectMapper and read JSON from a file
			mapper = new ObjectMapper();
			File jsonFile = new File(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\csrequestdata.json");
			node = mapper.readTree(jsonFile);

			// Serialize the updated tree back into a JSON String
			requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(node);

			// Step 2: Send the updated JSON as a POST request using Rest Assured
			response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("/trans/priceupdate/get/cs-items");

			// Print the response for debugging
			System.out.println("Response Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

			// Step 3: Validate the response status
			String status = response.jsonPath().getString("status");
			if ("success".equals(status)) {
				// Assert success case
				response.then().body("status", equalTo("success"));
				System.out.println("API call succeeded!");
			} else if ("error".equals(status)) {
				// Handle error case
				String errorMessage = response.jsonPath().getString("message");
				System.out.println("API call failed with error: " + errorMessage);
				// Optionally, assert the error message or further handle the failure
			}

			// Step 4: Traverse the JSON tree
			node = mapper.readTree(responseBody);
			printJsonData(node); // Method to handle JSON data printing

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void printJsonData(JsonNode rootNodes) {
		// Print status and message
		System.out.println("Status: " + rootNodes.get("status").asText());
		System.out.println("Message: " + rootNodes.get("message").asText());

		// Access "data" node
		node = rootNodes.get("data");

		// Print fields inside "data"
		System.out.println("Outlets: " + node.get("outlets").asText());

		// Access array "csListItem"
		node = node.get("csListItem");
		if (node.isArray()) {
			for (JsonNode csItem : node) {
				printCsListItem(csItem); // Method to handle csListItem printing
			}
		}

		// Print other fields in "data"
		System.out.println("Allow Less SP: " + node.get("allowLessSp").asBoolean());

		// Access array "parentItemList"
		node = node.get("parentItemList");
		if (node.isArray()) {
			if (node.size() == 0) {
				System.out.println("Parent Item List is empty.");
			} else {
				for (@SuppressWarnings("unused")
				JsonNode parentItem : node) {
					// Assuming you have fields inside parentItem
					// Print out fields from parentItem (modify as per your JSON structure)
					// e.g. System.out.println("Field: " + parentItem.get("fieldName").asText());
				}
			}
		}
	}

	private void printCsListItem(JsonNode csItem) {
		System.out.println("Item Code: " + csItem.get("itemCode").asText());
		System.out.println("Item Name: " + csItem.get("itemName").asText());
		System.out.println("Old MRP: " + csItem.get("oldMRP").asText());
		System.out.println("New MRP: " + csItem.get("newMRP").asText());
		System.out.println("Old SP: " + csItem.get("oldSP").asText());
		System.out.println("New SP: " + csItem.get("newSP").asText());
		System.out.println("Comp ID: " + csItem.get("compId").asText());
		System.out.println("Purchase Price: " + csItem.get("purchasePrice").asText());
		System.out.println("Batch Number: " + csItem.get("batchNum").asText());
		System.out.println("EAN Code: " + csItem.get("eanCode").asText());
		System.out.println("New Min SP: " + csItem.get("newMinSP").asText());
		System.out.println("New Min SP CC: " + csItem.get("newMinSPCC").asText());
		System.out.println("Additional Amount: " + csItem.get("additionalAmt").asText());
		System.out.println("Change ID: " + csItem.get("changeId").asText());
		System.out.println("Sub Value MRP: " + csItem.get("subValueMRP").asInt());
		System.out.println("Sub Value SP: " + csItem.get("subValueSP").asInt());
		System.out.println("----------------------------"); // Separator for better readability
	}

	@Test
	public void JsonGeneratorRestAssuredExample() {

		try {
			// Step 1: Create a StringWriter to hold the JSON payload
			StringWriter writer = new StringWriter();

			// Step 2: Create JsonGenerator to construct the JSON structure
			JsonFactory jsonFactory = new JsonFactory();
			JsonGenerator jsonGenerator = jsonFactory.createGenerator(writer);

			// Step 3: Start constructing the JSON object
			jsonGenerator.writeStartObject(); // {
			jsonGenerator.writeNumberField("applyForEachItem", 1);
			jsonGenerator.writeNumberField("batchWiseOffer", 0);
			jsonGenerator.writeNumberField("blockReturn", 0);
			jsonGenerator.writeNullField("isParent"); // null value
			jsonGenerator.writeNumberField("itemUOMWise", 0);
			jsonGenerator.writeNumberField("maxQuantity", 0);
			jsonGenerator.writeNumberField("offerFamilyId", 5);
			jsonGenerator.writeStringField("offerName", "Testingoff-9087");
			jsonGenerator.writeNumberField("offerSpan", 1);
			jsonGenerator.writeNumberField("offeronmrp", 0);
			jsonGenerator.writeStringField("smsDesc", "");
			jsonGenerator.writeEndObject(); // }

			// Step 4: Close the generator and flush the writer
			jsonGenerator.flush();
			jsonGenerator.close();

			// Step 5: Convert the StringWriter's content to a JSON string
			requestPayload = writer.toString();

			// Print the generated JSON payload for debugging
			System.out.println("Generated JSON Payload:");
			System.out.println(requestPayload);

			// Step 6: Send the JSON payload as a POST request using Rest Assured

			response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer"); // Change to your endpoint
			// path

			// Step 7: Print the response
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.print(responseBody);

			response.then().body("message", equalTo("Offer Header Created Successfully")).body("status",
					equalTo("success"));
			mapper = new ObjectMapper();

			// Deserialize JSON to POJO
			OfferResBody offerResponse = mapper.readValue(responseBody, OfferResBody.class);

			// Fetch the 'data' field (ID) from the response and validate
			String id = offerResponse.getOfferId();
			response.then().body("offerId", equalTo(id));
			System.out.println("Fetched ID: " + id);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void JsonParserRestAssuredExample() {
		try {
			// Step 1: Create the JSON string (this could also come from a file)
			String jsonContent = "{\n" + "    \"screenCode\": \"flatOffer\",\n"
					+ "    \"screenName\": \"Flat Offer\",\n" + "    \"filterMaxHistory\": 10,\n"
					+ "    \"replaceIfExists\": true,\n" + "    \"filterInfo\": [\n" + // Ensure filterInfo is treated
					// as an array
					"        {\n" + "            \"filterValue\": \"1N60000011\",\n"
					+ "            \"filterValueDescription\": \"AAKASH KUMAR\",\n"
					+ "            \"filterName\": \"Supplier\",\n" + "            \"filterCode\": \"supplier\"\n" + // Remove
					// the
					// trailing
					// comma
					"        }\n" + // Close the object properly inside the array
					"    ]\n" + // Close the array properly
					"}";

			// Step 2: Create a JsonFactory and JsonParser to read the JSON content
			JsonFactory factory = new JsonFactory();
			JsonParser parser = factory.createParser(jsonContent);

			// Step 3: Create a StringWriter to hold the modified JSON
			StringWriter writer = new StringWriter();

			// boolean insideFilterInfoArray = false; // Flag to track if we are inside
			// filterInfo array

			// Step 4: Read through the JSON using JsonParser
			while (!parser.isClosed()) {
				JsonToken jsonToken = parser.nextToken();

				// Write the tokens to StringWriter or modify them as needed
				if (jsonToken == JsonToken.FIELD_NAME) {
					String fieldName = parser.currentName();
					writer.write("\"" + fieldName + "\": ");

					// Check if we are inside the filterInfo array
					if ("filterInfo".equals(fieldName)) {
						writer.write("["); // Start of the array
						// insideFilterInfoArray = true;
					}

					// Move to the value token
					jsonToken = parser.nextToken();

					// Write the value based on the token type
					if (jsonToken == JsonToken.VALUE_STRING) {
						String value = parser.getValueAsString();
						writer.write("\"" + value + "\"");
					} else if (jsonToken == JsonToken.VALUE_NUMBER_INT) {
						writer.write(String.valueOf(parser.getValueAsInt()));
					} else if (jsonToken == JsonToken.VALUE_TRUE || jsonToken == JsonToken.VALUE_FALSE) {
						writer.write(String.valueOf(parser.getValueAsBoolean()));
					}
					writer.write(",");
				} else if (jsonToken == JsonToken.START_OBJECT) {
					removeTrailingComma(writer);
					writer.write("{");
				} else if (jsonToken == JsonToken.END_OBJECT) {
					removeTrailingComma(writer); // Remove trailing comma before closing object
					writer.write("}");

				} else if (jsonToken == JsonToken.START_ARRAY) {
					writer.write("[");
				} else if (jsonToken == JsonToken.END_ARRAY) {
					removeTrailingComma(writer); // Remove trailing comma before closing array
					writer.write("]");
				}
			}

			// Close the parser
			parser.close();

			// Get the modified JSON as a string
			requestPayload = writer.toString();
			System.out.println("Modified JSON Payload: ");
			System.out.println(requestPayload);

			response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("hq/filter/flatoffer"); // Change to
			// your
			// endpoint
			// path

			// Step 7: Print the response
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.print(responseBody);

			response.then().body("message", equalTo("Filter Details Saved Successfully")).body("status",
					equalTo("success"));

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Helper function to remove the trailing comma
	private void removeTrailingComma(StringWriter writer) throws IOException {
		String currentContent = writer.toString();
		if (currentContent.endsWith(",")) {
			writer.getBuffer().setLength(currentContent.length() - 1); // Remove last comma
		}
	}

	@Test
	public void gsonSerialization() {
		FilterInfo filter = new FilterInfo();
		filter.setFilterValue("1N60000011");
		filter.setFilterValueDescription("AAKASH KUMAR");
		filter.setFilterName("Supplier");
		filter.setFilterCode("supplier");

		List<FilterInfo> filterInfoList = new ArrayList<>();
		filterInfoList.add(filter);

		// Create the request payload
		RequestPayload payload = new RequestPayload();
		payload.setScreenCode("flatOffer");
		payload.setScreenName("Flat Offer");
		payload.setFilterMaxHistory(10);
		payload.setReplaceIfExists(true);
		payload.setFilterInfo(filterInfoList);

		// Step 4: Use GSON to convert the Java object to a JSON string
		gson = new Gson();
		requestPayload = gson.toJson(payload);
		System.out.println(requestPayload);

		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(requestPayload).post("hq/filter/flatoffer"); // Change to your endpoint path

		// Step 7: Print the response
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.print(responseBody);

		response.then().body("message", equalTo("Filter Details Saved Successfully")).body("status",
				equalTo("success"));

	}

	@Test
	public void gsonSerialDeserialization() {
		OfferRequestPayload payload = new OfferRequestPayload();
		payload.setDefaultOfferOn("Quantity");
		payload.setDefaultOfferCondition("Equal To");
		payload.setDefaultOfferValueFrom(0);
		payload.setDefaultOfferValueTo(0);
		payload.setDefaultOfferValue(0);
		payload.setDefaultOfferApplyTo("All Items");
		payload.setDefaultOfferApplyToValue(0);
		payload.setBatchWiseOffer(0);
		payload.setItemUomWiseOffer(0);
		payload.setDistributorId("1N60000023");
		payload.setAllItems(false);

		// Step 2: Convert the object into a JSON string using GSON
		gson = new Gson();
		requestPayload = gson.toJson(payload);
		System.out.println(requestPayload);
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(requestPayload).post("offer/158/filter"); // Change to your endpoint path

		// Step 7: Print the response
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.print(responseBody);

		response.then().statusCode(200) // Check the HTTP status code
				.body("filteredItemCodes", hasItems("88", "89", "88", "89")) // Check the filteredItemCodes
				.body("flatOfferDetails", hasSize(2)) // Check that flatOfferDetails has 2 items
				.body("flatOfferDetails[0].convCode", is("0")) // Check the first item's convCode
				.body("flatOfferDetails[0].itemCode", is(88)) // Check the first item's itemCode
				.body("flatOfferDetails[0].itemName", is("NEW UOM")) // Check the first item's itemName
				.body("flatOfferDetails[0].offerCondition", is("Equal To")) // Check the first item's offerCondition
				.body("flatOfferDetails[1].convCode", is("0")) // Check the second item's convCode
				.body("flatOfferDetails[1].itemCode", is(89)) // Check the second item's itemCode
				.body("flatOfferDetails[1].itemName", is("UOM.")) // Check the second item's itemName
				.body("flatOfferDetails[1].offerCondition", is("Equal To")) // Check the second item's offerCondition
				.body("itemCodesWithData", is(empty())) // Check that itemCodesWithData is empty
				.body("message", is("Flat Offer Products details retrieved successfully")) // Check the message
				.body("status", is("success")); // Check the status

		gson = new GsonBuilder().create();
		FlatOfferResponse response = gson.fromJson(responseBody, FlatOfferResponse.class);

		// Fetch and print all data
		System.out.println("Status: " + response.getStatus());
		System.out.println("Message: " + response.getMessage());
		System.out.println("Filtered Item Codes: " + response.getFilteredItemCodes());
		System.out.println("Item Codes with Data: " + response.getItemCodesWithData());

		// Fetching flat offer details
		for (FlatOfferDetail detail : response.getFlatOfferDetails()) {
			System.out.println("\nFlat Offer Detail:");
			System.out.println("Item Code: " + detail.getItemCode());
			System.out.println("Item Name: " + detail.getItemName());
			System.out.println("Offer Apply To: " + detail.getOfferApplyTo());
			System.out.println("Offer Condition: " + detail.getOfferCondition());
			System.out.println("Offer Value: " + detail.getOfferValue());
			System.out.println("Serial Number: " + detail.getsNo());

		}
	}

	@Test
	public void jacksonAnnotationsTest() throws JsonProcessingException {
		OfferRequest offerRequest = new OfferRequest("Quantity", "Equal To");

		// Add additional properties using the Map
		offerRequest.addAdditionalProperty("defaultOfferValueFrom", 0);
		offerRequest.addAdditionalProperty("defaultOfferValueTo", 0);
		offerRequest.addAdditionalProperty("defaultOfferValue", 0);
		offerRequest.addAdditionalProperty("defaultOfferApplyTo", "All Items");
		offerRequest.addAdditionalProperty("defaultOfferApplyToValue", 0);
		offerRequest.addAdditionalProperty("batchWiseOffer", 0);
		offerRequest.addAdditionalProperty("itemUomWiseOffer", 0);
		offerRequest.addAdditionalProperty("distributorId", "1N60000023");
		offerRequest.addAdditionalProperty("allItems", "false");

		// Create ObjectMapper for serialization
		mapper = new ObjectMapper();

		// Serialize to JSON
		requestPayload = mapper.writeValueAsString(offerRequest);
		System.out.println(requestPayload);
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(requestPayload).post("offer/158/filter"); // Change to your endpoint path

		// Step 7: Print the response
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.print(responseBody);

	}

	@Test
	public void jacksonRawValAnnotations() throws JsonProcessingException {

		String flatOfferJson = "[{" + "\"convCode\": \"0\"," + "\"convFactor\": \"0.0\"," + "\"itemCode\": 51,"
				+ "\"itemName\": \"CHOCOLATE ITEM 148\"," + "\"maxQuantity\": 0," + "\"offerApplyTo\": \"All Items\","
				+ "\"offerApplyToValue\": 0," + "\"offerCondition\": \"Equal To\"," + "\"offerFor\": \"1\","
				+ "\"offerOn\": \"Quantity\"," + "\"offerValue\": 3," + "\"offerValueFrom\": 90,"
				+ "\"offerValueTo\": 0," + "\"productItemType\": 0," + "\"sNo\": 1" + "}]";

		// Create an instance of OfferPayload
		OfferPayload offerPayload = new OfferPayload(flatOfferJson, 0, 0);

		// Serialize the object to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writeValueAsString(offerPayload);

		System.out.println(requestPayload);
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.body(requestPayload).post("offer/158/flatofferproducts"); // Change to your endpoint path

		// Step 7: Print the response
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.print(responseBody);
		response.then().body("message", equalTo("Flat Offer Product Details Created Successfully")).body("status",
				equalTo("success"));

	}

	@Test
	public void jsonValueAnnotations() throws JsonProcessingException {
		// Create an instance of PurchaseOrderRequest
		PurchaseOrderRequest request = new PurchaseOrderRequest("All", 0, "1N60000397", "", "", "VAT", "", "0", "0",
				101, "", 0);

		// Use the toJson() method to create the JSON payload
		requestPayload = request.toJson();

		// Print the resulting JSON payload for debugging
		System.out.println("Request Payload: " + requestPayload);

		// Send the request using RestAssured
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchaseEntry/newItems"); // Change to
		// your
		// endpoint
		// path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		String responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Assert to check the response status code, if necessary
		assertEquals(200, response.getStatusCode(), "Expected HTTP Status Code 200");
		response.then().statusCode(200) // Check if response status is OK
				.body("status", equalTo("success"))
				.body("message", equalTo("Purchase Entry items fetched successfully"))
				.body("data.purchaseEntryItemsList[0].cp_id", is(0))
				.body("data.purchaseEntryItemsList[0].itemCode", is(991794))
				.body("data.purchaseEntryItemsList[0].freeQty", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].orderRate", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].purchaseDiscPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].purchaseDiscAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].tax", is(3.0F))
				.body("data.purchaseEntryItemsList[0].taxAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].amount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].netOrderRate", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].mrp", is(9.9999998E10F)) // Updated to check for both
				// representations
				.body("data.purchaseEntryItemsList[0].sellingPrice", is(9.9999998E10F)) // Updated to check for both
				// representations
				.body("data.purchaseEntryItemsList[0].margin", is(100.0F))
				.body("data.purchaseEntryItemsList[0].cashDiscAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].orderQty", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].cpFreightCharge", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].saletaxPerc", is(3.0F))
				.body("data.purchaseEntryItemsList[0].profit", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].formulaId", is(0))
				.body("data.purchaseEntryItemsList[0].surchargePerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].surchargeAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].additionalTaxAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].additionalTaxPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].cessAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].cessPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].edCessAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].edCessPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].addiEdCessAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].addiEdCessPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].extraCessAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].exciseDutyAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].exciseDutyPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].packAmount", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].uomQty", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].uomType", is("AKILAN"))
				.body("data.purchaseEntryItemsList[0].convFactor", is(1.0F))
				.body("data.purchaseEntryItemsList[0].costPrice", is(9.9999998E10F)) // Updated to check for both
				// representations
				.body("data.purchaseEntryItemsList[0].tempCostPrice", is(9.9999998E10F)) // Updated to check for both
				// representations
				.body("data.purchaseEntryItemsList[0].gstTaxCode", is(0))
				.body("data.purchaseEntryItemsList[0].itemName", is("APPLE-0987"))
				.body("data.purchaseEntryItemsList[0].supPurType", is(0.0F))
				.body("data.purchaseEntryItemsList[0].suggestedQty", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].uomPackUnit", is(0.0F))
				.body("data.purchaseEntryItemsList[0].qty", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].netCost", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].costDiscPerc", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].costDiscAmt", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].openPO", is(0.0F))
				.body("data.purchaseEntryItemsList[0].decimalPoint", is(3))
				.body("data.purchaseEntryItemsList[0].salesTax", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].netAmt", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].outletId", is(0))
				.body("data.purchaseEntryItemsList[0].rordQty", is(0.0F)) // Update to 0.0F
				.body("data.purchaseEntryItemsList[0].itemMaxStock", is(0.0F))
				.body("data.purchaseEntryItemsList[0].combMargin", is(0))
				.body("data.purchaseEntryItemsList[0].ingredient", is(false)).body("data.calcExtraCess", is(false))
				.body("data.itemAvailable", is(false));
	}

	@Test
	public void jacksonAnnotationsTest2() throws JsonMappingException, JsonProcessingException {

		// Create an instance of PurchaseOrder and set its fields
		PurchaseOrder po = new PurchaseOrder();
		po.setButtonCaption("Save and Send");
		po.setTargetOutletId(101);
		po.setShipToOutletId(101);
		po.setLocationId("1");
		po.setExpiryDate("2024-10-09");
		po.setPoDate("06/10/2024");
		po.setDeliveryDate("2024-10-07");
		po.setSupplierId("1N60000397");
		po.setPoRemarks("jmn");
		po.setPoType("All");
		po.setCategoryId(0);
		po.setFreightCharge(0);
		po.setCashDiscPerc("0");
		po.setCashDiscAmount(0);
		po.setCessAmount(0);
		po.setCessPerc(0);
		po.setEdCessAmount(0);
		po.setEdCessPerc(0);
		po.setAddiEdCessAmount(0);
		po.setAddiEdCessPerc(0);
		po.setExciseDutyAmount(0);
		po.setExciseDutyPerc(0);
		po.setPackAmount(0);
		po.setExtraCessAmount(0);
		po.setPoNo("");
		po.setPoAmount(92.7);

		// Create ItemDetails and set fields
		ItemDetail itemDetail = new ItemDetail();
		itemDetail.setCp_id(0);
		itemDetail.setItemCode(991794);
		itemDetail.setCostPrice(9);
		itemDetail.setUomQty(10);
		itemDetail.setUomType("AKILAN");
		itemDetail.setConvFactor(1);
		itemDetail.setPurchaseDiscPerc(0);
		itemDetail.setPurchaseDiscAmount(0);
		itemDetail.setSellingPrice(10);
		itemDetail.setMrp(12);
		itemDetail.setFreeQty(0);
		itemDetail.setTax(3);
		itemDetail.setTaxAmount(2.7);
		itemDetail.setAmount(90);
		itemDetail.setSurchargePerc(0);
		itemDetail.setSurchargeAmount(0);
		itemDetail.setAdditionalTaxPerc(0);
		itemDetail.setAdditionalTaxAmount(0);
		itemDetail.setCessPerc(0);
		itemDetail.setCessAmount(0);
		itemDetail.setEdCessPerc(0);
		itemDetail.setEdCessAmount(0);
		itemDetail.setAddiEdCessPerc(0);
		itemDetail.setAddiEdCessAmount(0);
		itemDetail.setExtraCessAmount(0);
		itemDetail.setExciseDutyPerc(0);
		itemDetail.setExciseDutyAmount(0);
		itemDetail.setPackAmount(0);
		itemDetail.setFormulaId(0);
		itemDetail.setCombinationId("COMBID");
		itemDetail.setSaletaxPerc(3);
		itemDetail.setCpFreightCharge(0);
		itemDetail.setOrderQty(10);
		itemDetail.setCashDiscAmount(0);
		itemDetail.setMargin(100);
		itemDetail.setNetOrderRate(92.7);
		itemDetail.setGstTaxCode(0);

		// Add item detail to PurchaseOrder
		po.setItemDetails(List.of(itemDetail)); // Using List.of for simplicity

		// Initialize storeAllocation with an empty list
		po.setStoreAllocation(new ArrayList<>()); // Initialize to an empty list

		// Serialize to JSON
		mapper = new ObjectMapper();
		// objectMapper.enable(SerializationFeature.WRAP_ROOT_VALUE); // Wrap root value

		try {
			requestPayload = mapper.writeValueAsString(po);
			System.out.println(requestPayload);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchase/raisePO"); // Change to your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		node = mapper.readTree(responseBody);
		JsonNode poNoNode = node.get("poNo");
		if (poNoNode != null) {
			int poNo = poNoNode.asInt();
			System.out.println("poNo: " + poNo);

			// Check and fetch poAmount
			JsonNode poAmountNode = node.get("poAmount");
			if (poAmountNode != null) {
				MatcherAssert.assertThat(poAmountNode.asDouble(), Matchers.is(92.7));
			} else {
				System.out.println("poAmount field is null in the response");
			}

			// Check and fetch supplierId
			JsonNode supplierIdNode = node.get("supplierId");
			if (supplierIdNode != null) {
				MatcherAssert.assertThat(supplierIdNode.asText(), Matchers.is("1N60000397"));
			} else {
				System.out.println("supplierId field is null in the response");
			}

			// Check and fetch cashDiscAmount
			JsonNode cashDiscAmountNode = node.get("cashDiscAmount");
			if (cashDiscAmountNode != null) {
				MatcherAssert.assertThat(cashDiscAmountNode.asInt(), Matchers.is(0));
			} else {
				System.out.println("cashDiscAmount field is null in the response");
			}

			// Check and fetch poRemarks
			JsonNode poRemarksNode = node.get("poRemarks");
			if (poRemarksNode != null) {
				MatcherAssert.assertThat(poRemarksNode.asText(), Matchers.is("jmn"));
			} else {
				System.out.println("poRemarks field is null in the response");
			}

			// Continue this pattern for other fields...
			MatcherAssert.assertThat(node.get("targetOutletId").asInt(), Matchers.is(101));
			MatcherAssert.assertThat(node.get("expiryDate").asText(), Matchers.is("2024-10-09"));
			MatcherAssert.assertThat(node.get("cashDiscPerc").asInt(), Matchers.is(0));
			MatcherAssert.assertThat(poNoNode.asInt(), Matchers.is(poNo));
			MatcherAssert.assertThat(node.get("status").asText(), Matchers.is("sent"));
			MatcherAssert.assertThat(node.get("statusCode").asInt(), Matchers.is(200));

			// Validate itemDetails array
			JsonNode itemDetailsNode = node.get("itemDetails");
			MatcherAssert.assertThat(itemDetailsNode.isArray(), Matchers.is(true));
			MatcherAssert.assertThat(itemDetailsNode.size(), Matchers.is(1));

			JsonNode itemDetailNode = itemDetailsNode.get(0);
			MatcherAssert.assertThat(itemDetailNode.get("purchaseDiscPerc").asInt(), Matchers.is(0));
			MatcherAssert.assertThat(itemDetailNode.get("purchaseDiscAmount").asInt(), Matchers.is(0));
			MatcherAssert.assertThat(itemDetailNode.get("uomQty").asInt(), Matchers.is(10));
			MatcherAssert.assertThat(itemDetailNode.get("uomType").asText(), Matchers.is("AKILAN"));
			MatcherAssert.assertThat(itemDetailNode.get("itemCode").asInt(), Matchers.is(991794));
			MatcherAssert.assertThat(itemDetailNode.get("costPrice").asInt(), Matchers.is(9));
			MatcherAssert.assertThat(itemDetailNode.get("orderRate").asInt(), Matchers.is(0));
			MatcherAssert.assertThat(itemDetailNode.get("orderQty").asInt(), Matchers.is(10));
			MatcherAssert.assertThat(itemDetailNode.get("convFactor").asInt(), Matchers.is(1));

			// Validate storeAllocation
			JsonNode storeAllocationNode = node.get("storeAllocation");
			MatcherAssert.assertThat(storeAllocationNode.isArray(), Matchers.is(true));
			MatcherAssert.assertThat(storeAllocationNode.size(), Matchers.is(0));

			// Validate messages
			JsonNode messageNode = node.get("message");
			MatcherAssert.assertThat(messageNode.isArray(), Matchers.is(true));
			MatcherAssert.assertThat(messageNode.size(), Matchers.is(1));
			MatcherAssert.assertThat(messageNode.get(0).asText(), Matchers.is("PO generated successfully"));
		} else {
			System.out.println("poNo field is null in the response");
		}
	}

	@Test
	public void jacksonSerializationAnnotation() throws JsonProcessingException, ParseException {
		PurchaseOrderItem po = new PurchaseOrderItem();
		po.setButtonCaption("Save and Send");
		po.setTargetOutletId(101);
		po.setShipToOutletId(101);
		po.setLocationId("1");
		po.setExpiryDate(new SimpleDateFormat("yyyy-MM-dd").parse("2024-11-12")); // Set as Date
		po.setPoDate("06/10/2024");
		po.setDeliveryDate("2024-10-07");
		po.setSupplierId("1N60000397");
		po.setPoRemarks("jmn");
		po.setPoType("All");
		po.setCategoryId(0);
		po.setFreightCharge(0);
		po.setCashDiscPerc("0");
		po.setCashDiscAmount(0);
		po.setCessAmount(0);
		po.setCessPerc(0);
		po.setEdCessAmount(0);
		po.setEdCessPerc(0);
		po.setAddiEdCessAmount(0);
		po.setAddiEdCessPerc(0);
		po.setExciseDutyAmount(0);
		po.setExciseDutyPerc(0);
		po.setPackAmount(0);
		po.setExtraCessAmount(0);
		po.setPoNo("");
		po.setPoAmount(92.7);

		// Create item details
		ItemDetailList itemDetail = new ItemDetailList();
		itemDetail.setCpId(0);
		itemDetail.setItemCode(991794);
		itemDetail.setCostPrice(9);
		itemDetail.setUomQty(10);
		itemDetail.setUomType("AKILAN");
		itemDetail.setConvFactor(1);
		itemDetail.setPurchaseDiscPerc(0);
		itemDetail.setPurchaseDiscAmount(0);
		itemDetail.setSellingPrice(10);
		itemDetail.setMrp(12);
		itemDetail.setFreeQty(0);
		itemDetail.setTax(3);
		itemDetail.setTaxAmount(2.7);
		itemDetail.setAmount(90);
		itemDetail.setSurchargePerc(0);
		itemDetail.setSurchargeAmount(0);
		itemDetail.setAdditionalTaxPerc(0);
		itemDetail.setAdditionalTaxAmount(0);
		itemDetail.setCessPerc(0);
		itemDetail.setCessAmount(0);
		itemDetail.setEdCessPerc(0);
		itemDetail.setEdCessAmount(0);
		itemDetail.setAddiEdCessPerc(0);
		itemDetail.setAddiEdCessAmount(0);
		itemDetail.setExtraCessAmount(0);
		itemDetail.setExciseDutyPerc(0);
		itemDetail.setExciseDutyAmount(0);
		itemDetail.setPackAmount(0);
		itemDetail.setFormulaId(0);
		itemDetail.setCombinationId("COMBID");
		itemDetail.setSaletaxPerc(3);
		itemDetail.setCpFreightCharge(0);
		itemDetail.setOrderQty(10);
		itemDetail.setCashDiscAmount(0);
		itemDetail.setMargin(100);
		itemDetail.setNetOrderRate(92.7);
		itemDetail.setGstTaxCode(0);

		// Add item detail to PurchaseOrder
		po.setItemDetails(List.of(itemDetail)); // Using List.of for simplicity

		// Initialize storeAllocation with an empty list
		po.setStoreAllocation(new ArrayList<>()); // Initialize to an empty list

		// Serialize the PurchaseOrder object to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writeValueAsString(po);
		System.out.println(requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchase/raisePO"); // Change to your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonDeserializeAnnotationsTest() throws JsonProcessingException {
		ItemConvData convData = new ItemConvData("1", "12", "6", "12", "0", "1", "123", "1,2,3", "5", "true", "=",
				"PACKING", "12");

		// Create item data
		List<ItemConvData> itemConvDataList = new ArrayList<>();
		itemConvDataList.add(convData);

		ItemData itemData = new ItemData("SYS 6841 LC", "991797", "No", itemConvDataList);

		// Create request payload
		List<ItemData> itemDataList = new ArrayList<>();
		itemDataList.add(itemData);

		ItemRequest request = new ItemRequest(itemDataList, "Save", "ItemConversionService");

		// Serialize the request payload to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writeValueAsString(request);

		// Print the JSON string
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload)
				.post("trans/itemconversion/save-hq?selectAll=0"); // Change to your endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonAnnotationsTest1() throws JsonMappingException, JsonProcessingException {

		String jsonPayload = "{\r\n" + "    \"poNo\": 0,\r\n" + "    \"distCode\": \"1N60000397\",\r\n"
				+ "    \"isDC\": \"\",\r\n" + "    \"isCST\": \"\",\r\n" + "    \"purType\": \"VAT\",\r\n"
				+ "    \"isGST\": \"\",\r\n" + "    \"cstTax\": \"0\",\r\n" + "    \"category\": \"0\",\r\n"
				+ "    \"outletId\": 101,\r\n" + "    \"csvUpload\": false,\r\n" + "    \"itemType\": 0\r\n" + "}";

		// Create an ObjectMapper
		ObjectMapper mapper = new ObjectMapper();

		// Prepare injectable values
		InjectableValues.Std inject = new InjectableValues.Std().addValue("itemSelection", "All");

		// Set the injectable values in the mapper
		PurOrder po = mapper.reader(inject).forType(PurOrder.class).readValue(jsonPayload);

		System.out.println("Item Selection: " + po.getItemSelection());

		// Serialize back to JSON
		requestPayload = mapper.writeValueAsString(po);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchaseEntry/items"); // Change to your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonDeserialAnnotationTest2() throws JsonProcessingException {
		String jsonArray = "[\n" + "    {\n" + "        \"itemName\": \"CHOCOLATE ITEM 148\",\n"
				+ "        \"itemCode\": 51,\n" + "        \"conversionName\": \"KG\",\n"
				+ "        \"conversionId\": 1,\n" + "        \"appliesOnline\": \"No\",\n"
				+ "        \"oldAppliesOnline\": \"Yes\"\n" + "    }\n" + "]";

		// Create ObjectMapper
		mapper = new ObjectMapper();

		// Deserialize the JSON array into a list of Item objects
		List<Item> items = mapper.readValue(jsonArray,
				mapper.getTypeFactory().constructCollectionType(List.class, Item.class));

		// Print out deserialized objects
		for (Item item : items) {
			System.out.println("Item Name: " + item.getItemName());
			System.out.println("Item Code: " + item.getItemCode());
			System.out.println("Other Properties: " + item.getProperties());
		}

		// Serialize the Item objects back to JSON
		requestPayload = mapper.writeValueAsString(items);
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("item-conv-bulk-update/update"); // Change
		// to
		// your
		// endpoint
		// path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		JSONObject jsonObject = new JSONObject(responseBody);

		// Perform assertions using Hamcrest matchers
		assertThat("Status should be success", jsonObject.getString("status"), is("success"));
		assertThat("Message should be Updated details Successfully", jsonObject.getString("message"),
				is("Updated details Successfully"));
		assertThat("Data should be success", jsonObject.getString("data"), is("success"));

	}

	@Test
	public void jacksonDeserialAnnotationTest3() throws JsonMappingException, JsonProcessingException {

		String jsonInput = "{ \"categoryListValues\": [], \"itemList\": [], \"conversionList\": [] }";

		mapper = new ObjectMapper();

		// Deserialize JSON to Category object
		Category category = mapper.readValue(jsonInput, Category.class);

		// Print out the properties
		System.out.println("Properties: " + category.getProperties());

		// Serialize Category object back to JSON
		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(category);
		System.out.println("Serialized JSON:");
		System.out.println(requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload)
				.post("item-conv-bulk-update/get-item-conversion-details"); // Change to your endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		response.then().assertThat().body("status", equalTo("success")).body("message", equalTo("success"));

		// Validate specific data item properties without loops
		assertDataItem(response, 0, "CHOCOLATE ITEM 148", 51, "KG", 1, "No", "No");
		assertDataItem(response, 1, "CHOCOLATE ITEM 149", 52, "KG", 1, "Yes", "Yes");
		// Add more assertions for each item as needed
	}

	private static void assertDataItem(Response response, int index, String expectedItemName, int expectedItemCode,
			String expectedConversionName, int expectedConversionId, String expectedAppliesOnline,
			String expectedOldAppliesOnline) {
		response.then().assertThat().body("data[" + index + "].itemName", equalTo(expectedItemName))
				.body("data[" + index + "].itemCode", equalTo(expectedItemCode))
				.body("data[" + index + "].conversionName", equalTo(expectedConversionName))
				.body("data[" + index + "].conversionId", equalTo(expectedConversionId))
				.body("data[" + index + "].appliesOnline", equalTo(expectedAppliesOnline))
				.body("data[" + index + "].oldAppliesOnline", equalTo(expectedOldAppliesOnline));
	}

	@Test
	public void jacksonDeserialAnnotationTest4() throws JsonMappingException, JsonProcessingException {
		String json = "{ \"ofilter\": \"0\", \"itemList\": [\"51\"], \"referenceFilter\": 101 }";

		mapper = new ObjectMapper();
		FilterRequest filterRequest = mapper.readValue(json, FilterRequest.class);

		// Use the filterRequest object as needed
		System.out.println("Ofilter: " + filterRequest.getOfilter());
		System.out.println("Item List: " + filterRequest.getItemList());
		System.out.println("Reference Filter: " + filterRequest.getReferenceFilter());

		requestPayload = mapper.writeValueAsString(filterRequest);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload)
				.post("trans/itemconversion/get/conv-info-bulk"); // Change to your endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonDeserialAnnotationTest5() throws JsonProcessingException {
		FilterRequestModel filterRequest = new FilterRequestModel();
		filterRequest.setOfilter("0");

		// Create an instance of the nested model
		ItemConvMastBulkModel item = new ItemConvMastBulkModel();
		item.setOutletId(101);
		item.setReferenceOutletId(0);
		item.setOutletName("ARUN SUPERMARKET");
		item.setItemName("CHOCOLATE ITEM 148");
		item.setItemCode("51");
		item.setConvBaseName("KG");
		item.setConvCode("1");
		item.setUomPrice(0);
		item.setUomOnlinePrice(10);

		// Add the item to the list
		filterRequest.setItemConvMastBulkModels(List.of(item));

		// Convert the POJO to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writeValueAsString(filterRequest);
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload)
				.post("trans/itemconversion/post/conv-info-bulk"); // Change to your endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonDeserialAnnotationTest6() throws JsonProcessingException {

		FilterRequestModelBody filterRequest = new FilterRequestModelBody();
		filterRequest.setOfilter("0");

		// Create an instance of the nested model
		ItemConvMastBulkModelTest item = new ItemConvMastBulkModelTest();
		item.setOutletId(101);
		item.setReferenceOutletId(0);
		item.setOutletName("ARUN SUPERMARKET");
		item.setItemName("CHOCOLATE ITEM 148");
		item.setItemCode("51");
		item.setConvBaseName(ConvBaseName.KG); // Set the enum value
		item.setConvCode("1");
		item.setUomPrice(0);
		item.setUomOnlinePrice(10);

		// Add the item to the list
		filterRequest.setItemConvMastBulkModels(List.of(item));

		// Convert the POJO to JSON
		ObjectMapper objectMapper = new ObjectMapper();
		requestPayload = objectMapper.writeValueAsString(filterRequest);
		System.out.println(requestPayload);
		requestPayload = mapper.writeValueAsString(filterRequest);
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload)
				.post("trans/itemconversion/post/conv-info-bulk"); // Change to your endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void propertyIncludeAnnotationsTest1() {
		String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
				+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
				+ "    \"spBasedOn\": \"0\",\r\n" + "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n"
				+ "    \"refArea\": \"\",\r\n" + "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
				+ "    \"itemCode\": \"99\",\r\n" + "    \"isChildItems\": \"true\",\r\n"
				+ "    \"hstock\": \"true\",\r\n" + "    \"catName\": \"\"\r\n" + "\r\n" + "}";
		mapper = new ObjectMapper();
		try {
			ItemModel product = mapper.readValue(jsonPayload, ItemModel.class);
			// Now you can use the `product` object as needed
			System.out.println("Item Code: " + product.getItemCode());
			requestPayload = mapper.writeValueAsString(product);

			requestPayload = mapper.writeValueAsString(product);
			System.out.println(requestPayload);
			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);
			node = mapper.readTree(responseBody);

			// Fetch values from JSON
			System.out.println("Fetched Values:");
			fetchValuesDynamically(node, "");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void propertyIncludeAnnotationsTest2() {
		mapper = new ObjectMapper();

		String jsonData = "{\r\n" + "    \"sender\": \"0\",\r\n" + "    \"type\": \"S\",\r\n"
				+ "    \"base\": \"0\",\r\n" + "    \"hstock\": \"1\",\r\n" + "    \"catCode\": \"\",\r\n"
				+ "    \"catName\": \"\",\r\n" + "    \"catValue\": \"\",\r\n"
				+ "    \"selectedOutlet\": \"101#102\",\r\n" + "    \"selectedAreas\": \"\",\r\n"
				+ "    \"sendOutlet\": \"0\",\r\n" + "    \"deliveryDate\": \"07/10/2024 4:14 PM\",\r\n"
				+ "    \"basedOn\": \"0\",\r\n" + "    \"spgroupCode\": \"\",\r\n" + "    \"spgroup\": \"\",\r\n"
				+ "    \"childItems\": \"1\",\r\n" + "    \"conform\": \"0\",\r\n" + "    \"parentItemList\": [],\r\n"
				+ "    \"changeSellingListItem\": [\r\n" + "        {\r\n" + "            \"itemCode\": \"99\",\r\n"
				+ "            \"itemName\": \"APR1604\",\r\n" + "            \"oldMRP\": \"2900\",\r\n"
				+ "            \"newMRP\": \"2900\",\r\n" + "            \"oldSP\": \"2000\",\r\n"
				+ "            \"newSP\": 1999,\r\n" + "            \"compId\": \"\",\r\n"
				+ "            \"purchasePrice\": \"10\",\r\n" + "            \"batchNum\": \"NA\",\r\n"
				+ "            \"eanCode\": \"\",\r\n" + "            \"newMinSP\": \"0\",\r\n"
				+ "            \"newMinSPCC\": \"0\",\r\n" + "            \"additionalAmt\": \"\",\r\n"
				+ "            \"changeId\": \"0\",\r\n" + "            \"subValueMRP\": 0,\r\n"
				+ "            \"subValueSP\": 0\r\n" + "        }\r\n" + "    ]\r\n" + "}";

		try {
			// Deserialize JSON to POJO
			ItemChangeRequest request = mapper.readValue(jsonData, ItemChangeRequest.class);
			System.out.println("Deserialized object: " + request.getSender());

			// Serialize POJO to JSON
			requestPayload = mapper.writeValueAsString(request);
			System.out.println("Serialized JSON: " + requestPayload);

			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/save");

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void propertyIncludeAnnotationsTest3() throws JsonProcessingException {

		SimpleProduct simpleProduct = new SimpleProduct();
		simpleProduct.setProductType("1");
		simpleProduct.setBase("0");
		simpleProduct.setGroupCode("Group A");
		simpleProduct.setItemCode("98");
		simpleProduct.setBulkType("Bulk");
		simpleProduct.setSpBasedOn("0");
		simpleProduct.setApplyFor("0");
		simpleProduct.setCatCode("");
		simpleProduct.setCatName("");
		simpleProduct.setCatValueCode("");
		simpleProduct.setHstock("true");
		simpleProduct.setIsChildItems("true");
		simpleProduct.setRefArea("");
		simpleProduct.setRefOutlet("");
		simpleProduct.setSpBasedOn("0");

		// Create ObjectMapper instance
		mapper = new ObjectMapper();
		mapper.enable(SerializationFeature.INDENT_OUTPUT); // For pretty printing

		// Serialize SimpleProduct to JSON
		requestPayload = mapper.writeValueAsString(simpleProduct);
		System.out.println("Serialized SimpleProduct to JSON:\n" + requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		mapper = new ObjectMapper();

		try {
			// Parse JSON string into JsonNode
			node = mapper.readTree(responseBody);

			// Fetch values directly
			String status = node.path("status").asText();
			String message = node.path("message").asText();
			String outlets = node.path("data").path("outlets").asText();
			boolean allowLessSp = node.path("data").path("allowLessSp").asBoolean();

			// Fetching the csListItem array
			JsonNode csListItemNode = node.path("data").path("csListItem");
			for (int i = 0; i < csListItemNode.size(); i++) {
				JsonNode item = csListItemNode.get(i);
				String itemCode = item.path("itemCode").asText();
				String itemName = item.path("itemName").asText();
				String oldMRP = item.path("oldMRP").asText();
				String newMRP = item.path("newMRP").asText();
				String oldSP = item.path("oldSP").asText();
				String newSP = item.path("newSP").asText();
				String compId = item.path("compId").asText();
				String purchasePrice = item.path("purchasePrice").asText();
				String batchNum = item.path("batchNum").asText();
				String eanCode = item.path("eanCode").asText();
				String newMinSP = item.path("newMinSP").asText();
				String newMinSPCC = item.path("newMinSPCC").asText();
				String additionalAmt = item.path("additionalAmt").asText();
				String changeId = item.path("changeId").asText();
				double subValueMRP = item.path("subValueMRP").asDouble();
				double subValueSP = item.path("subValueSP").asDouble();

				// Print item details
				System.out.println("Item Code: " + itemCode);
				System.out.println("Item Name: " + itemName);
				System.out.println("Old MRP: " + oldMRP);
				System.out.println("New MRP: " + newMRP);
				System.out.println("Old SP: " + oldSP);
				System.out.println("New SP: " + newSP);
				System.out.println("Comp ID: " + compId);
				System.out.println("Purchase Price: " + purchasePrice);
				System.out.println("Batch Number: " + batchNum);
				System.out.println("EAN Code: " + eanCode);
				System.out.println("New Min SP: " + newMinSP);
				System.out.println("New Min SP CC: " + newMinSPCC);
				System.out.println("Additional Amount: " + additionalAmt);
				System.out.println("Change ID: " + changeId);
				System.out.println("Sub Value MRP: " + subValueMRP);
				System.out.println("Sub Value SP: " + subValueSP);
				System.out.println("---------------");
			}

			// Print other fields
			System.out.println("Status: " + status);
			System.out.println("Message: " + message);
			System.out.println("Outlets: " + outlets);
			System.out.println("Allow Less SP: " + allowLessSp);
			System.out.println("Parent Item List: " + node.path("data").path("parentItemList"));

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void JsonTypeNameExample() throws JsonMappingException, JsonProcessingException {

		String jsonString = "{\n" + "    \"productType\": \"1\",\n" + "    \"type\": \"S\",\n"
				+ "    \"base\": \"0\",\n" + "    \"groupCode\": \"\",\n" + "    \"bulkType\": \"\",\n"
				+ "    \"spBasedOn\": \"0\",\n" + "    \"applyFor\": \"0\",\n" + "    \"refOutlet\": \"\",\n"
				+ "    \"refArea\": \"\",\n" + "    \"catCode\": \"\",\n" + "    \"catValueCode\": \"\",\n"
				+ "    \"itemCode\": \"98\",\n" + "    \"isChildItems\": \"true\",\n" + "    \"hstock\": \"true\",\n"
				+ "    \"catName\": \"\"\n" + "}";

		// Deserialize the JSON string into a Product object
		ObjectMapper objectMapper = new ObjectMapper();
		ProductListModel product = objectMapper.readValue(jsonString, ProductListModel.class);

		// Print the deserialized object
		System.out.println("Deserialized Product: " + product);

		// Serialize the Product object back to JSON
		String serializedJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		System.out.println("Serialized JSON:\n" + serializedJson);

	}

	@Test
	public void jacksonJSONFormatAnnotations() throws JsonProcessingException, ParseException {
		PurchaseOrderTest purchaseOrder = new PurchaseOrderTest();
		purchaseOrder.setButtonCaption("Save and Send");
		purchaseOrder.setTargetOutletId(101);
		purchaseOrder.setShipToOutletId(101);
		purchaseOrder.setLocationId("1");

		// Date fields (you can also set these from a Date object)
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		purchaseOrder.setExpiryDate(dateFormat.parse("2024-10-11"));
		purchaseOrder.setPoDate(dateFormat.parse("2024-10-08"));
		purchaseOrder.setDeliveryDate(dateFormat.parse("2024-10-09"));

		purchaseOrder.setSupplierId("1N60000397");
		purchaseOrder.setPoRemarks("jmn");
		purchaseOrder.setPoType("All");
		purchaseOrder.setCategoryId(0);
		purchaseOrder.setFreightCharge(0.0);
		purchaseOrder.setCashDiscPerc("0");
		purchaseOrder.setCashDiscAmount(0.0);
		purchaseOrder.setCessAmount(0.0);
		purchaseOrder.setCessPerc(0.0);
		purchaseOrder.setPoNo("");
		purchaseOrder.setPoAmount(897.336);
		purchaseOrder.setEdCessAmount(0);
		purchaseOrder.setEdCessPerc(0);
		purchaseOrder.setAddiEdCessAmount(0);
		purchaseOrder.setAddiEdCessPerc(0);
		purchaseOrder.setExciseDutyAmount(0);
		purchaseOrder.setExciseDutyPerc(0);
		purchaseOrder.setPackAmount(0);
		purchaseOrder.setExtraCessAmount(0);

		// Add item details
		PurchaseOrderTest.ItemDetails itemDetails = new PurchaseOrderTest.ItemDetails();
		itemDetails.setCpId(1);
		itemDetails.setItemCode(991794);
		itemDetails.setCostPrice(99.0);
		itemDetails.setUomQty(10);
		itemDetails.setUomType("AKILAN");
		itemDetails.setConvFactor(1);
		itemDetails.setPurchaseDiscPerc("12");
		itemDetails.setPurchaseDiscAmount(118.8);
		itemDetails.setSellingPrice(900.0);
		itemDetails.setMrp(1234.0);
		itemDetails.setFreeQty(0);
		itemDetails.setTax(3);
		itemDetails.setTaxAmount(26.136);
		itemDetails.setAmount(990.0);
		itemDetails.setSurchargePerc(0);
		itemDetails.setSurchargeAmount(0);
		itemDetails.setAdditionalTaxPerc(0);
		itemDetails.setAdditionalTaxAmount(0);
		itemDetails.setCessPerc(0);
		itemDetails.setCessAmount(0);
		itemDetails.setEdCessPerc(0);
		itemDetails.setEdCessAmount(0);
		itemDetails.setAddiEdCessPerc(0);
		itemDetails.setAddiEdCessAmount(0);
		itemDetails.setExtraCessAmount(0);
		itemDetails.setExciseDutyPerc(0);
		itemDetails.setExciseDutyAmount(0);
		itemDetails.setPackAmount(0);
		itemDetails.setFormulaId(0);
		itemDetails.setCombinationId("COMBID");
		itemDetails.setSaletaxPerc(3);
		itemDetails.setCpFreightCharge(0);
		itemDetails.setOrderQty(10);
		itemDetails.setCashDiscAmount(0);
		itemDetails.setMargin(100);
		itemDetails.setNetOrderRate(897.336);
		itemDetails.setGstTaxCode(0);

		// Setting the storeAllocation with an empty array
		String[] allocations = new String[0]; // Initialize empty array
		purchaseOrder.setStoreAllocation(allocations);
		purchaseOrder.setItemDetails(List.of(itemDetails));
		mapper = new ObjectMapper();

		// Enable pretty-printing for better readability
		mapper.enable(SerializationFeature.INDENT_OUTPUT);

		// Serialize the PurchaseOrder object to JSON
		requestPayload = mapper.writeValueAsString(purchaseOrder);
		System.out.println("Serialized JSON: \n" + requestPayload);

		// Deserialize the JSON back to Java object
		PurchaseOrderTest deserializedPurchaseOrder = mapper.readValue(requestPayload, PurchaseOrderTest.class);
		System.out.println("Deserialized PurchaseOrder: " + deserializedPurchaseOrder.getButtonCaption());

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchase/raisePO");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonUnWrappedAnnotations() throws JsonMappingException, JsonProcessingException {

		mapper = new ObjectMapper();

		// Create ApprovalDetails instance
		ApprovalDetails approvalDetails = new ApprovalDetails();
		approvalDetails.setApprovalInvoiceNo("781812227777777");
		approvalDetails.setApprovalInvoiceDate("2024-10-08");
		approvalDetails.setApprovalInvoiceRemarks("Remarks");
		approvalDetails.setOutletId(2);
		approvalDetails.setApprovalStatus(2);
		approvalDetails.setApprovalRemarks("12");

		// Create PurchaseApproval instance
		PurchaseApproval purchaseApproval = new PurchaseApproval();
		purchaseApproval.setGrnPk(15);
		purchaseApproval.setGrnNo("12");
		purchaseApproval.setApprovalDetails(approvalDetails);

		// Add PurchaseApproval object to List
		List<PurchaseApproval> purchaseApprovalList = new ArrayList<>();
		purchaseApprovalList.add(purchaseApproval);

		// Serialize to JSON (Array format)
		requestPayload = mapper.writeValueAsString(purchaseApprovalList);
		System.out.println("Serialized JSON Array: " + requestPayload);

		// Deserialize from JSON (Array format)
		List<PurchaseApproval> deserializedList = mapper.readValue(requestPayload,
				new TypeReference<List<PurchaseApproval>>() {
				});
		System.out.println("Deserialized List size: " + deserializedList.size());
		System.out.println("Deserialized Object GrnNo: " + deserializedList.get(0).getGrnNo());

		mapper.enable(SerializationFeature.INDENT_OUTPUT);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("approval/updateGrnApprovalStatus");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		response.then().statusCode(200) // Assert that the status code is 200
				.body("status", equalTo("success")) // Assert the "status" field
				.body("message", equalTo("GRN Status Updated Successfully")) // Assert the "message" field
				.body("data", equalTo(""));// Assert the "data" field (empty in this case)

	}

	@Test
	public void jacksonjsonViewAnnotations() throws JsonProcessingException {

		PurchaseOrderGrnApproval approval = new PurchaseOrderGrnApproval();
		approval.setGrnPk(15);
		approval.setGrnNo("12");
		approval.setApprovalInvoiceNo("781812227777777");
		approval.setApprovalInvoiceDate("2024-10-08");
		approval.setApprovalInvoiceRemarks("Remarks");
		approval.setOutletId(2);
		approval.setApprovalStatus(2);
		approval.setApprovalRemarks("12");

		// Add to a list (since the structure is an array)
		List<PurchaseOrderGrnApproval> approvals = new ArrayList<>();
		approvals.add(approval);

		// Create ObjectMapper
		mapper = new ObjectMapper();

		// Serialize using PublicView
		requestPayload = mapper.writerWithView(Views.PublicView.class).writeValueAsString(approvals);
		System.out.println("Public View JSON: " + requestPayload);

		// Deserialize back to the object using one of the views
		List<PurchaseOrderGrnApproval> deserializedApprovals = mapper.readerWithView(Views.PublicView.class)
				.forType(new TypeReference<List<PurchaseOrderGrnApproval>>() {
				}).readValue(requestPayload);
		System.out.println("Deserialized Object GrnNo: " + deserializedApprovals.get(0).getGrnNo());

		mapper.enable(SerializationFeature.INDENT_OUTPUT);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("approval/updateGrnApprovalStatus");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		response.then().statusCode(200) // Assert that the status code is 200
				.body("status", equalTo("success")) // Assert the "status" field
				.body("message", equalTo("GRN Status Updated Successfully")) // Assert the "message" field
				.body("data", equalTo(""));// Assert the "data" field (empty in this case)

	}

	@Test
	public void jacksonManagedBackReference() throws JsonProcessingException {

		ScreenInfo screenInfo = new ScreenInfo();
		screenInfo.setScreenCode("flatOffer");
		screenInfo.setScreenName("Flat Offer");
		screenInfo.setFilterMaxHistory(10);
		screenInfo.setReplaceIfExists(true);

		// Create FilterInfo object and set back reference to ScreenInfo
		FilterInfoModel filterInfo = new FilterInfoModel();
		filterInfo.setFilterValue("1N60000011");
		filterInfo.setFilterValueDescription("AAKASH KUMAR");
		filterInfo.setFilterName("Supplier");
		filterInfo.setFilterCode("supplier");
		filterInfo.setScreenInfo(screenInfo); // Back reference

		// Set the FilterInfo list to ScreenInfo
		List<FilterInfoModel> filterList = new ArrayList<>();
		filterList.add(filterInfo);
		screenInfo.setFilterInfo(filterList);

		// Serialize the ScreenInfo object to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writeValueAsString(screenInfo);
		System.out.println("Serialized JSON: " + requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("hq/filter/flatoffer");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println(responseBody);

	}

	@Test
	public void jacksonRootName() throws JsonProcessingException {
		FilterInfoModelArray filterInfo = new FilterInfoModelArray();
		filterInfo.setFilterValue("1N60000011");
		filterInfo.setFilterValueDescription("AAKASH KUMAR");
		filterInfo.setFilterName("Supplier");
		filterInfo.setFilterCode("supplier");

		// Create the ScreenInfoModel object
		ScreenInfoModel screenInfoModel = new ScreenInfoModel();
		screenInfoModel.setScreenCode("flatOffer");
		screenInfoModel.setScreenName("Flat Offer");
		screenInfoModel.setFilterMaxHistory(10);
		screenInfoModel.setReplaceIfExists(true);
		screenInfoModel.setFilterInfo(new FilterInfoModelArray[] { filterInfo }); // Set the filterInfo array

		// Create ObjectMapper and enable WRAP_ROOT_VALUE to wrap the root
		mapper = new ObjectMapper();

		// Serialize the ScreenInfoModel
		requestPayload = mapper.writeValueAsString(screenInfoModel);

		// Print the serialized JSON
		System.out.println("Serialized JSON Output: " + requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("hq/filter/flatoffer");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonIndentityInfo() throws JsonProcessingException {

		FlatOfferDetailModel detail1 = new FlatOfferDetailModel("0", "0.0", 51, "CHOCOLATE ITEM 148", 0, "All Items", 0,
				"Equal To", "1", "Quantity", 8, 90, 0, 0, 1);
		FlatOfferDetailModel detail2 = new FlatOfferDetailModel("0", "0.0", 991797, "SYS 6841 LC", 0, "All Items", 0,
				"Equal To", "1", "Quantity", 8, 90, 0, 0, 42);

		// Create the flat offer details list
		List<FlatOfferDetailModel> flatOfferDetails = new ArrayList<>();
		flatOfferDetails.add(detail1);
		flatOfferDetails.add(detail2);

		// Create the flat offer
		FlatOfferModel flatOffer = new FlatOfferModel(flatOfferDetails, 0, 0);

		// Create ObjectMapper
		mapper = new ObjectMapper();

		// Serialize the flat offer to JSON
		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(flatOffer);
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/164/flatofferproducts");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void customerJacksonAnnotations() throws JsonProcessingException {
		OfferDetailsModel offerDetail = new OfferDetailsModel("Quantity", "Equal To", 0, 0, 0, "All Items", 0, 0, 0,
				"1N60000011", "false");

		// Create an ObjectMapper instance
		mapper = new ObjectMapper();

		// Serialize the product object
		requestPayload = mapper.writeValueAsString(offerDetail);

		// Output the JSON string
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/164/filter");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void jacksonMixInExample() throws JsonProcessingException {
		ItemMinMaxDetail itemDetail = new ItemMinMaxDetail(2, 10, 54, "CHOCOLATE ITEM 151");
		List<ItemMinMaxDetail> itemDetailsList = new ArrayList<>();
		itemDetailsList.add(itemDetail);

		// Create Payload instance
		Payload payload = new Payload(itemDetailsList, 102);

		mapper = new ObjectMapper();
		mapper.addMixIn(Payload.class, PayloadMixIn.class);
		mapper.addMixIn(ItemMinMaxDetail.class, ItemMinMaxDetailMixIn.class);

		// Serialize the Payload instance to JSON
		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		System.out.println("Serialized JSON:\n" + requestPayload);

		// Deserialize the JSON back to Payload object
		Payload deserializedPayload = mapper.readValue(requestPayload, Payload.class);
		System.out.println("Deserialized Payload object: " + deserializedPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("outlet-min-max/save-min-max-details");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	// Method to fetch values dynamically
	private static void fetchValuesDynamically(JsonNode node, String parentKey) {
		if (node.isObject()) {
			// Iterate through fields of the object
			Iterator<String> fieldNames = node.fieldNames();
			while (fieldNames.hasNext()) {
				String fieldName = fieldNames.next();
				JsonNode fieldValue = node.get(fieldName);
				String fullKey = parentKey.isEmpty() ? fieldName : parentKey + "." + fieldName;
				fetchValuesDynamically(fieldValue, fullKey); // Recursive call
			}
		} else if (node.isArray()) {
			// Check if the array is empty
			if (node.size() == 0) {
				System.out.println(parentKey + ": []"); // Print empty array
			} else {
				// Iterate through elements of the array
				for (int i = 0; i < node.size(); i++) {
					JsonNode arrayElement = node.get(i);
					fetchValuesDynamically(arrayElement, parentKey + "[" + i + "]"); // Recursive call
				}
			}
		} else {
			// Print the key and value
			System.out.println(parentKey + ": " + node.asText());
		}
	}

	@Test
	public void xmlserialization() throws JsonProcessingException {
		ProductModelData product = new ProductModelData("1", "S", "0", "", "", "0", "0", "", "", "", "", "98", true,
				true, "");

		// Serialize to JSON
		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		System.out.println("Serialized JSON: ");
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		JsonPath jsonPath = new JsonPath(responseBody);

		try {
			// Create an instance of the POJO with sample data
			ChangeSellingData changeSellingData = new ChangeSellingData();
			changeSellingData.setStatus(jsonPath.getString("status"));
			changeSellingData.setMessage(jsonPath.getString("message"));

			ChangeSellingData.Data data = new ChangeSellingData.Data();
			data.setOutlets(jsonPath.getString("data.outlets"));
			data.setAllowLessSp(jsonPath.getBoolean("data.allowLessSp"));

			ChangeSellingData.CsListItem item = new ChangeSellingData.CsListItem();
			item.setItemCode(jsonPath.getString("data.csListItem[0].itemCode"));
			item.setItemName(jsonPath.getString("data.csListItem[0].itemName"));
			item.setOldMRP(jsonPath.getString("data.csListItem[0].oldMRP"));
			item.setNewMRP(jsonPath.getString("data.csListItem[0].newMRP"));
			item.setOldSP(jsonPath.getString("data.csListItem[0].oldSP"));
			item.setNewSP(jsonPath.getString("data.csListItem[0].newSP"));
			item.setCompId(jsonPath.getString("data.csListItem[0].compId"));
			item.setPurchasePrice(jsonPath.getString("data.csListItem[0].purchasePrice"));
			item.setBatchNum(jsonPath.getString("data.csListItem[0].batchNum"));
			item.setEanCode(jsonPath.getString("data.csListItem[0].eanCode"));
			item.setNewMinSP(jsonPath.getString("data.csListItem[0].newMinSP"));
			item.setNewMinSPCC(jsonPath.getString("data.csListItem[0].newMinSPCC"));
			item.setAdditionalAmt(jsonPath.getString("data.csListItem[0].additionalAmt"));
			item.setChangeId(jsonPath.getString("data.csListItem[0].changeId"));
			item.setSubValueMRP(jsonPath.getDouble("data.csListItem[0].subValueMRP"));
			item.setSubValueSP(jsonPath.getDouble("data.csListItem[0].subValueSP"));

			data.setCsListItem(List.of(item));

			data.setParentItemList(jsonPath.getList("data.parentItemList")); // Empty list for parentItemList

			changeSellingData.setData(data);

			// Create an XmlMapper
			XmlMapper xmlMapper = new XmlMapper();

			// Serialize Java object to XML
			String xml = xmlMapper.writeValueAsString(changeSellingData);

			// Print the XML
			System.out.println(xml);

			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(new java.io.ByteArrayInputStream(xml.getBytes()));

			// Create XPath instance
			XPathFactory xPathFactory = XPathFactory.newInstance();
			XPath xpath = xPathFactory.newXPath();

			// Extract and assert values from XML
			assertEquals("success",
					(String) xpath.evaluate("/ChangeSellingData/status", document, XPathConstants.STRING));
			assertEquals("Change Selling Data Fetched successfully",
					(String) xpath.evaluate("/ChangeSellingData/message", document, XPathConstants.STRING));

			assertEquals("102,101",
					(String) xpath.evaluate("/ChangeSellingData/data/outlets", document, XPathConstants.STRING));
			assertEquals("false",
					(String) xpath.evaluate("/ChangeSellingData/data/allowLessSp", document, XPathConstants.STRING));

			assertEquals("98", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/itemCode",
					document, XPathConstants.STRING));
			assertEquals("APR16", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/itemName",
					document, XPathConstants.STRING));
			assertEquals("345", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/oldMRP",
					document, XPathConstants.STRING));
			assertEquals("345", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newMRP",
					document, XPathConstants.STRING));
			assertEquals("343", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/oldSP", document,
					XPathConstants.STRING));
			assertEquals("0.0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newSP", document,
					XPathConstants.STRING));

			assertEquals("100", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/purchasePrice",
					document, XPathConstants.STRING));
			assertEquals("NA", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/batchNum",
					document, XPathConstants.STRING));
			assertEquals("", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/eanCode", document,
					XPathConstants.STRING));

			assertEquals("0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newMinSP",
					document, XPathConstants.STRING));
			assertEquals("0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newMinSPCC",
					document, XPathConstants.STRING));

			assertEquals("", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/additionalAmt",
					document, XPathConstants.STRING));
			assertEquals("0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/changeId",
					document, XPathConstants.STRING));

			assertEquals("0.0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/subValueMRP",
					document, XPathConstants.STRING));
			assertEquals("0.0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/subValueSP",
					document, XPathConstants.STRING));

			System.out.println("All XML assertions passed successfully!");
			extractAndPrint(xml, "status");
			extractAndPrint(xml, "message");
			extractAndPrint(xml, "outlets");
			extractAndPrint(xml, "allowLessSp");
			extractAndPrint(xml, "itemCode");
			extractAndPrint(xml, "itemName");
			extractAndPrint(xml, "oldMRP");
			extractAndPrint(xml, "newMRP");
			extractAndPrint(xml, "oldSP");
			extractAndPrint(xml, "newSP");
			extractAndPrint(xml, "purchasePrice");
			extractAndPrint(xml, "batchNum");
			extractAndPrint(xml, "newMinSP");
			extractAndPrint(xml, "newMinSPCC");
			extractAndPrint(xml, "changeId");
			extractAndPrint(xml, "subValueMRP");
			extractAndPrint(xml, "subValueSP");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void extractAndPrint(String xml, String tagName) {
		if (xml.contains("<" + tagName + ">")) {
			System.out.println("The length is : " + xml.indexOf("<" + tagName + ">"));
			int start = xml.indexOf("<" + tagName + ">") + ("<" + tagName + ">").length();
			System.out.println(start); // 27 is the start
			int end = xml.indexOf("</" + tagName + ">");
			System.out.println(end);
			String tagValue = xml.substring(start, end);
			System.out.println(tagName + " value: " + tagValue);
		} else {
			System.out.println(tagName + " tag not found.");
		}
	}

	@Test
	public void xmlSerializationUsingMarshaller() throws JsonProcessingException {
		ProductModelData product = new ProductModelData("1", "S", "0", "", "", "0", "0", "", "", "", "", "98", true,
				true, "");

		// Serialize to JSON
		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		System.out.println("Serialized JSON: ");
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		JsonPath jsonPath = new JsonPath(responseBody);

		try {
			// Create an instance of the POJO with sample data
			ChangeSellingRequest changeSellingData = new ChangeSellingRequest();
			changeSellingData.setStatus(jsonPath.getString("status"));
			changeSellingData.setMessage(jsonPath.getString("message"));

			ChangeSellingRequest.Data data = new ChangeSellingRequest.Data();
			data.setOutlets(jsonPath.getString("data.outlets"));
			data.setAllowLessSp(jsonPath.getBoolean("data.allowLessSp"));

			ChangeSellingRequest.CsListItem item = new ChangeSellingRequest.CsListItem();
			item.setItemCode(jsonPath.getString("data.csListItem[0].itemCode"));
			item.setItemName(jsonPath.getString("data.csListItem[0].itemName"));
			item.setOldMRP(jsonPath.getString("data.csListItem[0].oldMRP"));
			item.setNewMRP(jsonPath.getString("data.csListItem[0].newMRP"));
			item.setOldSP(jsonPath.getString("data.csListItem[0].oldSP"));
			item.setNewSP(jsonPath.getString("data.csListItem[0].newSP"));
			item.setCompId(jsonPath.getString("data.csListItem[0].compId"));
			item.setPurchasePrice(jsonPath.getString("data.csListItem[0].purchasePrice"));
			item.setBatchNum(jsonPath.getString("data.csListItem[0].batchNum"));
			item.setEanCode(jsonPath.getString("data.csListItem[0].eanCode"));
			item.setNewMinSP(jsonPath.getString("data.csListItem[0].newMinSP"));
			item.setNewMinSPCC(jsonPath.getString("data.csListItem[0].newMinSPCC"));
			item.setAdditionalAmt(jsonPath.getString("data.csListItem[0].additionalAmt"));
			item.setChangeId(jsonPath.getString("data.csListItem[0].changeId"));
			item.setSubValueMRP(jsonPath.getDouble("data.csListItem[0].subValueMRP"));
			item.setSubValueSP(jsonPath.getDouble("data.csListItem[0].subValueSP"));

			data.setCsListItem(List.of(item));

			data.setParentItemList(jsonPath.getList("data.parentItemList")); // Empty list for parentItemList

			changeSellingData.setData(data);
			JAXBContext jaxbContext = JAXBContext.newInstance(ChangeSellingRequest.class);
			Marshaller marshaller = jaxbContext.createMarshaller();

			// Set the output format
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

			// Marshal the request object to XML
			marshaller.marshal(changeSellingData, System.out);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void itemUpdationTest() throws JsonProcessingException {
		ProductGrouping product = new ProductGrouping();
		product.setProductType("K");
		product.setProductName("CHOCOLATE ITEM 153");
		product.setProductQty("1");
		product.setMappingStatus(0);
		product.setBasicCost("0");
		product.setSellingPrice("0");
		product.setMpCode("1");
		product.setMpItemCode("56");

		// Create and add main items
		MainItem mainItem = new MainItem();
		mainItem.setItemName("APR16");
		mainItem.setItemCode("98");
		mainItem.setActualItemQty(144);
		mainItem.setConversionType("GM");
		mainItem.setConversionUnit("12");
		mainItem.setItemQty(12);
		mainItem.setHqConvCode("2");

		List<MainItem> mainItems = new ArrayList<>();
		mainItems.add(mainItem);
		product.setMainItems(mainItems);

		// Set empty lists for replacement and add-on items
		product.setReplacementItems(new ArrayList<>());
		product.setAddOnItems(new ArrayList<>());

		// Serialize the product object to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		System.out.println("Request Payload (JSON): " + requestPayload);

		// Send the request and capture the response
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("itemgrouping/saveitemgrouping");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Parse the response body
		JsonPath jsonPath = new JsonPath(responseBody);
		ProductGroupingResponseModel group = new ProductGroupingResponseModel();
		group.setMessage(jsonPath.getString("message"));
		group.setStatus(jsonPath.getString("status"));

		// Serialize the response to XML
		XmlMapper xmlMapper = new XmlMapper();
		try {
			// Specify the XML file path
			File xmlFile = new File(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\itemgroupResponse.xml");
			xmlMapper.writeValue(xmlFile, product);
			System.out.println("Product serialized to XML file: " + xmlFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void MapToJsonSerialization() throws JsonMappingException, JsonProcessingException {
		Map<String, Object> mainItem = new HashMap<>();
		mainItem.put("itemName", "APR16");
		mainItem.put("itemCode", "98");
		mainItem.put("actualItemQty", 144);
		mainItem.put("conversionType", "GM");
		mainItem.put("conversionUnit", "12");
		mainItem.put("itemQty", 12);
		mainItem.put("hqConvCode", "2");

		// Create the List of mainItems
		List<Map<String, Object>> mainItemsList = new ArrayList<>();
		mainItemsList.add(mainItem);

		// Create the Map for the main JSON structure
		Map<String, Object> jsonMap = new HashMap<>();
		jsonMap.put("productType", "K");
		jsonMap.put("productName", "CHOCOLATE ITEM 153");
		jsonMap.put("productQty", "1");
		jsonMap.put("mappingStatus", 0);
		jsonMap.put("basicCost", "0");
		jsonMap.put("sellingPrice", "0");
		jsonMap.put("mpCode", "1");
		jsonMap.put("mpItemCode", "56");
		jsonMap.put("mainItems", mainItemsList);
		jsonMap.put("replacementItems", new ArrayList<>());
		jsonMap.put("addOnItems", new ArrayList<>());

		// Serialize the Map to JSON String
		try {
			mapper = new ObjectMapper();
			requestPayload = mapper.writeValueAsString(jsonMap);
			System.out.println("Serialized JSON: " + requestPayload);
		} catch (Exception e) {
			e.printStackTrace();
		}
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("itemgrouping/saveitemgrouping");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		Map<String, Object> deserializedMap = mapper.readValue(responseBody, new TypeReference<Map<String, Object>>() {
		});

		// Print the deserialized Map
		System.out.println("Deserialized Map: " + deserializedMap);
		XmlMapper xmlMapper = new XmlMapper();
		String xmlString = xmlMapper.writeValueAsString(deserializedMap);
		System.out.println("Serialized XML: " + xmlString);
	}

	@Test
	public void fetchItemNames() throws FileNotFoundException, IOException, ClassNotFoundException {
		Map<String, Object> map = new HashMap<>();
		map.put("value", "");
		try {
			mapper = new ObjectMapper();
			requestPayload = mapper.writeValueAsString(map);
			System.out.println("Serialized JSON: " + requestPayload);
		} catch (Exception e) {
			e.printStackTrace();
		}

		// Step 2: Send the POST request
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("master/item/item-names");

		// Print the response status code and body
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Step 3: Deserialize the response body to a Map
		Map<String, Object> deserializedMap = mapper.readValue(responseBody, new TypeReference<Map<String, Object>>() {
		});
		System.out.println("Deserialized Map: " + deserializedMap);

		// Step 4: Serialize the Map to a file named "map.ser"
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("map.ser"))) {
			oos.writeObject(deserializedMap);
			System.out.println("Map has been serialized to map.ser");
		}

		// Step 5: Deserialize the Map from the file
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("map.ser"))) {
			@SuppressWarnings("unchecked")
			Map<String, Object> mapp = (Map<String, Object>) ois.readObject();
			System.out.println("Deserialized Map from file: " + mapp);
		}

		try {
			YAMLMapper yamlMapper = new YAMLMapper();
			String yamlString = yamlMapper.writeValueAsString(deserializedMap);
			System.out.println("Serialized YAML: " + yamlString);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void JsonFilterExample1() {

		mapper = new ObjectMapper();

		try {
			// Create Product object (payload)
			ProductModelDataCon product = new ProductModelDataCon("1", "S", "0", "", "", "", "", "0", "0", "", "", "",
					"", "98", "true", "true", "");

			// Apply filter and serialize (all fields will be included, no exclusion)
			FilterProvider provider = getFilterProvider();
			requestPayload = mapper.writer(provider).writeValueAsString(product);
			System.out.println(requestPayload);
			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

			// Print the response status code and body
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static FilterProvider getFilterProvider() {
		// Create a custom filter that includes all fields (no exclusions)
		PropertyFilter customFilter = new SimpleBeanPropertyFilter() {
			@Override
			public void serializeAsField(Object obj, JsonGenerator generator, SerializerProvider provider,
					PropertyWriter writer) throws Exception {
				if (include(writer)) {
					writer.serializeAsField(obj, generator, provider); // Serialize all fields
				} else if (!generator.canOmitFields()) {
					writer.serializeAsOmittedField(obj, generator, provider);
				}
			}

			@Override
			protected boolean include(BeanPropertyWriter writer) {
				return true; // Include all fields
			}

			@Override
			protected boolean include(PropertyWriter writer) {
				return true; // Include all fields
			}
		};

		// Create filter provider and return it
		FilterProvider filterObj = new SimpleFilterProvider().addFilter("AllFieldsFilter", customFilter);
		return filterObj;
	}

	@Test
	public void jacksonJsonGenerator() {

		JsonFactory factory = new JsonFactory();
		StringWriter stringWriter = new StringWriter();

		// Create a JsonGenerator for writing JSON to a file
		try (JsonGenerator generator = factory.createGenerator(stringWriter)) {

			// Start writing the JSON object
			generator.writeStartObject();

			// Write fields to the JSON object
			generator.writeStringField("productType", "K");
			generator.writeStringField("productName", "CHOCOLATE ITEM 153");
			generator.writeNumberField("productQty", 1);
			generator.writeNumberField("mappingStatus", 0);
			generator.writeNumberField("basicCost", 0);
			generator.writeNumberField("sellingPrice", 0);
			generator.writeStringField("mpCode", "1");
			generator.writeStringField("mpItemCode", "56");

			// Write an array of "mainItems"
			generator.writeFieldName("mainItems");
			generator.writeStartArray(); // Start the array

			// Start first item in the "mainItems" array
			generator.writeStartObject();
			generator.writeStringField("itemName", "APR16");
			generator.writeStringField("itemCode", "98");
			generator.writeNumberField("actualItemQty", 144);
			generator.writeStringField("conversionType", "GM");
			generator.writeStringField("conversionUnit", "12");
			generator.writeNumberField("itemQty", 12);
			generator.writeStringField("hqConvCode", "2");
			generator.writeEndObject(); // End the first item in the array

			generator.writeEndArray(); // End the array

			// Add empty arrays for replacementItems and addOnItems
			generator.writeFieldName("replacementItems");
			generator.writeStartArray(); // Empty array
			generator.writeEndArray();

			generator.writeFieldName("addOnItems");
			generator.writeStartArray(); // Empty array
			generator.writeEndArray();

			// End the main object
			generator.writeEndObject();

			// Flush and close the generator
			generator.flush();

			requestPayload = stringWriter.toString();

			// Print the generated JSON string
			System.out.println("Generated JSON as String:");
			System.out.println(requestPayload);

			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("itemgrouping/saveitemgrouping");

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void itemUpadtionTest() {

		JsonFactory factory = new JsonFactory();

		// Create a StringWriter to capture the JSON output as a String
		StringWriter stringWriter = new StringWriter();

		try (JsonGenerator generator = factory.createGenerator(stringWriter)) {
			// Start writing the JSON object
			generator.writeStartObject();

			// Write the field "applicableFor"
			generator.writeStringField("applicableFor", "o");

			// Write the field "columnsHeaders" which is an array
			generator.writeFieldName("columnsHeaders");
			generator.writeStartArray(); // Start the array
			String[] columnsHeaders = { "HQ_ITEM_CODE", "MIH_ITEM_RACK", "MIH_REORDER_TYPE", "MIH_REORDER_FORMULA",
					"ITEM_MAX_STOCK", "ITEM_MIN_STOCK", "MIH_ITEM_MIN_DAYS", "MIH_ITEM_MAX_DAYS", "MIH_AVG_DAY_SALES",
					"MIH_ITEM_MIN_VAL", "MIH_ITEM_MAX_VAL", "REORDER_QTY", "HQ_NDAYS_NWEEKSALES",
					"HQ_PERC_NWEEK_SALES" };
			for (String header : columnsHeaders) {
				generator.writeString(header);
			}
			generator.writeEndArray(); // End the array

			// Write the "updatedItems" array which contains objects
			generator.writeFieldName("updatedItems");
			generator.writeStartArray(); // Start the array for updatedItems

			// Start first object inside updatedItems
			generator.writeStartObject();

			// Write individual fields
			generator.writeNumberField("GRIND_PER", 0);
			generator.writeNumberField("HQ_ITEM_CODE", 51);
			generator.writeStringField("HQ_MFR_CODE", "1N5");
			generator.writeNumberField("HQ_NDAYS_NWEEKSALES", 0);
			generator.writeNumberField("HQ_PERC_NWEEK_SALES", 0);
			generator.writeNumberField("IS_INTEGRATION", 0);
			generator.writeStringField("ITEM_INCLUSIVETAX", "Y");
			generator.writeNumberField("ITEM_ITEM_PER_UNIT", 0);
			generator.writeNumberField("ITEM_MAX_STOCK", 12);
			generator.writeNumberField("ITEM_MIN_STOCK", 2);
			generator.writeStringField("ITEM_NAME", "CHOCOLATE ITEM 148");
			generator.writeNumberField("ITEM_REPACK_CONVERTION", 0);
			generator.writeStringField("MAIN_DIST_CODE", "1N60000011");
			generator.writeStringField("MIH_ALLOWNEGSTOCK", "N");
			generator.writeStringField("MIH_ALLOWRATEEDIT", "N");
			generator.writeNumberField("MIH_ALLOW_CANCEL", 1);
			generator.writeNumberField("MIH_ALLOW_PRICE", 1);
			generator.writeStringField("MIH_ALLOW_WASTAGE", "Y");
			generator.writeNumberField("MIH_APPLIES_ONLINE", 1);
			generator.writeNumberField("MIH_AVG_DAY_SALES", 0);
			generator.writeNumberField("MIH_BATCH_SELECT", 0);
			generator.writeNumberField("MIH_BLOCK_UNIQUEBARCODE", 0);
			generator.writeNumberField("MIH_BUFFER_DAYS", 0);
			generator.writeNumberField("MIH_DISPLAY_ORDER", 0);
			generator.writeNumberField("MIH_DYNAMIC_COMBO", 0);
			generator.writeNumberField("MIH_EXTRACESS_PER_QTY", 0);
			generator.writeNumberField("MIH_GATE_KEEP_MARGIN_ON_MRP", 0);
			generator.writeNumberField("MIH_GST_PRODTYPE", 0);
			generator.writeNumberField("MIH_INDENT_EXPHRS", 0);
			generator.writeStringField("MIH_ISSCHEME", "N");
			generator.writeNumberField("MIH_ITEMDISC_TYPE", 1);
			generator.writeStringField("MIH_ITEM_BOX", "");
			generator.writeNumberField("MIH_ITEM_DISC", 0);
			generator.writeNumberField("MIH_ITEM_MAX_DAYS", 0);
			generator.writeNumberField("MIH_ITEM_MAX_VAL", 0);
			generator.writeNumberField("MIH_ITEM_MIN_DAYS", 0);
			generator.writeNumberField("MIH_ITEM_MIN_VAL", 0);
			generator.writeStringField("MIH_ITEM_RACK", "");
			generator.writeStringField("MIH_ITEM_SHELF", "");
			generator.writeNumberField("MIH_LEAD_TIME", 0);
			generator.writeStringField("MIH_LOOSE_SALE_ALLOWED", "Y");
			generator.writeNumberField("MIH_MAX_BILL_QTY", 0);
			generator.writeNumberField("MIH_MAX_ITEM_DISC_PERC", 0);
			generator.writeNumberField("MIH_MAX_RATE", 0);
			generator.writeNumberField("MIH_MAX_SALES_ORDER_QTY", 0);
			generator.writeNumberField("MIH_MINBILLQTY", 1);
			generator.writeNumberField("MIH_MIN_SALES_ORDER_QTY", 0);
			generator.writeNumberField("MIH_MIN_SALE_DAYS_REQ", 0);
			generator.writeNumberField("MIH_MIN_SHELF_LIFE", 0);
			generator.writeNumberField("MIH_MIN_SHELF_LIFE_PERC", 0);
			generator.writeNumberField("MIH_MRP", 0);
			generator.writeNumberField("MIH_NOT_VALIDATE_COST", 0);
			generator.writeNumberField("MIH_ONLINE_SPL_PRICE", 0);
			generator.writeStringField("MIH_PURCHASE", "YES");
			generator.writeNumberField("MIH_PUR_PRICE", 0);
			generator.writeNumberField("MIH_PUR_RATE", 0);
			generator.writeNumberField("MIH_QTYNOTEDITABLE", 0);
			generator.writeNumberField("MIH_REORDER_FORMULA", 6);
			generator.writeNumberField("MIH_REORDER_TYPE", 1);
			generator.writeNumberField("MIH_REPL_TIME", 0);
			generator.writeNumberField("MIH_RETURN_PERIOD", 30);
			generator.writeNumberField("MIH_RET_DAYS", 0);
			generator.writeStringField("MIH_SALES", "YES");
			generator.writeNumberField("MIH_SHELF_FIT", 0);
			generator.writeNumberField("MIH_SINGLE_SELLING", 0);
			generator.writeNumberField("MIH_SPL_RATE", 0);
			generator.writeNumberField("MIH_STO_NOTALLOW", 0);
			generator.writeNumberField("MIH_SYS_BATCH", 0);
			generator.writeStringField("MIH_TAX_TYPE", "GST");
			generator.writeNumberField("MIH_TOLE_LMT", 0);
			generator.writeNumberField("MIH_WARRANTY_MONTHS", 0);
			generator.writeStringField("OS_BLOCK_OUTLET_PUR", "N");
			generator.writeNumberField("PACKING_STAGE", 0);
			generator.writeNumberField("REORDER_QTY", 0);
			generator.writeStringField("SHELF_LIFE", "0");
			generator.writeStringField("TRADE_CONF", "R");
			generator.writeNumberField("WEIGHT_PER_UNIT", 0);
			generator.writeStringField("MIH_GST_UOM", "BAG");
			generator.writeNumberField("MIH_GST_CODE", 5001);
			generator.writeStringField("MIH_UOM_TYPE", "");
			generator.writeStringField("MIH_UOM_SUB", "");
			generator.writeNumberField("MIH_GST_SLAB", 0);
			generator.writeNumberField("PROD_CAT_ID", 4);
			generator.writeNumberField("HQ_PUR_TAX_CODE", 0);
			generator.writeNumberField("HQ_TAX_CODE", 0);
			generator.writeNumberField("DECIMAL_POINT", 0);
			generator.writeNumberField("MIH_TEMP_UOM", 0);
			generator.writeNumberField("MIH_LENGTH", 0);
			generator.writeNumberField("MIH_HEIGHT", 0);
			generator.writeNumberField("MIH_BREADTH", 0);
			generator.writeNumberField("MIH_DEFA_METER", 0);
			generator.writeNumberField("MIH_PURC_NET", 0);
			generator.writeNumberField("MIH_REMAIN_QTY", 0);
			generator.writeNumberField("MIH_PURCHASE_DISC_PERC", 0);
			generator.writeNumberField("MIH_ALLOW_CONVERSION", 0);
			generator.writeNumberField("MIH_VALIDMRP", 0);
			generator.writeNumberField("MIH_SLSRETURN", 0);
			generator.writeNumberField("MIH_EXCHANGE", 0);
			generator.writeNumberField("MIH_LOYALTY_ALLOWED", 0);
			generator.writeNumberField("MIH_SNO_REQUIRED", 0);
			generator.writeNumberField("MIH_SEND_WEIGHT", 0);
			generator.writeNumberField("MIH_ALLOW_COUPONTENDER", 0);
			generator.writeNumberField("MIH_PUR_CALC_GST_ON", 0);
			generator.writeNumberField("MIH_ALLOW_LESS_LCOST", 0);
			generator.writeNumberField("MIH_ADDON_PRICE", 0);
			generator.writeNumberField("MIH_SERVICEABLE", 0);
			generator.writeNumberField("MIH_ALLOW_ITEM_FREE", 0);
			generator.writeNumberField("MIH_WEIGHT_SALE_TYPE", 0);
			generator.writeNumberField("MIH_RATE_CONF", 0);
			generator.writeNumberField("MIH_BARCODE_APPLY", 0);
			generator.writeNumberField("MIH_BARCODE_PRINT", 0);
			generator.writeNumberField("MIH_GATE_KEEP_MARGIN", 0);
			generator.writeNumberField("MIH_POEXCESS_PERC", 0);
			generator.writeNumberField("MIH_SOEXCESS_PERC", 0);
			generator.writeNumberField("MIH_INDENT_TYPE", 0);
			generator.writeNumberField("MIH_DELIVERY_TYPE", 0);
			generator.writeNumberField("MIH_REORDER_TYPE_NEW", 0);
			generator.writeNumberField("MIH_BUFFER_DAYS_NEW", 0);
			generator.writeNumberField("MIH_REORDER_FORMULA_NEW", 0);
			generator.writeStringField("MIH_ALLOW_SPOIL", "Y");
			generator.writeNumberField("COMMODITY_CODE", 0);
			// Continue writing other fields...

			// End the object inside updatedItems
			generator.writeEndObject();

			// End the updatedItems array
			generator.writeEndArray();

			// Write the "outletId" field
			generator.writeNumberField("outletId", 0);

			// End the main object
			generator.writeEndObject();

			// Flush the generator to ensure everything is written to the StringWriter
			generator.flush();

			// Convert the StringWriter content to a string
			requestPayload = stringWriter.toString();

			// Print the generated JSON string
			System.out.println("Generated JSON as String:");
			System.out.println(requestPayload);
			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("itemmaster/bulkupdate/updateitems");

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void customSerializationJSONConstruction() throws JsonProcessingException {
		mapper = new ObjectMapper();
		mapper.setFilterProvider(getCustomFilterProvider());

		// Create a list of Crate objects
		List<Crate> crates = new ArrayList<>();
		crates.add(new Crate(10001, "Test", ""));
		crates.add(new Crate(10002, "Model", ""));
		crates.add(new Crate(0, "RESTRAUNT", ""));

		// Serialize the list
		requestPayload = mapper.writeValueAsString(crates);
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("cratemanagement/savecrates");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	private FilterProvider getCustomFilterProvider() {
		PropertyFilter customFilter = new SimpleBeanPropertyFilter() {
			@Override
			public void serializeAsField(Object obj, JsonGenerator generator, SerializerProvider provider,
					PropertyWriter writer) throws Exception {
				if (obj instanceof Crate) {
					Crate crate = (Crate) obj;
					// Condition to serialize only the desired crate
					if (crate.getCrateId() == 0 && "RESTRAUNT".equals(crate.getCrateName())) {
						writer.serializeAsField(obj, generator, provider); // Serialize fields of matching crate
					} else {
						// Omit fields for crates that don't match the criteria
						writer.serializeAsOmittedField(obj, generator, provider);
					}
				}
			}

			@Override
			protected boolean include(PropertyWriter writer) {
				return true; // Include all fields for the matching object
			}
		};

		// Create and return a filter provider
		return new SimpleFilterProvider().addFilter("CrateFilter", customFilter);
	}

	@Test
	public void enumSerialDeserial() {

		mapper = new ObjectMapper();

		// Example JSON string
		String jsonString = "{\n" + "    \"productType\": \"1\",\n" + "    \"type\": \"S\",\n"
				+ "    \"base\": \"0\",\n" + "    \"groupCode\": \"\",\n" + "    \"bulkType\": \"\",\n"
				+ "    \"bulkCode\": \"\",\n" + "    \"bulkSp\": \"\",\n" + "    \"spBasedOn\": \"0\",\n"
				+ "    \"applyFor\": \"0\",\n" + "    \"refOutlet\": \"\",\n" + "    \"refArea\": \"\",\n"
				+ "    \"catCode\": \"\",\n" + "    \"catValueCode\": \"\",\n" + "    \"itemCode\": \"98\",\n"
				+ "    \"isChildItems\": \"true\",\n" + "    \"hstock\": \"true\",\n" + "    \"catName\": \"\"\n" + "}";

		try {
			// Deserialize
			ProductCsData product = mapper.readValue(jsonString, ProductCsData.class);
			System.out.println("Deserialized Product: " + product);

			// Serialize
			requestPayload = mapper.writeValueAsString(product);
			System.out.println("Serialized JSON: " + requestPayload);
			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

			mapper = new ObjectMapper();
			JsonNode rootNode = mapper.readTree(responseBody);

			// Step 2: Extract and validate fields from the JSON using JSON Path

			// Validate status and message
			String status = rootNode.path("status").asText();
			String message = rootNode.path("message").asText();
			assertEquals("success", status, "Expected status to be 'success'");
			assertEquals("Change Selling Data Fetched successfully", message, "Expected message to match");

			// Step 3: Navigate through the nested structure to extract specific fields from
			// the 'data' node
			JsonNode dataNode = rootNode.path("data");
			String outlets = dataNode.path("outlets").asText();
			boolean allowLessSp = dataNode.path("allowLessSp").asBoolean();

			// Validate data fields
			assertEquals("102,101", outlets, "Expected outlets to be '102,101'");
			assertFalse(allowLessSp, "Expected allowLessSp to be false");

			// Step 4: Extract the first item in the 'csListItem' array and validate its
			// fields
			JsonNode csListItemNode = dataNode.path("csListItem").get(0);

			String itemCode = csListItemNode.path("itemCode").asText();
			String itemName = csListItemNode.path("itemName").asText();
			String oldMRP = csListItemNode.path("oldMRP").asText();
			String newMRP = csListItemNode.path("newMRP").asText();
			String oldSP = csListItemNode.path("oldSP").asText();
			String newSP = csListItemNode.path("newSP").asText();
			String compId = csListItemNode.path("compId").asText();
			String purchasePrice = csListItemNode.path("purchasePrice").asText();
			String batchNum = csListItemNode.path("batchNum").asText();
			String eanCode = csListItemNode.path("eanCode").asText();
			String newMinSP = csListItemNode.path("newMinSP").asText();
			String newMinSPCC = csListItemNode.path("newMinSPCC").asText();
			String additionalAmt = csListItemNode.path("additionalAmt").asText();
			String changeId = csListItemNode.path("changeId").asText();
			double subValueMRP = csListItemNode.path("subValueMRP").asDouble();
			double subValueSP = csListItemNode.path("subValueSP").asDouble();

			// Validate all fields in csListItem
			assertEquals("98", itemCode, "Expected itemCode to be '98'");
			assertEquals("APR16", itemName, "Expected itemName to be 'APR16'");
			assertEquals("345", oldMRP, "Expected oldMRP to be '345'");
			assertEquals("345", newMRP, "Expected newMRP to be '345'");
			assertEquals("343", oldSP, "Expected oldSP to be '343'");
			assertEquals("0.0", newSP, "Expected newSP to be '0.0'");
			assertEquals("", compId, "Expected compId to be empty");
			assertEquals("100", purchasePrice, "Expected purchasePrice to be '100'");
			assertEquals("NA", batchNum, "Expected batchNum to be 'NA'");
			assertEquals("", eanCode, "Expected eanCode to be empty");
			assertEquals("0", newMinSP, "Expected newMinSP to be '0'");
			assertEquals("0", newMinSPCC, "Expected newMinSPCC to be '0'");
			assertEquals("", additionalAmt, "Expected additionalAmt to be empty");
			assertEquals("0", changeId, "Expected changeId to be '0'");
			assertEquals(0.0, subValueMRP, "Expected subValueMRP to be 0.0");
			assertEquals(0.0, subValueSP, "Expected subValueSP to be 0.0");

			// Validate 'parentItemList' is an empty array
			assertTrue(dataNode.path("parentItemList").isArray(), "'parentItemList' should be an array");
			assertEquals(0, dataNode.path("parentItemList").size(), "'parentItemList' should be an empty array");

			System.out.println("All an Assertions validations is completed");
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void customeDateSerialization() throws JsonProcessingException, ParseException {
		mapper = new ObjectMapper();

		// Sample PurchaseOrder object
		PurchaseOrderModel purchaseOrder = new PurchaseOrderModel();
		purchaseOrder.setButtonCaption("Save and Send");
		purchaseOrder.setTargetOutletId(101);
		purchaseOrder.setShipToOutletId(101);
		purchaseOrder.setLocationId("1");

		// Setting dates with custom formats
		purchaseOrder.setExpiryDate(new SimpleDateFormat("yyyy-MM-dd").parse("2572-05-14"));
		purchaseOrder.setPoDate(new SimpleDateFormat("dd/MM/yyyy").parse("13/10/2024"));
		purchaseOrder.setDeliveryDate(new SimpleDateFormat("yyyy-MM-dd").parse("2024-10-13"));

		purchaseOrder.setSupplierId("1N60000011");
		purchaseOrder.setPoRemarks("Testing-123");
		purchaseOrder.setPoType("All");
		purchaseOrder.setCategoryId(0);
		purchaseOrder.setFreightCharge(0);
		purchaseOrder.setCashDiscPerc("0");
		purchaseOrder.setCashDiscAmount(0);
		purchaseOrder.setCessAmount(0);
		purchaseOrder.setCessPerc(0);
		purchaseOrder.setEdCessAmount(0);
		purchaseOrder.setEdCessPerc(0);
		purchaseOrder.setAddiEdCessAmount(0);
		purchaseOrder.setAddiEdCessPerc(0);
		purchaseOrder.setExciseDutyAmount(0);
		purchaseOrder.setExciseDutyPerc(0);
		purchaseOrder.setPackAmount(0);
		purchaseOrder.setExtraCessAmount(0);
		purchaseOrder.setPoNo("");
		purchaseOrder.setPoAmount(400);

		// Sample ItemDetails
		ItemDetailsModel itemDetails = new ItemDetailsModel();
		itemDetails.setCp_id(0);
		itemDetails.setItemCode(51);
		itemDetails.setCostPrice(40);
		itemDetails.setUomQty(10);
		itemDetails.setUomType("Unit");
		itemDetails.setConvFactor(1);
		itemDetails.setPurchaseDiscPerc(0);
		itemDetails.setPurchaseDiscAmount(0);
		itemDetails.setSellingPrice(50);
		itemDetails.setMrp(60);
		itemDetails.setFreeQty(0);
		itemDetails.setTax(0);
		itemDetails.setTaxAmount(0);
		itemDetails.setAmount(400);
		itemDetails.setSurchargePerc(0);
		itemDetails.setSurchargeAmount(0);
		itemDetails.setAdditionalTaxPerc(0);
		itemDetails.setAdditionalTaxAmount(0);
		itemDetails.setCessPerc(0);
		itemDetails.setCessAmount(0);
		itemDetails.setEdCessPerc(0);
		itemDetails.setEdCessAmount(0);
		itemDetails.setAddiEdCessPerc(0);
		itemDetails.setAddiEdCessAmount(0);
		itemDetails.setExtraCessAmount(0);
		itemDetails.setExciseDutyPerc(0);
		itemDetails.setExciseDutyAmount(0);
		itemDetails.setPackAmount(0);
		itemDetails.setFormulaId(0);
		itemDetails.setCombinationId("COMBID");
		itemDetails.setSaletaxPerc(0);
		itemDetails.setCpFreightCharge(0);
		itemDetails.setOrderQty(10);
		itemDetails.setCashDiscAmount(0);
		itemDetails.setMargin(0);
		itemDetails.setNetOrderRate(400);
		itemDetails.setGstTaxCode(0);

		// Add ItemDetails to PurchaseOrder
		purchaseOrder.setItemDetails(List.of(itemDetails));
		purchaseOrder.setStoreAllocation(List.of());

		// Serialize to JSON
		requestPayload = mapper.writeValueAsString(purchaseOrder);
		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchase/raisePO");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		PurchaseOrderResponse deserializedPurchaseOrder = mapper.readValue(responseBody, PurchaseOrderResponse.class);

		List<ItemDetailsModelResponse> deserializedItemDetails = deserializedPurchaseOrder.getItemDetails();
		for (ItemDetailsModelResponse item : deserializedItemDetails) {
			System.out.println("Item Code: " + item.getItemCode());
			System.out.println("Cost Price: " + item.getCostPrice());
			System.out.println("UOM Qty: " + item.getUomQty());
			System.out.println("UOM Type: " + item.getUomType());

		}

	}

	@Test
	public void jacksonTypeConversion() throws JsonMappingException, JsonProcessingException {
		mapper = new ObjectMapper();

		// Create a ProductModel instance
		ProductData product = new ProductData();
		product.setProductType("1");
		product.setType("S");
		product.setBase("0");
		product.setGroupCode("");
		product.setBulkType("");
		product.setBulkCode("");
		product.setBulkSp("");
		product.setSpBasedOn("0");
		product.setApplyFor("0");
		product.setRefOutlet("");
		product.setRefArea("");
		product.setCatCode("");
		product.setCatValueCode("");
		product.setItemCode("98");
		product.setChildItems(true); // Serialized as true
		product.setHstock(true); // Serialized as false
		product.setCatName("");

		// Serialize the object to JSON
		requestPayload = mapper.writeValueAsString(product);
		System.out.println("Serialized JSON: " + requestPayload);

		// Deserialize the JSON string back to a ProductModel object
		String jsonInput = "{\"productType\":\"1\",\"type\":\"S\",\"base\":\"0\",\"groupCode\":\"\",\"bulkType\":\"\",\"bulkCode\":\"\",\"bulkSp\":\"\",\"spBasedOn\":\"0\",\"applyFor\":\"0\",\"refOutlet\":\"\",\"refArea\":\"\",\"catCode\":\"\",\"catValueCode\":\"\",\"itemCode\":\"98\",\"isChildItems\":0,\"hstock\":0,\"catName\":\"\"}";

		ProductData deserializedProduct = mapper.readValue(jsonInput, ProductData.class);
		System.out.println(deserializedProduct);
		System.out.println("Deserialized isChildItems: " + deserializedProduct.isChildItems()); // Should print true
		System.out.println("Deserialized hstock: " + deserializedProduct.isHstock());

		System.out.println(requestPayload);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/priceupdate/get/cs-items");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void gsonSerial() {
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\requestdata.json";

		// 1. Create product details object
		ProductDetails productDetails = new ProductDetails();
		productDetails.setDistCode("1N60000011");
		productDetails.setProductType("1");
		productDetails.setItemCode(null); // Null field
		productDetails.setIsUomWise(0);

		// 2. Serialize the product details object to JSON
		Gson gson = new GsonBuilder().serializeNulls().create();
		requestPayload = gson.toJson(productDetails);
		System.out.println("Serialized JSON Request Payload: " + requestPayload);

		// 3. Send API request using RestAssured and capture the response
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()) // Assuming getAuthCookieID() is implemented elsewhere
				.body(requestPayload).post("trans/supplier-price-master/items");

		// 4. Print the response status code and body
		System.out.println("Response Status Code: " + response.getStatusCode());
		String responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// 5. Write the response body to a file
		try (FileWriter writer = new FileWriter(filePath)) {
			writer.write(responseBody);
			System.out.println("Data written to file successfully.");
		} catch (IOException e) {
			System.err.println("Error writing to file: " + e.getMessage());
		}

		// 6. Read the content of the file and print it
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			System.out.println("Reading data from file:");
			while ((line = br.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.err.println("Error reading from file: " + e.getMessage());
		}
	}

	@Test
	public void JsonPayloadGenerator() throws IOException {

		try {
			// Step 1: Create a StringWriter to hold the JSON output
			StringWriter writer = new StringWriter();
			JsonFactory factory = new JsonFactory();
			JsonGenerator generator = factory.createGenerator(writer);

			// Step 2: Start writing the JSON object
			generator.writeStartObject();

			// Write "distCode" field
			generator.writeStringField("distCode", "1N60000011");

			// Write the "itemModelList" array
			generator.writeArrayFieldStart("itemModelList");

			// Start the first item in the array
			generator.writeStartObject();
			generator.writeStringField("supplierName", "AAKASH KUMAR");
			generator.writeNumberField("hqItemCode", 51);
			generator.writeNumberField("cat1", 0);
			generator.writeNumberField("cat2", 0);
			generator.writeNumberField("cat3", 0);
			generator.writeNumberField("cat4", 0);
			generator.writeNumberField("cat5", 0);
			generator.writeNumberField("cat6", 0);
			generator.writeNumberField("cat7", 0);
			generator.writeNumberField("cat8", 0);
			generator.writeNumberField("cat9", 0);
			generator.writeNumberField("cat10", 0);
			generator.writeStringField("matrixCatDisplayName",
					"<b>PRODUCT TYPE :</b> SOAP<br><b>CAT5H :</b> ZY<br><b>SYST ATTRI :</b> ATTI<br><b>AID7 :</b> AKILAN<br><b>AID8DUPL :</b> VEG CATEGORY");
			generator.writeStringField("matrixCatFilterValue",
					"PRODUCT TYPE : SOAPCAT5H : ZYSYST ATTRI : ATTIAID7 : AKILANAID8DUPL : VEG CATEGORY");
			generator.writeStringField("itemName", "CHOCOLATE ITEM 148");
			generator.writeNumberField("costPrice", 10);
			generator.writeNumberField("sellingPrice", 10);
			generator.writeNumberField("mrp", 20);
			generator.writeNumberField("margin", 0);
			generator.writeNumberField("discPer", 0);
			generator.writeStringField("validFrom", "14/10/2024");
			generator.writeStringField("validTo", "13/11/2024");
			generator.writeNumberField("productionCost", 0);
			generator.writeNumberField("packingCost", 0);
			generator.writeStringField("uom", " ");
			generator.writeNumberField("oldCostPrice", 0);
			generator.writeNumberField("oldSellingPrice", 0);
			generator.writeNumberField("oldMrp", 0);
			generator.writeNumberField("validMrp", 1);

			// End the object (the item in the array)
			generator.writeEndObject();

			// End the "itemModelList" array
			generator.writeEndArray();

			// End the JSON object
			generator.writeEndObject();

			// Step 3: Close the generator and write output
			generator.close();

			// Step 4: Convert the JSON string to a JsonNode for further usage
			mapper = new ObjectMapper();

			JsonNode rootNode = mapper.readTree(writer.toString());
			System.out.println("The STRING WRITER OUTPUT : " + writer);

			// Print the generated JSON
			requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);

		} catch (IOException e) {
			e.printStackTrace();
		}

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()) // Assuming getAuthCookieID() is implemented elsewhere
				.body(requestPayload).post("trans/supplier-price-master/save");

		// 4. Print the response status code and body
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		try {
			Gson gson = new Gson();
			ResponsePayload response = gson.fromJson(responseBody, ResponsePayload.class);

			// Fetch values using getter methods
			System.out.println("Status: " + response.getStatus());
			System.out.println("Message: " + response.getMessage());
			System.out.println("Data: " + response.getData());
		} catch (Exception e) {
			e.printStackTrace();
		}

		String expectedContent = Files.readString(Paths.get(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\expectedresponse.json"));
		System.out.println(expectedContent); // Print the entire file content

		// Parse JSON strings into JsonNode objects
		JsonNode node1 = mapper.readTree(responseBody);
		JsonNode node2 = mapper.readTree(expectedContent);

		// Compare JSONs
		boolean areEqual1And2 = node1.equals(node2);

		System.out.println("JSON 1 and JSON 2 are equal: " + areEqual1And2); // true
		compareJson(node1.toPrettyString(), node2.toPrettyString());

	}

	public void compareJson(String json1, String json2) {

		try {
			// Parse both JSON strings into JsonNode
			JsonNode node1 = mapper.readTree(json1);
			JsonNode node2 = mapper.readTree(json2);

			// Check if both JSONs are identical
			if (node1.equals(node2)) {
				System.out.println("JSON objects are identical.");
			} else {
				System.out.println("JSON objects are different:");
				// Call comparison method for both JSONs
				compareNodes(node1, node2, "");
			}
		} catch (IOException e) {
			System.err.println("Error parsing JSON: " + e.getMessage());
		}
	}

	private void compareNodes(JsonNode node1, JsonNode node2, String currentKey) {
		// System.out.println("The Key is : " + currentKey);
		// Handle JSON objects
		if (node1.isObject()) {
			compareJsonObjects(node1, node2, currentKey);
		}
		// Handle JSON arrays
		else if (node1.isArray()) {
			compareJsonArrays(node1, node2, currentKey);
		}
		// Handle primitive values
		else {
			printDifference(currentKey, node1, node2);
		}
	}

	private void compareJsonObjects(JsonNode node1, JsonNode node2, String parentKey) {
		// Iterate through the fields in the first JSON object (node1)
		Iterator<String> fieldNames = node1.fieldNames();
		while (fieldNames.hasNext()) {
			String fieldName = fieldNames.next();
			String fullKey = parentKey.isEmpty() ? fieldName : parentKey + "." + fieldName;

			JsonNode childNode1 = node1.get(fieldName);
			// System.out.println(childNode1);
			JsonNode childNode2 = node2.get(fieldName);
			// System.out.println(childNode2);

			// Check if field is missing in node2
			if (childNode2 == null) { //
				System.out.println("Missing field in JSON 2: " + fullKey);
			} else {
				// Recursively compare child nodes
				compareNodes(childNode1, childNode2, fullKey);
			}
		}

		// Check for any extra fields in node2 that are not in node1
		fieldNames = node2.fieldNames();
		while (fieldNames.hasNext()) {
			String fieldName = fieldNames.next();
			// System.out.println("Node 2 Elements : " + fieldName);
			// System.out.println("The node val is :" + node1.get(fieldName));
			if (node1.get(fieldName) == null) {
				String fullKey = parentKey.isEmpty() ? fieldName : parentKey + "." + fieldName;
				System.out.println("Extra field in JSON 2: " + fullKey);
			}
		}
	}

	private void compareJsonArrays(JsonNode node1, JsonNode node2, String parentKey) {
		for (int i = 0; i < node1.size(); i++) {
			String fullKey = parentKey + "[" + i + "]";
			System.out.println("The parent key is : " + fullKey);
			if (i >= node2.size()) { // 1>=1
				System.out.println("Missing array element in JSON 2 at index: " + fullKey);
				break;
			}
			// Recursively compare array elements
			compareNodes(node1.get(i), node2.get(i), fullKey);
		}
		for (int i = node1.size(); i < node2.size(); i++) {
			System.out.println("Extra array element in JSON 2 at array: " + parentKey + " index: " + i);
		}
	}

	private void printDifference(String currentKey, JsonNode node1, JsonNode node2) {
		// If two leaf nodes differ, print their values and key
		if (!node1.equals(node2)) { //
			System.out.println("Difference found at: " + currentKey + " Value in JSON 1: " + node1
					+ ", Value in JSON 2: " + node2);
		}
	}

	@Test
	public void requestSpecAndValidateResMethod() throws JsonProcessingException {
		RestAssured.registerParser("text/plain", Parser.JSON);

		ProductModelData product = new ProductModelData("1", "S", "0", "", "", "0", "0", "", "", "", "", "98", true,
				true, "");

		// Serialize to JSON
		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		System.out.println("Serialized JSON: ");
		System.out.println(requestPayload);

		RequestSpecification request = RestAssured.given().header("Cookie", getAuthCookieID())
				.basePath("trans/priceupdate/get/cs-items")
				// Set base URI
				.contentType(ContentType.JSON) // Set content type to JSON
				.body(requestPayload); // Attach JSON payload

		// Send POST request and capture the response
		response = request.post();

		// Print the response as a string
		System.out.println("Response: " + response.asString());

		// Get Validatable response to perform validations
		ValidatableResponse validatableResponse = response.then();

		// Validate response status code is 200
		validatableResponse.statusCode(200);

		validatableResponse.body("status", Matchers.equalTo("success"));

		// 2. Validate 'message' field
		validatableResponse.body("message", Matchers.equalTo("Change Selling Data Fetched successfully"));

		// 3. Validate 'data.outlets' field
		validatableResponse.body("data.outlets", Matchers.equalTo("102,101"));

		// Validate 'csListItem' array fields
		validatableResponse.body("data.csListItem[0].itemCode", Matchers.equalTo("98"));
		validatableResponse.body("data.csListItem[0].itemName", Matchers.equalTo("APR16"));
		validatableResponse.body("data.csListItem[0].oldMRP", Matchers.equalTo("345"));
		validatableResponse.body("data.csListItem[0].newMRP", Matchers.equalTo("345"));
		validatableResponse.body("data.csListItem[0].oldSP", Matchers.equalTo("343"));
		validatableResponse.body("data.csListItem[0].newSP", Matchers.equalTo("0.0"));
		validatableResponse.body("data.csListItem[0].compId", Matchers.equalTo(""));
		validatableResponse.body("data.csListItem[0].purchasePrice", Matchers.equalTo("100"));
		validatableResponse.body("data.csListItem[0].batchNum", Matchers.equalTo("NA"));
		validatableResponse.body("data.csListItem[0].eanCode", Matchers.equalTo(""));
		validatableResponse.body("data.csListItem[0].newMinSP", Matchers.equalTo("0"));
		validatableResponse.body("data.csListItem[0].newMinSPCC", Matchers.equalTo("0"));
		validatableResponse.body("data.csListItem[0].additionalAmt", Matchers.equalTo(""));
		validatableResponse.body("data.csListItem[0].changeId", Matchers.equalTo("0"));
		validatableResponse.body("data.csListItem[0].subValueMRP", Matchers.equalTo(0.0F));
		validatableResponse.body("data.csListItem[0].subValueSP", Matchers.equalTo(0.0F));

		// Validate 'parentItemList' field (empty array)
		validatableResponse.body("data.parentItemList", Matchers.empty());

		// Validate 'allowLessSp' field
		validatableResponse.body("data.allowLessSp", Matchers.is(false));

		// Printing the full response for reference
		System.out.println(response.asString());

	}

	@Test
	public void WriteResponseInTextFile() throws JsonProcessingException {
		RestAssured.registerParser("text/plain", Parser.JSON);

		ProductModelData product = new ProductModelData("1", "S", "0", "", "", "0", "0", "", "", "", "", "98", true,
				true, "");

		// Serialize to JSON
		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		RequestSpecification request = RestAssured.given();
		request.header("Cookie", getAuthCookieID());
		// Setting content type to specify format in which request payload will be sent.
		request.contentType(ContentType.JSON);
		request.basePath("trans/priceupdate/get/cs-items");
		request.body(requestPayload);

		// Call POST method and get the response
		response = request.post();

		try {
			// Write response as string
			writeResponseToFile(response.asString().getBytes(),
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\targetFileForString.json");

			// Write response as input stream
			try (InputStream responseAsInputStream = response.asInputStream()) {
				byte[] responseAsInputStreamByte = new byte[responseAsInputStream.available()];
				responseAsInputStream.read(responseAsInputStreamByte);
				writeResponseToFile(responseAsInputStreamByte, "src/main/resources/targetFileForInputStream.json");
			}

			// Write response as byte array
			writeResponseToFile(response.asByteArray(),
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\targetFileForByteArray.json");

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// Helper method to write byte data to file
	private static void writeResponseToFile(byte[] data, String filePath) throws IOException {
		File targetFile = new File(filePath);
		Files.write(targetFile.toPath(), data);
		System.out.println("Response written to file: " + filePath);
	}

	@Test
	public void ResponseSpecificationTest() throws JsonProcessingException {

		RestAssured.registerParser("text/plain", Parser.JSON);
		ResponseSpecification responseSpec = new ResponseSpecBuilder().expectStatusCode(200)
				.expectContentType(ContentType.TEXT).expectResponseTime(Matchers.lessThan(5000L))
				.expectStatusLine("HTTP/1.1 200 ").build();

		ProductModelData product = new ProductModelData("1", "S", "0", "", "", "0", "0", "", "", "", "", "98", true,
				true, "");

		// Serialize to JSON
		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(product);
		RestAssured.given().log().all().header("Content-Type", "application/json").header("Cookie", getAuthCookieID()) // Assuming

				.body(requestPayload).when().post("trans/priceupdate/get/cs-items").then().spec(responseSpec)
				.body("status", Matchers.equalTo("success"))
				.body("message", Matchers.equalTo("Change Selling Data Fetched successfully"))
				.body("data.outlets", Matchers.equalTo("102,101")).body("data.csListItem", Matchers.hasSize(1)) // Validate

				.body("data.csListItem[0].itemCode", Matchers.equalTo("98"))
				.body("data.csListItem[0].itemName", Matchers.equalTo("APR16"))
				.body("data.csListItem[0].oldMRP", Matchers.equalTo("345"))
				.body("data.csListItem[0].newMRP", Matchers.equalTo("345"))
				.body("data.csListItem[0].oldSP", Matchers.equalTo("343"))
				.body("data.csListItem[0].newSP", Matchers.equalTo("0.0"))
				.body("data.csListItem[0].purchasePrice", Matchers.equalTo("100"))
				.body("data.csListItem[0].batchNum", Matchers.equalTo("NA"))
				.body("data.csListItem[0].subValueMRP", Matchers.equalTo(0.0f)) // Use float for floating-point
				// comparison
				.body("data.csListItem[0].subValueSP", Matchers.equalTo(0.0f))
				.body("data.allowLessSp", Matchers.equalTo(false));

	}

	@Test
	public void getAPISerialization() throws UnsupportedEncodingException {
		ItemDetailsQueryParams params = new ItemDetailsQueryParams("", "", "", "");

		// Construct the URL with serialized query parameters
		// String basepath = "trans/supplier-price-master/getItemDetails";
		String queryParams = String.format("aid=%s&listId=%s&distCode=%s&mfrCode=%s",
				URLEncoder.encode(params.getAid(), "UTF-8"), URLEncoder.encode(params.getListId(), "UTF-8"),
				URLEncoder.encode(params.getDistCode(), "UTF-8"), URLEncoder.encode(params.getMfrCode(), "UTF-8"));

		// Full URL
		// String fullUrl = basepath + "?" + queryParams;

		// Print the final URL
		// System.out.println("Constructed URL: " + fullUrl);
		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json") // Optional
				// header
				.when().get("trans/supplier-price-master/getItemDetails" + "?" + queryParams) // Perform the GET request
				.then().statusCode(200) // Assert the status code
				.contentType("application/json") // Assert the content type
				.extract().response(); // Extract the response

		// Print the response body
		System.out.println("Response Body: " + response.getBody().asString());
		response.then().body("status", equalTo("success")).body("message", equalTo("success"))
				.body("data", notNullValue()).body("data", isA(java.util.List.class))
				.body("data", hasSize(greaterThan(0)));

		// Validate specific fields of the first item in the data array
		response.then().body("data[0].itemCode", isA(Integer.class)).body("data[0].itemName", is(notNullValue()));

		// Validate the itemCode of the last item in the data array
		response.then().body("data[-1].itemCode", greaterThan(0));

		// Assert specific itemCodes and itemNames
		response.then().body("data.itemCode", hasItems(93, 991794, 98)).body("data.itemName",
				hasItems("APPLE-0987", "APR16"));

	}

	@Test
	public void fetchQueryParamBySerialization() throws UnsupportedEncodingException {
		RestAssured.registerParser("text/plain", Parser.JSON);

		ItemInfoQueryParams params = new ItemInfoQueryParams("%27S%27", "", "null", "null", "%271%27");

		String queryParams = String.format("spType=%s&itemName=%s&outlet=%s&area=%s&isItemCodeSearch=%s",
				URLDecoder.decode(params.getSpType(), StandardCharsets.UTF_8.toString()),
				URLEncoder.encode(params.getItemName(), "UTF-8"), URLEncoder.encode(params.getOutlet(), "UTF-8"),
				URLEncoder.encode(params.getArea(), "UTF-8"),
				URLDecoder.decode(params.getIsItemCodeSearch(), StandardCharsets.UTF_8.toString()));

		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json") // Optional
				// header
				.when().get("trans/priceupdate/get/item-info" + "?" + queryParams) // Perform the GET request
				.then().statusCode(200) // Assert the status code
				.contentType("text/plain").body("message", equalTo("RPOS6")).body("data.size()", equalTo(48)) // Assert
				// the
				// size
				// of
				// the
				// data
				// array
				.body("data[0].id", equalTo(991794)) // Assert the id of the first item
				.body("data[0].text", equalTo("APPLE-0987")) // Assert the text of the first item
				.body("data[1].id", equalTo(98)) // Assert the id of the second item
				.body("data[1].text", equalTo("APR16")) // Assert the text of the second item
				.body("data[2].id", equalTo(99)) // Continue for other items as needed
				.body("data[3].text", equalTo("BASIC COST TESTING BULKINSERT")) // Assert the content type
				.extract().response(); // Extract the response
		String contentType = response.getContentType();
		System.out.println("Content-Type: " + contentType);
		System.out.println("Response Body: " + response.getBody().asString());

	}

	@Test
	public void getRequestSerialDeserial() throws JsonMappingException, JsonProcessingException {

		OfferPromotionQueryParams params = new OfferPromotionQueryParams(120);

		String queryParams = String.format("offerId=%d", params.getOfferId());

		// Perform the GET request and deserialize the response
		mapper = new ObjectMapper();

		Response response = RestAssured.given().header("Cookie", getAuthCookieID()).when()
				.get("offer/promotion?" + queryParams) // Perform the GET request
				.then().statusCode(200) // Assert the status code
				.extract().response(); // Extract the response

		// Deserialize response to POJO
		OfferPromotionResponse offerResponse = mapper.readValue(response.getBody().asString(),
				OfferPromotionResponse.class);

		// Fetching data from all fields using getter methods
		System.out.println("Status: " + offerResponse.getStatus());
		System.out.println("Message: " + offerResponse.getMessage());

		OfferData data = offerResponse.getData();

		System.out.println("Family ID: " + data.getFamilyId());
		System.out.println("Family Name: " + data.getFamilyName());
		System.out.println("Offer Name: " + data.getOfferName());
		System.out.println("Offer ID: " + data.getOfferId());
		System.out.println("Family Description: " + data.getFamilyDesc());
		System.out.println("Apply Claim: " + data.getApplyClaim());
		System.out.println("Family Type: " + data.getFamilyType());
		System.out.println("Family On: " + data.getFamilyOn());
		System.out.println("Apply Span: " + data.getApplySpan());
		System.out.println("Product Pack Type: " + data.getProductPackType());
		System.out.println("Offer Pack Type: " + data.getOfferPackType());
		System.out.println("Item UOM Wise Offer: " + data.getItemUomWiseOffer());
		System.out.println("Offer On Each Item: " + data.getOfferOnEachItem());
		System.out.println("Offer On MRP: " + data.getOfferOnMrp());
		System.out.println("Batch Wise Offer: " + data.getBatchWiseOffer());
		System.out.println("Block Sales Return: " + data.getBlockSalesReturn());
		System.out.println("Allow Max Quantity: " + data.getAllowMaxQuantity());
		System.out.println("Vertical Name: " + data.getVerticalName());
		System.out.println("Child Offer Name: " + data.getChildOfferName());
		System.out.println("Parent Offer Name: " + data.getParentOfferName());
		System.out.println("Scheme Type: " + data.getSchemeType());
		System.out.println("Offer Nature: " + data.getOfferNature());
		System.out.println("Offer Value: " + data.getOfferValue());
		System.out.println("SMS Description: " + data.getSmsDesc());
		System.out.println("Offer Type ID: " + data.getOfferTypeId());
		System.out.println("Parent Offer ID: " + data.getParentOfferId());
		System.out.println("Is Parent: " + data.getIsParent());
		System.out.println("Outlet ID: " + data.getOutletId());

	}

	@Test
	public void JsonGenerationUsingJsonObjectBuilderJsonArrayBuilder() {

		JsonArrayBuilder happyDayDetails = Json.createArrayBuilder()
				.add(Json.createObjectBuilder().add("dayNumber", 1).add("dayName", "Sunday").add("dayStatus", 0))
				.add(Json.createObjectBuilder().add("dayNumber", 2).add("dayName", "Monday").add("dayStatus", 0))
				.add(Json.createObjectBuilder().add("dayNumber", 3).add("dayName", "Tuesday").add("dayStatus", 0))
				.add(Json.createObjectBuilder().add("dayNumber", 4).add("dayName", "Wednesday").add("dayStatus", 0))
				.add(Json.createObjectBuilder().add("dayNumber", 5).add("dayName", "Thursday").add("dayStatus", 0))
				.add(Json.createObjectBuilder().add("dayNumber", 6).add("dayName", "Friday").add("dayStatus", 0))
				.add(Json.createObjectBuilder().add("dayNumber", 7).add("dayName", "Saturday").add("dayStatus", 0));

		// Happy Hour Details Array
		JsonArrayBuilder happyHourDetails = Json.createArrayBuilder().add(Json.createObjectBuilder()
				.add("happyHourFrom", "00:00").add("happyHourTo", "00:00").add("uniqueIndex", 0));

		// Customer Type Details Array
		JsonArrayBuilder customerTypeDetails = Json.createArrayBuilder()
				.add(Json.createObjectBuilder().add("customerTypeId", 0).add("isApplicable", 0).add("customerTypeName",
						"DEFAULT"))
				.add(Json.createObjectBuilder().add("customerTypeId", 1).add("isApplicable", 0).add("customerTypeName",
						"Normal"))
				.add(Json.createObjectBuilder().add("customerTypeId", 3).add("isApplicable", 0).add("customerTypeName",
						"AAA"))
				.add(Json.createObjectBuilder().add("customerTypeId", 8).add("isApplicable", 0).add("customerTypeName",
						"CUST TYPE RE"));

		// Every N Bill Details Array
		JsonArrayBuilder everyNBillDetails = Json.createArrayBuilder()
				.add(Json.createObjectBuilder().add("nBillNumber", 0).add("onEvery", 0));

		// Offer Outlet Specific Models Array
		JsonArrayBuilder offerOutletSpecificModels = Json.createArrayBuilder()
				.add(Json.createObjectBuilder().add("outletId", 101).add("outletName", "ARUN SUPERMARKET")
						.add("confirmation", 1).add("status", 1).add("sendOutlet", 1).add("areaName", "NA")
						.add("vatAreaName", "CHENNAI").add("toolsConfig", "NA"))
				.add(Json.createObjectBuilder().add("outletId", 102).add("outletName", "DHEVA SUPERMARKET")
						.add("confirmation", 1).add("status", 1).add("sendOutlet", 1).add("areaName", "NA")
						.add("vatAreaName", "CHENNAI").add("toolsConfig", "tools41"));

		// Building the main JSON object
		JsonObject json = Json.createObjectBuilder().add("mode", "UPDATE")
				.add("offerPromotionModel",
						Json.createObjectBuilder().add("isParent", 1).add("familyName", "Item - Disc %")
								.add("familyId", 5).add("verticalName", "SUPER MARKET").add("familyType", "Dis %")
								.add("familyDesc", "Buy X and Y and get N % discount offer on X")
								.add("offerName", "TestOffer12345").add("offerTypeId", 1).add("applySpan", 1)
								.add("itemUomWiseOffer", 0).add("offerOnEachItem", 1).add("offerOnMrp", 0)
								.add("batchWiseOffer", 0).add("blockSalesReturn", 0).add("allowMaxQuantity", 0)
								.add("smsDesc", "").add("offerId", 165).add("productPackType", 1)
								.add("offerPackType", 1).add("schemeType", 1).add("offerNature", 1))
				.add("offerBillGridModel",
						Json.createObjectBuilder().add("offerExtraQty", 0).add("offerExtraCondition", 1))
				.add("offerScheduleGetModel",
						Json.createObjectBuilder().add("offerPeriod", 1).add("happyDays", 0).add("happyHours", 0)
								.add("offerForFirstNCustomers", 0).add("nCustomers", 0).add("customerType", 0)
								.add("everyNBill", 0).add("offerOnNextShopping", 0).add("isCustCatOff", 0)
								.add("applyForCust", 0).add("overrideOffer", 0).add("custSpecificOffer", 0)
								.add("loyaltySlab", 0).add("happyDates", 0).add("offerSalesPeriod", 0)
								.add("offerToDate", "2024-10-19 17:12:32").add("offerFromDate", "2024-10-18 17:12:32")
								.add("salesPeriodMin", "2024-10-17T11:42:32.938Z").add("salesPeriodFrom", "")
								.add("salesPeriodTo", "").add("loyaltyPoint", 0).add("happyDayDetails", happyDayDetails)
								.add("happyHourDetails", happyHourDetails).add("happyHourUniqueIndex", 0)
								.add("customerTypeDetails", customerTypeDetails)
								.add("everyNBillDetails", everyNBillDetails).add("startDay", 0).add("endDay", 0))
				.add("offerOutletSpecificHdrModel",
						Json.createObjectBuilder().add("offerOutletSpecificModels", offerOutletSpecificModels))
				.add("offerProductsRequestModel",
						Json.createObjectBuilder().add("offerProductRequestModels", Json.createArrayBuilder())) // Empty
				// Array
				.add("offerIssuesRequestModel",
						Json.createObjectBuilder().add("offerIssueRequestModels", Json.createArrayBuilder())) // Empty
				// Array
				.add("offerCustomersHdrModel",
						Json.createObjectBuilder().add("offerCustomersModels", Json.createArrayBuilder())) // Empty
				// Array
				.add("offerCustCatHdrModel",
						Json.createObjectBuilder().add("offerCustCatModels", Json.createArrayBuilder())) // Empty Array
				.build();

		requestPayload = json.toString();
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/save");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		try {
			// Deserialize JSON to POJO
			mapper = new ObjectMapper();
			OfferResponseModel offerResponse = mapper.readValue(responseBody, OfferResponseModel.class);

			// Accessing the values using getters
			String status = offerResponse.getStatus();
			String message = offerResponse.getMessage();
			int data = offerResponse.getData();

			// Print values for verification
			System.out.println("Status: " + status);
			System.out.println("Message: " + message);
			System.out.println("Data: " + data);

			// Perform assertion with the values from the response using JsonPath
			JsonPath jsonPath = new JsonPath(responseBody);
			String statusFromResponse = jsonPath.getString("status");
			String messageFromResponse = jsonPath.getString("message");
			int dataFromResponse = jsonPath.getInt("data");

			// Assertions
			assert status.equals(statusFromResponse) : "Status values don't match!";
			assert message.equals(messageFromResponse) : "Message values don't match!";
			assert data == dataFromResponse : "Data values don't match!";

			System.out.println("All assertions passed!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void JsonBuilderFactoryExample() {
		Map<String, Object> config = new HashMap<>();
		JsonBuilderFactory factory = Json.createBuilderFactory(config);

		// Building the "filterInfo" array
		JsonArrayBuilder filterInfoArrayBuilder = factory.createArrayBuilder()
				.add(factory.createObjectBuilder().add("filterValue", "1N60000011")
						.add("filterValueDescription", "AAKASH KUMAR").add("filterName", "Supplier")
						.add("filterCode", "supplier"));

		// Building the root JSON object
		JsonObjectBuilder jsonObjectBuilder = factory.createObjectBuilder().add("screenCode", "flatOffer")
				.add("screenName", "Flat Offer").add("filterMaxHistory", 10).add("replaceIfExists", true)
				.add("filterInfo", filterInfoArrayBuilder);

		// Building the final JSON object
		JsonObject jsonObject = jsonObjectBuilder.build();

		// Print the generated JSON
		requestPayload = jsonObject.toString();

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("hq/filter/flatoffer");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		try {
			// Deserialize JSON to POJO
			mapper = new ObjectMapper();
			FilterResponse filterResponse = mapper.readValue(responseBody, FilterResponse.class);

			// Accessing the values using getters
			String message = filterResponse.getMessage();
			String status = filterResponse.getStatus();

			// Print values for verification
			System.out.println("Message: " + message);
			System.out.println("Status: " + status);

			// Perform assertion with the values from the response using JsonPath
			JsonPath jsonPath = new JsonPath(responseBody);
			String messageFromResponse = jsonPath.getString("message");
			String statusFromResponse = jsonPath.getString("status");

			// Assertions
			assert message.equals(messageFromResponse) : "Message values don't match!";
			assert status.equals(statusFromResponse) : "Status values don't match!";

			System.out.println("All assertions passed!");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void JsonbExampleTest() {
		Offer offer = new Offer("Quantity", "Equal To", 0, 0, 0, "All Items", 0, 0, 0, "1N60000011", "false");

		// Create a Jsonb instance
		Jsonb jsonb = JsonbBuilder.create();

		// Serialize the Offer object to JSON
		requestPayload = jsonb.toJson(offer);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/165/filter");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		JsonPath jsonPath = new JsonPath(responseBody);
		String status = jsonPath.getString("status");
		String message = jsonPath.getString("message");
		List<String> filteredItemCodes = jsonPath.getList("filteredItemCodes");
		List<Object> itemCodesWithData = jsonPath.getList("itemCodesWithData");

		// Extracting fields from flatOfferDetails array (for both objects)
		String convCode1 = jsonPath.getString("flatOfferDetails[0].convCode");
		String convFactor1 = jsonPath.getString("flatOfferDetails[0].convFactor");
		int itemCode1 = jsonPath.getInt("flatOfferDetails[0].itemCode");
		String itemName1 = jsonPath.getString("flatOfferDetails[0].itemName");
		int maxQuantity1 = jsonPath.getInt("flatOfferDetails[0].maxQuantity");
		String offerApplyTo1 = jsonPath.getString("flatOfferDetails[0].offerApplyTo");
		int offerApplyToValue1 = jsonPath.getInt("flatOfferDetails[0].offerApplyToValue");
		String offerCondition1 = jsonPath.getString("flatOfferDetails[0].offerCondition");
		String offerFor1 = jsonPath.getString("flatOfferDetails[0].offerFor");
		String offerOn1 = jsonPath.getString("flatOfferDetails[0].offerOn"); //
		double offerValue = Double.parseDouble(jsonPath.getString("flatOfferDetails[0].offerValue"));
		double offerValueFrom1 = Double.parseDouble(jsonPath.getString("flatOfferDetails[0].offerValueFrom"));
		double offerValueTo1 = Double.parseDouble(jsonPath.getString("flatOfferDetails[0].offerValueTo"));
		int productItemType1 = jsonPath.getInt("flatOfferDetails[0].productItemType");
		int sNo1 = jsonPath.getInt("flatOfferDetails[0].sNo");

		String convCode2 = jsonPath.getString("flatOfferDetails[1].convCode");
		String convFactor2 = jsonPath.getString("flatOfferDetails[1].convFactor");
		int itemCode2 = jsonPath.getInt("flatOfferDetails[1].itemCode");
		String itemName2 = jsonPath.getString("flatOfferDetails[1].itemName");
		int maxQuantity2 = jsonPath.getInt("flatOfferDetails[1].maxQuantity");
		String offerApplyTo2 = jsonPath.getString("flatOfferDetails[1].offerApplyTo");
		int offerApplyToValue2 = jsonPath.getInt("flatOfferDetails[1].offerApplyToValue");
		String offerCondition2 = jsonPath.getString("flatOfferDetails[1].offerCondition");
		String offerFor2 = jsonPath.getString("flatOfferDetails[1].offerFor");
		String offerOn2 = jsonPath.getString("flatOfferDetails[1].offerOn");
		double offerVal = Double.parseDouble(jsonPath.getString("flatOfferDetails[1].offerValue"));
		double offerValueFrom2 = Double.parseDouble(jsonPath.getString("flatOfferDetails[1].offerValueFrom"));
		double offerValueTo2 = Double.parseDouble(jsonPath.getString("flatOfferDetails[1].offerValueTo"));
		int productItemType2 = jsonPath.getInt("flatOfferDetails[1].productItemType");
		int sNo2 = jsonPath.getInt("flatOfferDetails[1].sNo");

		// Step 3: Perform assertions on all fields
		Assert.assertEquals(status, "success", "Status assertion failed!");
		Assert.assertEquals(message, "Flat Offer Products details retrieved successfully", "Message assertion failed!");
		Assert.assertTrue(filteredItemCodes.contains("51"), "Filtered item code assertion failed!");
		Assert.assertEquals(itemCodesWithData.size(), 16, "Item codes with data size assertion failed!");

		// First object in flatOfferDetails
		Assert.assertEquals(convCode1, "0", "convCode1 assertion failed!");
		Assert.assertEquals(convFactor1, "0.0", "convFactor1 assertion failed!");
		Assert.assertEquals(itemCode1, 51, "itemCode1 assertion failed!");
		Assert.assertEquals(itemName1, "CHOCOLATE ITEM 148", "itemName1 assertion failed!");
		Assert.assertEquals(maxQuantity1, 0, "maxQuantity1 assertion failed!");
		Assert.assertEquals(offerApplyTo1, "All Items", "offerApplyTo1 assertion failed!");
		Assert.assertEquals(offerApplyToValue1, 0, "offerApplyToValue1 assertion failed!");
		Assert.assertEquals(offerCondition1, "Equal To", "offerCondition1 assertion failed!");
		Assert.assertEquals(offerFor1, "1", "offerFor1 assertion failed!");
		Assert.assertEquals(offerOn1, "Quantity", "offerOn1 assertion failed!");
		Assert.assertEquals(offerValue, 0, "offerValue assertion failed!");
		Assert.assertEquals(offerValueFrom1, 0, "offerValueFrom1 assertion failed!");
		Assert.assertEquals(offerValueTo1, 0, "offerValueTo1 assertion failed!");
		Assert.assertEquals(productItemType1, 0, "productItemType1 assertion failed!");
		Assert.assertEquals(sNo1, 1, "sNo1 assertion failed!");

		// Second object in flatOfferDetails
		Assert.assertEquals(convCode2, "0", "convCode2 assertion failed!");
		Assert.assertEquals(convFactor2, "0.0", "convFactor2 assertion failed!");
		Assert.assertEquals(itemCode2, 991805, "itemCode2 assertion failed!");
		Assert.assertEquals(itemName2, "SELLINGIMPORT", "itemName2 assertion failed!");
		Assert.assertEquals(maxQuantity2, 0, "maxQuantity2 assertion failed!");
		Assert.assertEquals(offerApplyTo2, "All Items", "offerApplyTo2 assertion failed!");
		Assert.assertEquals(offerApplyToValue2, 0, "offerApplyToValue2 assertion failed!");
		Assert.assertEquals(offerCondition2, "Equal To", "offerCondition2 assertion failed!");
		Assert.assertEquals(offerFor2, "1", "offerFor2 assertion failed!");
		Assert.assertEquals(offerOn2, "Quantity", "offerOn2 assertion failed!");
		Assert.assertEquals(offerVal, 0, "offerVal assertion failed!");
		Assert.assertEquals(offerValueFrom2, 0, "offerValueFrom2 assertion failed!");
		Assert.assertEquals(offerValueTo2, 0, "offerValueTo2 assertion failed!");
		Assert.assertEquals(productItemType2, 0, "productItemType2 assertion failed!");
		Assert.assertEquals(sNo2, 45, "sNo2 assertion failed!");

		System.out.println("All assertions passed successfully!");

	}

	@Test
	public void JsonbExample() {

		OfferDetails offerDetails = new OfferDetails();

		List<FlatOfferDetailModelData> flatOfferDetails = new ArrayList<>();

		// Create and add FlatOfferDetail objects to the list
		FlatOfferDetailModelData detail1 = new FlatOfferDetailModelData();
		detail1.setConvCode("0");
		detail1.setConvFactor("0.0");
		detail1.setItemCode(51);
		detail1.setItemName("CHOCOLATE ITEM 148");
		detail1.setMaxQuantity(0);
		detail1.setOfferApplyTo("All Items");
		detail1.setOfferApplyToValue(0);
		detail1.setOfferCondition("Equal To");
		detail1.setOfferFor("1");
		detail1.setOfferOn("Quantity");
		detail1.setOfferValue(12);
		detail1.setOfferValueFrom(90);
		detail1.setOfferValueTo(0);
		detail1.setProductItemType(0);
		detail1.setsNo(1);

		// Add more details (repeat for other items)
		flatOfferDetails.add(detail1);
		// Add other items similarly

		offerDetails.setFlatOfferDetails(flatOfferDetails);
		offerDetails.setBatchWiseOffer(0);
		offerDetails.setItemUomWiseOffer(0);

		// Use JSON-B to serialize the object to JSON
		Jsonb json = JsonbBuilder.create();
		requestPayload = json.toJson(offerDetails);

		System.out.println(requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/165/flatofferproducts");

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Create Jsonb instance
		Jsonb jsonb = JsonbBuilder.create();

		// Deserialize JSON to Java object
		OfferResponse offerResponse = jsonb.fromJson(responseBody, OfferResponse.class);

		// Print the deserialized object
		System.out.println(offerResponse);
		String message = offerResponse.getMessage();
		String status = offerResponse.getStatus();

		// Print the fetched values
		System.out.println("Message: " + message);
		System.out.println("Status: " + status);

	}

	@Test
	public void queryParamSerailDeserial() {
		QueryParameter queryParameter = new QueryParameter("1");

		// Construct the complete URL with the query parameter
		String apiUrl = RestAssured.baseURI.replace("/rest/", "/") + "api/listvalues" + "?q=catID=="
				+ queryParameter.getCatID();
		System.out.println("API URL: " + apiUrl);

		// Perform the GET request and extract the response
		response = RestAssured.given().header("Cookie", getAuthCookieID()) // Authorization cookie
				.header("Content-Type", "application/json") // Optional header
				.when().get(apiUrl) // Perform the GET request
				.then().statusCode(200) // Assert that status code is 200
				.contentType("application/json") // Assert that content type is JSON
				.extract().response();

		// Handle potential null or invalid status codes
		if (response.getStatusCode() == 200) {
			String jsonResponse = response.asString();
			System.out.println("Response: " + jsonResponse);
		} else {
			System.out.println("Failed to fetch data. Status Code: " + response.getStatusCode());
		}

		// Parse the JSON response body
		JsonPath jsonPath = new JsonPath(response.body().asPrettyString());

		// Perform null checks using JsonPath.get() for extracting fields
		Integer count = jsonPath.get("count");
		Integer totalRecords = jsonPath.get("total_records");
		Integer currentPage = jsonPath.get("current_page");
		Integer perPage = jsonPath.get("per_page");
		Integer totalPages = jsonPath.get("total_pages");

		// If the field is missing, default to 0 or some meaningful value
		count = (count != null) ? count : 0;
		totalRecords = (totalRecords != null) ? totalRecords : 0;
		currentPage = (currentPage != null) ? currentPage : 0;
		perPage = (perPage != null) ? perPage : 0;
		totalPages = (totalPages != null) ? totalPages : 0;

		// Perform assertions for each field
		assert count == 22 : "Expected count to be 22, but got " + count;
		assert totalRecords == 22 : "Expected total_records to be 22, but got " + totalRecords;
		assert currentPage == 1 : "Expected current_page to be 1, but got " + currentPage;
		assert perPage == 50 : "Expected per_page to be 50, but got " + perPage;
		assert totalPages == 1 : "Expected total_pages to be 1, but got " + totalPages;

		// Process listvalues array
		if (jsonPath.get("listvalues") != null) {
			// Loop through the expected number of listvalues
			for (int i = 0; i < 26; i++) {
				// Extracting values for each listvalue
				Integer listID = jsonPath.get("listvalues[" + i + "].listID");

				// Skip missing or undefined listIDs (for example, listID 3 to 6)
				if (listID == null || (listID >= 3 && listID <= 6)) {
					System.out.println("Skipping listID " + listID);
					continue;
				}

				Integer catID = jsonPath.get("listvalues[" + i + "].catID");
				String listName = jsonPath.get("listvalues[" + i + "].listName");

				// Default to meaningful values if fields are null
				listID = (listID != null) ? listID : -1;
				catID = (catID != null) ? catID : -1;
				listName = (listName != null) ? listName : "Unknown";

				// Perform switch case for assertions based on listID
				switch (listID) {
				case 1:
					assert listID == 1 : "Expected listID to be 1";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("SOAP") : "Expected listName to be 'SOAP', but got " + listName;
					break;
				case 2:
					assert listID == 2 : "Expected listID to be 2";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("DETTOL") : "Expected listName to be 'DETTOL', but got " + listName;
					break;
				// No assertions for cases 3, 4, 5, and 6
				case 7:
					assert listID == 7 : "Expected listID to be 7";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 1") : "Expected listName to be 'LIST 1', but got " + listName;
					break;
				case 8:
					assert listID == 8 : "Expected listID to be 8";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 2") : "Expected listName to be 'LIST 2', but got " + listName;
					break;
				case 9:
					assert listID == 9 : "Expected listID to be 9";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 3") : "Expected listName to be 'LIST 3', but got " + listName;
					break;
				case 10:
					assert listID == 10 : "Expected listID to be 10";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LISt 4") : "Expected listName to be 'LISt 4', but got " + listName;
					break;
				case 11:
					assert listID == 11 : "Expected listID to be 11";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LISt 5") : "Expected listName to be 'LISt 5', but got " + listName;
					break;
				case 12:
					assert listID == 12 : "Expected listID to be 12";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LISt 6") : "Expected listName to be 'LISt 6', but got " + listName;
					break;
				case 13:
					assert listID == 13 : "Expected listID to be 13";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LISt 7") : "Expected listName to be 'LISt 7', but got " + listName;
					break;
				case 14:
					assert listID == 14 : "Expected listID to be 14";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 8") : "Expected listName to be 'LIST 8', but got " + listName;
					break;
				case 15:
					assert listID == 15 : "Expected listID to be 15";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 9") : "Expected listName to be 'LIST 9', but got " + listName;
					break;
				case 16:
					assert listID == 16 : "Expected listID to be 16";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 10") : "Expected listName to be 'LIST 10', but got " + listName;
					break;
				case 17:
					assert listID == 17 : "Expected listID to be 17";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 11") : "Expected listName to be 'LIST 11', but got " + listName;
					break;
				case 18:
					assert listID == 18 : "Expected listID to be 18";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 12") : "Expected listName to be 'LIST 12', but got " + listName;
					break;
				case 19:
					assert listID == 19 : "Expected listID to be 19";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 13") : "Expected listName to be 'LIST 13', but got " + listName;
					break;
				case 20:
					assert listID == 20 : "Expected listID to be 20";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 14") : "Expected listName to be 'LIST 14', but got " + listName;
					break;
				case 21:
					assert listID == 21 : "Expected listID to be 21";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 15") : "Expected listName to be 'LIST 15', but got " + listName;
					break;
				case 22:
					assert listID == 22 : "Expected listID to be 22";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 16") : "Expected listName to be 'LIST 16', but got " + listName;
					break;
				case 23:
					assert listID == 23 : "Expected listID to be 23";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 17") : "Expected listName to be 'LIST 17', but got " + listName;
					break;
				case 24:
					assert listID == 24 : "Expected listID to be 24";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 18") : "Expected listName to be 'LIST 18', but got " + listName;
					break;
				case 25:
					assert listID == 25 : "Expected listID to be 25";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 19") : "Expected listName to be 'LIST 19', but got " + listName;
					break;
				case 26:
					assert listID == 26 : "Expected listID to be 26";
					assert catID == 1 : "Expected catID to be 1";
					assert listName.equals("LIST 20") : "Expected listName to be 'LIST 20', but got " + listName;
					break;
				default:
					throw new AssertionError("Unexpected listID: " + listID);
				}

			}
		} else {
			System.out.println("No listvalues found in the response.");
		}
	}

	@Test
	public void responseCompareAssertionsUsingDeserial()
			throws JsonMappingException, JsonProcessingException, FileNotFoundException {
		QueryParameter queryParameter = new QueryParameter("1");

		// Construct the complete URL with the query parameter
		String apiUrl = RestAssured.baseURI.replace("/rest/", "/") + "api/listvalues" + "?q=catID=="
				+ queryParameter.getCatID();
		System.out.println(apiUrl);
		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json") // Optional
				// header
				.when().get(apiUrl) // Perform the GET request
				.then().statusCode(200) // Assert the status code
				.contentType("application/json") // Assert the content type
				.extract().response();

		if (response.getStatusCode() == 200) {
			String jsonResponse = response.asString();
			System.out.println("Response: " + jsonResponse);
		} else {
			System.out.println("Failed to fetch data. Status Code: " + response.getStatusCode());

		}
		mapper = new ObjectMapper();

		// Deserialize JSON to Response object
		ResponseList responseval = mapper.readValue(response.body().asString(), ResponseList.class);
		System.out.println("Count: " + responseval.getCount());
		System.out.println("Total Records: " + responseval.getTotalRecords());
		System.out.println("Current Page: " + responseval.getCurrentPage());
		System.out.println("Records per Page: " + responseval.getPerPage());
		System.out.println("Total Pages: " + responseval.getTotalPages());

		// Fetch values using getter methods
		for (ListValue listValue : responseval.getListValues()) {
			System.out.println("listID: " + listValue.getListID());
			System.out.println("catID: " + listValue.getCatID());
			System.out.println("listName: " + listValue.getListName());
		}

		// Serialize back to JSON
		String serializedJson = mapper.writeValueAsString(responseval);
		System.out.println(serializedJson);

		JSONObject originalJson = new JSONObject(response.getBody().asString());
		JSONObject serializedJsonObject = new JSONObject(serializedJson);

		assert originalJson.similar(serializedJsonObject) : "The original JSON and serialized JSON do not match.";

		// Compare original and serialized JSON (assertion)
		// assert response.getBody().asString().equals(serializedJson)
		// : "The original JSON and serialized JSON do not match.";

		// Print success message
		System.out.println("Serialization successful and both JSONs match!");

		// Load the JSON Schema from the resource file
		InputStream schemaStream = getClass().getClassLoader()
				.getResourceAsStream("objectMapperJackson\\schemavalidator.json");

		if (schemaStream == null) {
			throw new FileNotFoundException("Schema file not found.");
		}

		JSONObject jsonSchema = new JSONObject(new JSONTokener(schemaStream));

		// Create a Schema object from the loaded JSON Schema
		Schema schema = SchemaLoader.load(jsonSchema);

		// Validate the JSON Payload against the Schema
		try {
			schema.validate(new JSONObject(response.getBody().asPrettyString())); // Throws SchemaException if invalid
			System.out.println("JSON is valid.");
		} catch (SchemaException e) {
			System.err.println("JSON validation error: " + e.getMessage());
		}

		// Deserialize the JSON Payload into a Response object using Jackson
		mapper = new ObjectMapper();
		ResponseList responsedata = mapper.readValue(response.getBody().asPrettyString(), ResponseList.class);

		// Process the deserialized object
		processResponse(responsedata);
	}

	// Method to process the deserialized Response object
	private static void processResponse(ResponseList res) {
		// For example, we can iterate over the list values and print them
		List<ListValue> listValues = res.getListValues();

		System.out.println("Processing deserialized Response object...");

		// Loop through listValues and print each entry's details
		for (ListValue listValue : listValues) {
			System.out.println("List ID: " + listValue.getListID());
			System.out.println("Category ID: " + listValue.getCatID());
			System.out.println("List Name: " + listValue.getListName());
			System.out.println("------------------------------");
		}

		System.out.println("Count: " + res.getCount());
		System.out.println("Total Records: " + res.getTotalRecords());
		System.out.println("Current Page: " + res.getCurrentPage());
		System.out.println("Records per Page: " + res.getPerPage());
		System.out.println("Total Pages: " + res.getTotalPages());

	}

	@Test
	public void responseSchemaValidation() throws FileNotFoundException {

		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json")
				.basePath("offer/family") // Optional header, can add others if needed
				.queryParam("familyName", "") // Empty query parameter
				.queryParam("familyId", "") // Empty query parameter
				.when().get() // Perform GET request
				.then().statusCode(200) // Assert that the status code is 200 (OK)
				.extract().response(); // Extract the full response

		// Print response details
		responseBody = response.asString();
		System.out.println("Response: " + responseBody);
		// Load the JSON Schema from the resource file
		InputStream schemaStream = getClass().getClassLoader()
				.getResourceAsStream("objectMapperJackson\\schemageneration.json");

		if (schemaStream == null) {
			throw new FileNotFoundException("Schema file not found.");
		}

		JSONObject jsonSchema = new JSONObject(new JSONTokener(schemaStream));

		// Create a Schema object from the loaded JSON Schema
		Schema schema = SchemaLoader.load(jsonSchema);

		// Validate the JSON Payload against the Schema
		try {
			schema.validate(new JSONObject(response.getBody().asPrettyString())); // Throws SchemaException if invalid
			System.out.println("JSON is valid.");
		} catch (SchemaException e) {
			System.err.println("JSON validation error: " + e.getMessage());
		}

		mapper = new ObjectMapper();

		try {
			// Deserialize JSON to Java object
			ResponseHeaderModel resp = mapper.readValue(responseBody, ResponseHeaderModel.class);

			// Fetch values using getter methods
			System.out.println("Status: " + resp.getStatus());
			System.out.println("Message: " + resp.getMessage());

			for (FamilyData data : resp.getData()) {
				System.out.println("Outlet ID: " + data.getOutletId());
				System.out.println("Family ID: " + data.getFamilyId());
				System.out.println("Family Name: " + data.getFamilyName());
				System.out.println("Family Type: " + data.getFamilyType());
				System.out.println("Family Offer On: " + data.getFamilyOfferOn());
				System.out.println("Family Offer Selection: " + data.getFamilyOfferSelection());
				System.out.println("Family Status: " + data.getFamilyStatus());
				System.out.println("Family Remarks: " + data.getFamilyRemarks());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void schemaValidatorAfterDeserial() throws IOException, ProcessingException {

		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json")
				.basePath("offer/parent-offer") // Optional header, can add others if needed
				.queryParam("offerName", "") // Empty query parameter

				.when().get() // Perform GET request
				.then().statusCode(200) // Assert that the status code is 200 (OK)
				.extract().response(); // Extract the full response

		// Print response details
		responseBody = response.asString();
		System.out.println("Response: " + responseBody);
		mapper = new ObjectMapper();
		OfferParentModel r = mapper.readValue(responseBody, OfferParentModel.class);

		gson = new Gson();

		// Serialize the object to a JSON string
		responseBody = gson.toJson(r);

		node = mapper.readTree(responseBody);
		node = mapper.readTree(new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\schemaTestValidation.json"));
		JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
		JsonSchema sch = factory.getJsonSchema(node);

		node = mapper.readTree(responseBody);
		// Validate JSON
		ProcessingReport report = sch.validate(node);

		// Check for validation success
		if (report.isSuccess()) {
			System.out.println("JSON is valid.");
		} else {
			System.out.println("JSON is invalid: " + report);
		}

		System.out.println("Status: " + r.getStatus());
		System.out.println("Message: " + r.getMessage());

		for (ParentOfferData offerData : r.getData()) {
			System.out.println("Offer ID: " + offerData.getOfferId());
			System.out.println("Offer Name: " + offerData.getOfferName());
		}

	}

	@Test
	public void JsonNodeUpdateAlternative() throws JsonProcessingException {
		long responseTimeThreshold = 2000;
		Product product = new Product();
		product.setProductType("1");
		product.setType("S");
		product.setBase("0");
		product.setGroupCode("");
		product.setBulkType("");
		product.setSpBasedOn("0");
		product.setApplyFor("0");
		product.setRefOutlet("");
		product.setRefArea("");
		product.setCatCode("");
		product.setCatValueCode("");
		product.setItemCode("99");
		product.setChildItems(true);
		product.setHstock(true);
		product.setCatName("");

		// Step 2: Serialize POJO to JSON string
		mapper = new ObjectMapper();
		String jsonString = mapper.writeValueAsString(product);
		System.out.println("Original JSON: " + jsonString);

		// Step 3: Convert JSON string to JsonNode
		node = mapper.readTree(jsonString);

		ObjectNode updatedNode = node.deepCopy();

		// Update the "itemCode" and "catName"
		updatedNode.put("itemCode", 98);

		// Step 5: Convert the updated JsonNode back to JSON string
		requestPayload = mapper.writeValueAsString(updatedNode);
		System.out.println("Modified JSON: " + requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()) // Assuming getAuthCookieID() is implemented elsewhere
				.body(requestPayload).post("trans/priceupdate/get/cs-items").then().log().all().statusCode(200)
				.time(lessThan(responseTimeThreshold)) // Validate expected status code
				.extract().response();

		long responseTimeInSeconds = RestAssured.given().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()) // Assuming getAuthCookieID() is implemented elsewhere
				.body(requestPayload).when().post("trans/priceupdate/get/cs-items").then().extract()
				.timeIn(TimeUnit.MILLISECONDS); // Extract the response time in seconds

		// Print the response time
		System.out.println("Response Time: " + responseTimeInSeconds + " milliseconds");

		// 4. Print the response status code and body
		System.out.println("Response Status Code: " + response.getStatusCode());
		String responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		if (response.statusCode() >= 400 && response.statusCode() < 600) {
			System.out.println("Error occurred, logging response:");
			response.then().log().all();
		}
		// If the status code is exactly 500, log the response
		else if (response.statusCode() == 500) {
			System.out.println("Status code 500 encountered, logging response:");
			response.then().log().all();
		}
		// If the status code is greater than 200, log the response
		else if (response.statusCode() > 200) {
			System.out.println("Status code greater than 200, logging response:");
			response.then().log().all();
		} else {
			System.out.println("Response status code is acceptable, no logging required.");
		}

		JsonFactory factory = new JsonFactory();

		try (JsonParser parser = factory.createParser(response.body().asPrettyString())) {
			System.out.println(parser.nextToken());
			while (parser.nextToken() != null) {
				System.out.println(parser.getCurrentToken());

				if (parser.getCurrentToken() == JsonToken.FIELD_NAME) {
					String fieldName = parser.currentName();
					parser.nextToken(); // Move to value

					// Extract values based on the field name
					switch (fieldName) {
					case "status":
						System.out.println("Status: " + parser.getValueAsString());
						break;
					case "message":
						System.out.println("Message: " + parser.getValueAsString());
						break;
					case "data":
						// Handle the nested data object
						handleData(parser);
						break;
					default:
						System.out.println(fieldName + ": " + parser.getValueAsString());
					}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static void handleData(JsonParser parser) throws IOException {

		if (parser.getCurrentToken() == JsonToken.START_OBJECT) {

			while (parser.nextToken() != JsonToken.END_OBJECT) {
				String dataFieldName = parser.currentName();
				parser.nextToken(); // Move to value
				switch (dataFieldName) {
				case "outlets":
					System.out.println("Outlets: " + parser.getValueAsString());
					break;
				case "allowLessSp":
					System.out.println("Allow Less SP: " + parser.getValueAsBoolean());
					break;
				case "csListItem":

					if (parser.getCurrentToken() == JsonToken.START_ARRAY) {

						while (parser.nextToken() != JsonToken.END_ARRAY) {
							handleCsListItem(parser);
						}
					}
					break;
				case "parentItemList":
					if (parser.getCurrentToken() == JsonToken.START_ARRAY) {
						System.out.println("Parent Item List: []"); // Print empty array
						while (parser.nextToken() != JsonToken.END_ARRAY) { // ]!=] => false
							// If there are any elements, handle them; otherwise, it remains empty
							// Since it's an empty array, we can just ignore it
						}
					} else {
						System.out.println("Parent Item List: " + parser.getValueAsString());
					}
					break;
				default:
					System.out.println(dataFieldName + ": " + parser.getValueAsString());
				}
			}
		}

	}

	private static void handleCsListItem(JsonParser parser) throws IOException {
		// Expect the START_OBJECT token for the items in csListItem
		if (parser.getCurrentToken() == JsonToken.START_OBJECT) {
			while (parser.nextToken() != JsonToken.END_OBJECT) {
				String csFieldName = parser.currentName();
				parser.nextToken(); // Move to value
				switch (csFieldName) {
				case "itemCode":
					System.out.println("Item Code: " + parser.getValueAsString());
					break;
				case "itemName":
					System.out.println("Item Name: " + parser.getValueAsString());
					break;
				case "oldMRP":
					System.out.println("Old MRP: " + parser.getValueAsString());
					break;
				case "newMRP":
					System.out.println("New MRP: " + parser.getValueAsString());
					break;
				case "oldSP":
					System.out.println("Old SP: " + parser.getValueAsString());
					break;
				case "newSP":
					System.out.println("New SP: " + parser.getValueAsString());
					break;
				case "compId":
					System.out.println("Comp ID: " + parser.getValueAsString());
					break;
				case "purchasePrice":
					System.out.println("Purchase Price: " + parser.getValueAsString());
					break;
				case "batchNum":
					System.out.println("Batch Num: " + parser.getValueAsString());
					break;
				case "eanCode":
					System.out.println("EAN Code: " + parser.getValueAsString());
					break;
				case "newMinSP":
					System.out.println("New Min SP: " + parser.getValueAsString());
					break;
				case "newMinSPCC":
					System.out.println("New Min SPCC: " + parser.getValueAsString());
					break;
				case "additionalAmt":
					System.out.println("Additional Amount: " + parser.getValueAsString());
					break;
				case "changeId":
					System.out.println("Change ID: " + parser.getValueAsString());
					break;
				case "subValueMRP":
					System.out.println("Sub Value MRP: " + parser.getValueAsDouble());
					break;
				case "subValueSP":
					System.out.println("Sub Value SP: " + parser.getValueAsDouble());
					break;
				default:
					System.out.println(csFieldName + ": " + parser.getValueAsString());
				}
			}
		}

	}

	@Test
	public void generateJsonPayload() throws ProcessingException, IOException {

		JSONObject payload = new JSONObject();
		payload.put("mode", "UPDATE");

		// Create offerPromotionModel object
		JSONObject offerPromotionModel = new JSONObject();
		offerPromotionModel.put("isParent", 1);
		offerPromotionModel.put("familyName", "Item - Disc %");
		offerPromotionModel.put("familyId", 5);
		offerPromotionModel.put("verticalName", "SUPER MARKET");
		offerPromotionModel.put("familyType", "Dis %");
		offerPromotionModel.put("familyDesc", "Buy X and Y and get N % discount offer on X");
		offerPromotionModel.put("offerName", "alpha");
		offerPromotionModel.put("offerTypeId", 1);
		offerPromotionModel.put("applySpan", 1);
		offerPromotionModel.put("itemUomWiseOffer", 0);
		offerPromotionModel.put("offerOnEachItem", 1);
		offerPromotionModel.put("offerOnMrp", 0);
		offerPromotionModel.put("batchWiseOffer", 0);
		offerPromotionModel.put("blockSalesReturn", 0);
		offerPromotionModel.put("allowMaxQuantity", 0);
		offerPromotionModel.put("smsDesc", "");
		offerPromotionModel.put("offerId", 176);
		offerPromotionModel.put("productPackType", 1);
		offerPromotionModel.put("offerPackType", 1);
		offerPromotionModel.put("schemeType", 1);
		offerPromotionModel.put("offerNature", 1);
		payload.put("offerPromotionModel", offerPromotionModel);

		// Create offerBillGridModel object
		JSONObject offerBillGridModel = new JSONObject();
		offerBillGridModel.put("offerExtraQty", 0);
		offerBillGridModel.put("offerExtraCondition", 1);
		payload.put("offerBillGridModel", offerBillGridModel);

		// Create offerScheduleGetModel object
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
		offerScheduleGetModel.put("offerToDate", "2024-10-20 13:55:47");
		offerScheduleGetModel.put("offerFromDate", "2024-10-19 13:55:47");
		offerScheduleGetModel.put("salesPeriodMin", "2024-10-18T08:25:47.153Z");
		offerScheduleGetModel.put("salesPeriodFrom", "");
		offerScheduleGetModel.put("salesPeriodTo", "");
		offerScheduleGetModel.put("loyaltyPoint", 0);

		// Create happyDayDetails array
		JSONArray happyDayDetails = new JSONArray();
		for (int i = 1; i <= 7; i++) {
			JSONObject happyDay = new JSONObject();
			happyDay.put("dayNumber", i);
			happyDay.put("dayName", getDayName(i));
			happyDay.put("dayStatus", 0);
			happyDayDetails.put(happyDay);
		}
		offerScheduleGetModel.put("happyDayDetails", happyDayDetails);

		// Create happyHourDetails array
		JSONArray happyHourDetails = new JSONArray();
		JSONObject happyHour = new JSONObject();
		happyHour.put("happyHourFrom", "00:00");
		happyHour.put("happyHourTo", "00:00");
		happyHour.put("uniqueIndex", 0);
		happyHourDetails.put(happyHour);
		offerScheduleGetModel.put("happyHourDetails", happyHourDetails);
		offerScheduleGetModel.put("happyHourUniqueIndex", 0);

		// Create customerTypeDetails array
		JSONArray customerTypeDetails = new JSONArray();
		customerTypeDetails.put(createCustomerType(0, "DEFAULT"));
		customerTypeDetails.put(createCustomerType(1, "Normal"));
		customerTypeDetails.put(createCustomerType(3, "AAA"));
		customerTypeDetails.put(createCustomerType(8, "CUST TYPE RE"));
		offerScheduleGetModel.put("customerTypeDetails", customerTypeDetails);

		// Create everyNBillDetails array
		JSONArray everyNBillDetails = new JSONArray();
		JSONObject everyNBill = new JSONObject();
		everyNBill.put("nBillNumber", 0);
		everyNBill.put("onEvery", 0);
		everyNBillDetails.put(everyNBill);
		offerScheduleGetModel.put("everyNBillDetails", everyNBillDetails);

		offerScheduleGetModel.put("startDay", 0);
		offerScheduleGetModel.put("endDay", 0);
		payload.put("offerScheduleGetModel", offerScheduleGetModel);

		// Create offerOutletSpecificHdrModel object
		JSONObject offerOutletSpecificHdrModel = new JSONObject();
		JSONArray offerOutletSpecificModels = new JSONArray();
		offerOutletSpecificModels.put(createOutletModel(101, "ARUN SUPERMARKET", "NA", "CHENNAI", "tools44"));
		offerOutletSpecificModels.put(createOutletModel(102, "DHEVA SUPERMARKET", "NA", "CHENNAI", "tools41"));
		offerOutletSpecificHdrModel.put("offerOutletSpecificModels", offerOutletSpecificModels);
		payload.put("offerOutletSpecificHdrModel", offerOutletSpecificHdrModel);

		// Create empty offerProductsRequestModel
		JSONObject offerProductsRequestModel = new JSONObject();
		offerProductsRequestModel.put("offerProductRequestModels", new JSONArray());
		payload.put("offerProductsRequestModel", offerProductsRequestModel);

		// Create empty offerIssuesRequestModel
		JSONObject offerIssuesRequestModel = new JSONObject();
		offerIssuesRequestModel.put("offerIssueRequestModels", new JSONArray());
		payload.put("offerIssuesRequestModel", offerIssuesRequestModel);

		// Create empty offerCustomersHdrModel
		JSONObject offerCustomersHdrModel = new JSONObject();
		offerCustomersHdrModel.put("offerCustomersModels", new JSONArray());
		payload.put("offerCustomersHdrModel", offerCustomersHdrModel);

		// Create empty offerCustCatHdrModel
		JSONObject offerCustCatHdrModel = new JSONObject();
		offerCustCatHdrModel.put("offerCustCatModels", new JSONArray());
		payload.put("offerCustCatHdrModel", offerCustCatHdrModel);

		requestPayload = payload.toString(4);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()) // Assuming getAuthCookieID() is implemented elsewhere
				.body(requestPayload).post("offer/save");

		// 4. Print the response status code and body
		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		JsonPath jsonPath = new JsonPath(responseBody);

		InputStream schemaStream = getClass().getClassLoader()
				.getResourceAsStream("objectMapperJackson\\saveofferschemavalidation.json");

		if (schemaStream == null) {
			throw new FileNotFoundException("Schema file not found.");
		}

		JSONObject jsonSchema = new JSONObject(new JSONTokener(schemaStream));

		// Create a Schema object from the loaded JSON Schema
		Schema schema = SchemaLoader.load(jsonSchema);

		// Validate the JSON Payload against the Schema
		try {
			schema.validate(new JSONObject(responseBody)); // Throws SchemaException if invalid
			System.out.println("JSON is valid.");
		} catch (SchemaException e) {
			System.err.println("JSON validation error: " + e.getMessage());
		}
		// Extract the 'data' field using JsonPath
		int dataValue = jsonPath.getInt("data");
		System.out.println("Extracted data: " + dataValue);

		JSONObject actualPayload = new JSONObject(responseBody);

		JSONObject generatedPayload = generateExpectedJsonPayload();

		JSONObject expectedPayload = new JSONObject(generatedPayload.toString(4));

		String expectedStatus = expectedPayload.getString("status");
		String expectedMessage = expectedPayload.getString("message");
		int expectedData = expectedPayload.getInt("data");
		// Step 4: Perform assertions
		Assert.assertTrue(actualPayload.has("status"), "Status key is missing in the generated payload.");
		Assert.assertTrue(actualPayload.has("message"), "Message key is missing in the generated payload.");
		Assert.assertTrue(actualPayload.has("data"), "Data key is missing in the generated payload.");

		Assert.assertEquals(expectedStatus, actualPayload.getString("status"), "Status does not match.");
		Assert.assertEquals(expectedMessage.trim(), actualPayload.getString("message").trim(),
				"Message does not match.");
		Assert.assertEquals(expectedData, actualPayload.getInt("data"), "Data does not match.");

		System.out.println("Validation successful! Payload matches the expected structure and values.");

		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json")
				.basePath("offer/promotion") // Optional header, can add others if needed
				.queryParam("offerId", dataValue) // Empty query parameter

				.when().get() // Perform GET request
				.then().statusCode(200) // Assert that the status code is 200 (OK)
				.extract().response(); // Extract the full response

		// Print response details
		responseBody = response.asString();
		System.out.println("Response: " + responseBody);

		JsonPath js = new JsonPath(responseBody);

		JsonPath j = response.jsonPath();

		// Step 3: Dynamically extract values from the actual response
		String extractedOfferName = j.getString("data.offerName");
		int extractedOfferId = j.getInt("data.offerId");

		// Perform assertions on individual fields using JsonPath and Hamcrest matchers
		assertThat(js.getString("status"), equalTo("success"));
		assertThat(js.getString("message"), equalTo("Success"));
		assertThat(js.getInt("data.familyId"), equalTo(5));
		assertThat(js.getString("data.familyName"), equalTo("Item - Disc %"));
		assertThat(js.getString("data.offerName"), equalTo(extractedOfferName));
		assertThat(js.getInt("data.offerId"), equalTo(extractedOfferId));
		assertThat(js.getString("data.familyDesc"), equalTo("Buy X and Y and get N % discount offer on X"));
		assertThat(js.getInt("data.applyClaim"), equalTo(0));
		assertThat(js.getString("data.familyType"), equalTo("Dis %"));
		assertThat(js.getString("data.familyOn"), equalTo(""));
		assertThat(js.getInt("data.applySpan"), equalTo(1));
		assertThat(js.getInt("data.productPackType"), equalTo(1));
		assertThat(js.getInt("data.offerPackType"), equalTo(1));
		assertThat(js.getInt("data.itemUomWiseOffer"), equalTo(0));
		assertThat(js.getInt("data.offerOnEachItem"), equalTo(1));
		assertThat(js.getInt("data.offerOnMrp"), equalTo(0));
		assertThat(js.getInt("data.batchWiseOffer"), equalTo(0));
		assertThat(js.getInt("data.blockSalesReturn"), equalTo(0));
		assertThat(js.getInt("data.allowMaxQuantity"), equalTo(0));
		assertThat(js.getString("data.verticalName"), equalTo("SUPER MARKET"));
		assertThat(js.getString("data.childOfferName"), equalTo(""));
		assertThat(js.getString("data.parentOfferName"), equalTo("alpha"));
		assertThat(js.getInt("data.schemeType"), equalTo(1));
		assertThat(js.getInt("data.offerNature"), equalTo(1));
		assertThat(js.getDouble("data.offerValue"), equalTo(0.0));
		assertThat(js.getString("data.smsDesc"), equalTo("NA"));
		assertThat(js.getInt("data.offerTypeId"), equalTo(1));
		assertThat(js.getInt("data.parentOfferId"), equalTo(0));
		assertThat(js.getInt("data.isParent"), equalTo(1));
		assertThat(js.getInt("data.outletId"), equalTo(0));

		mapper = new ObjectMapper();
		OfferPromotionModel offerResponse = mapper.readValue(responseBody, OfferPromotionModel.class);
		System.out.println("Status: " + offerResponse.getStatus());
		System.out.println("Message: " + offerResponse.getMessage());

		// Fetch values from the nested OfferData object
		OfferPromotionHeader offerData = offerResponse.getData();
		System.out.println("Family ID: " + offerData.getFamilyId());
		System.out.println("Family Name: " + offerData.getFamilyName());
		System.out.println("Offer Name: " + offerData.getOfferName());
		System.out.println("Offer ID: " + offerData.getOfferId());
		System.out.println("Family Description: " + offerData.getFamilyDesc());
		System.out.println("Apply Claim: " + offerData.getApplyClaim());
		System.out.println("Family Type: " + offerData.getFamilyType());
		System.out.println("Family On: " + offerData.getFamilyOn());
		System.out.println("Apply Span: " + offerData.getApplySpan());
		System.out.println("Product Pack Type: " + offerData.getProductPackType());
		System.out.println("Offer Pack Type: " + offerData.getOfferPackType());
		System.out.println("Item UOM Wise Offer: " + offerData.getItemUomWiseOffer());
		System.out.println("Offer On Each Item: " + offerData.getOfferOnEachItem());
		System.out.println("Offer On MRP: " + offerData.getOfferOnMrp());
		System.out.println("Batch Wise Offer: " + offerData.getBatchWiseOffer());
		System.out.println("Block Sales Return: " + offerData.getBlockSalesReturn());
		System.out.println("Allow Max Quantity: " + offerData.getAllowMaxQuantity());
		System.out.println("Vertical Name: " + offerData.getVerticalName());
		System.out.println("Child Offer Name: " + offerData.getChildOfferName());
		System.out.println("Parent Offer Name: " + offerData.getParentOfferName());
		System.out.println("Scheme Type: " + offerData.getSchemeType());
		System.out.println("Offer Nature: " + offerData.getOfferNature());
		System.out.println("Offer Value: " + offerData.getOfferValue());
		System.out.println("SMS Description: " + offerData.getSmsDesc());
		System.out.println("Offer Type ID: " + offerData.getOfferTypeId());
		System.out.println("Parent Offer ID: " + offerData.getParentOfferId());
		System.out.println("Is Parent: " + offerData.getIsParent());
		System.out.println("Outlet ID: " + offerData.getOutletId());

		mapper = new ObjectMapper();
		node = mapper.readTree(new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\schema.json"));
		JsonSchemaFactory factory = JsonSchemaFactory.byDefault();
		JsonSchema sch = factory.getJsonSchema(node);

		node = mapper.readTree(responseBody);
		// Validate JSON
		ProcessingReport report = sch.validate(node);

		// Check for validation success
		if (report.isSuccess()) {
			System.out.println("JSON is valid.");
		} else {
			System.out.println("JSON is invalid: " + report);
		}

	}

	private JSONObject generateExpectedJsonPayload() {
		// This is where you generate your JSON payload.
		// For demonstration, we will return a sample payload.
		JSONObject payload = new JSONObject();
		payload.put("status", "success");
		payload.put("message", "Offer Name : alpha  updated  successfully.");
		payload.put("data", 176);
		return payload;
	}

	private static String getDayName(int dayNumber) {
		switch (dayNumber) {
		case 1:
			return "Sunday";
		case 2:
			return "Monday";
		case 3:
			return "Tuesday";
		case 4:
			return "Wednesday";
		case 5:
			return "Thursday";
		case 6:
			return "Friday";
		case 7:
			return "Saturday";
		default:
			return "";
		}
	}

	private static JSONObject createCustomerType(int customerTypeId, String customerTypeName) {
		JSONObject customerType = new JSONObject();
		customerType.put("customerTypeId", customerTypeId);
		customerType.put("isApplicable", 0);
		customerType.put("customerTypeName", customerTypeName);
		return customerType;
	}

	private static JSONObject createOutletModel(int outletId, String outletName, String areaName, String vatAreaName,
			String toolsConfig) {
		JSONObject outlet = new JSONObject();
		outlet.put("outletId", outletId);
		outlet.put("outletName", outletName);
		outlet.put("confirmation", 1);
		outlet.put("status", 1);
		outlet.put("sendOutlet", 1);
		outlet.put("areaName", areaName);
		outlet.put("vatAreaName", vatAreaName);
		outlet.put("toolsConfig", toolsConfig);
		return outlet;
	}

	@Test
	public void updateRequestHandling() throws JsonProcessingException {

		// Step 2.1: Create and initialize the Product object
		ProductGroupingModel product = new ProductGroupingModel();
		product.setProductType("K");
		product.setProductName("CHOCOLATE ITEM 153");
		product.setProductQty("1");
		product.setMappingStatus(0);
		product.setBasicCost("0");
		product.setSellingPrice("0");
		product.setMpCode("1");
		product.setMpItemCode("56");

		// Create MainItem list and add the item
		MainItem mainItem = new MainItem();
		mainItem.setItemName("APR16");
		mainItem.setItemCode("98");
		mainItem.setActualItemQty(360);
		mainItem.setConversionType("GM");
		mainItem.setConversionUnit("12");
		mainItem.setItemQty(30);
		mainItem.setHqConvCode("2");

		List<MainItem> mainItems = new ArrayList<>();
		mainItems.add(mainItem);
		product.setMainItems(mainItems);

		// Step 2.2: Serialize the product object to JSON
		mapper = new ObjectMapper();
		requestPayload = mapper.writeValueAsString(product);
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("itemgrouping/saveitemgrouping"); // Change

		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		mainItem.setItemQty(50); // Update the item quantity
		requestPayload = mapper.writeValueAsString(product); // Serialize again

		// Step 2.6: Make the PUT request to update the product
		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("itemgrouping/saveitemgrouping"); // Change

		// Print the response after updating
		System.out.println("Response after update: " + response.asString());

	}

	@Test
	public void queryParamAssertionsValidations() {

		QueryParameter queryParameter = new QueryParameter("1");

		// Construct the complete URL with the query parameter
		String apiUrl = RestAssured.baseURI.replace("/rest/", "/") + "api/listvalues?q=catID=="
				+ queryParameter.getCatID();
		System.out.println(apiUrl);

		response = RestAssured.given().header("Cookie", getAuthCookieID()).header("Content-Type", "application/json")
				.when().get(apiUrl).then().statusCode(200).contentType("application/json").extract().response();

		if (response.getStatusCode() == 200) {
			String jsonResponse = response.asString();
			System.out.println("Response: " + jsonResponse);

			JsonPath jsonPath = new JsonPath(response.body().asPrettyString());

			// Validate common fields
			validateField(jsonPath, "count", 22);
			validateField(jsonPath, "total_records", 22);
			validateField(jsonPath, "current_page", 1);
			validateField(jsonPath, "per_page", 50);
			validateField(jsonPath, "total_pages", 1);
			System.out.println(jsonPath.getList("listvalues"));

			// Assert list values
			assertListValues(jsonPath.getList("listvalues"));
		} else {
			System.out.println("Request failed with status code: " + response.getStatusCode());
		}
	}

	// Helper method to validate fields and assert their values
	private void validateField(JsonPath jsonPath, String fieldName, int expectedValue) {
		if (jsonPath.get(fieldName) != null) {
			int actualValue = jsonPath.getInt(fieldName);
			assert actualValue == expectedValue
					: "Expected " + fieldName + " to be " + expectedValue + ", but got " + actualValue;
		} else {
			System.out.println("Field '" + fieldName + "' is missing from the response.");
		}
	}

	// Helper method to assert list values
	private void assertListValues(List<Map<String, Object>> listValues) {
		if (listValues == null) {
			System.out.println("Field 'listvalues' is missing from the response.");
			return;
		}

		for (int i = 0; i < listValues.size(); i++) {
			Map<String, Object> listValue = listValues.get(i);
			Integer listID = (Integer) listValue.get("listID");
			Integer catID = (Integer) listValue.get("catID");
			String listName = (String) listValue.get("listName");

			if (listID != null && catID != null && listName != null) {
				if (listID >= 3 && listID <= 6) {
					continue; // Skip these IDs
				}
				assertListValue(listID, catID, listName);
			} else {
				System.out.println("Missing fields in the listvalues[" + i + "] response.");
			}
		}
	}

	// Helper method to assert list values based on listID
	private void assertListValue(Integer listID, Integer catID, String listName) {
		switch (listID) {
		case 1:
			assert listID == 1 : "Expected listID to be 1";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("SOAP") : "Expected listName to be 'SOAP', but got " + listName;
			break;
		case 2:
			assert listID == 2 : "Expected listID to be 2";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("DETTOL") : "Expected listName to be 'DETTOL', but got " + listName;
			break;
		case 7:
			assert listID == 7 : "Expected listID to be 7";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 1") : "Expected listName to be 'LIST 1', but got " + listName;
			break;
		case 8:
			assert listID == 8 : "Expected listID to be 8";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 2") : "Expected listName to be 'LIST 2', but got " + listName;
			break;
		case 9:
			assert listID == 9 : "Expected listID to be 9";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 3") : "Expected listName to be 'LIST 3', but got " + listName;
			break;
		case 10:
			assert listID == 10 : "Expected listID to be 10";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LISt 4") : "Expected listName to be 'LISt 4', but got " + listName;
			break;
		case 11:
			assert listID == 11 : "Expected listID to be 11";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LISt 5") : "Expected listName to be 'LISt 5', but got " + listName;
			break;
		case 12:
			assert listID == 12 : "Expected listID to be 12";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LISt 6") : "Expected listName to be 'LISt 6', but got " + listName;
			break;
		case 13:
			assert listID == 13 : "Expected listID to be 13";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LISt 7") : "Expected listName to be 'LISt 7', but got " + listName;
			break;
		case 14:
			assert listID == 14 : "Expected listID to be 14";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 8") : "Expected listName to be 'LIST 8', but got " + listName;
			break;
		case 15:
			assert listID == 15 : "Expected listID to be 15";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 9") : "Expected listName to be 'LIST 9', but got " + listName;
			break;
		case 16:
			assert listID == 16 : "Expected listID to be 16";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 10") : "Expected listName to be 'LIST 10', but got " + listName;
			break;
		case 17:
			assert listID == 17 : "Expected listID to be 17";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 11") : "Expected listName to be 'LIST 11', but got " + listName;
			break;
		case 18:
			assert listID == 18 : "Expected listID to be 18";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 12") : "Expected listName to be 'LIST 12', but got " + listName;
			break;
		case 19:
			assert listID == 19 : "Expected listID to be 19";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 13") : "Expected listName to be 'LIST 13', but got " + listName;
			break;
		case 20:
			assert listID == 20 : "Expected listID to be 20";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 14") : "Expected listName to be 'LIST 14', but got " + listName;
			break;
		case 21:
			assert listID == 21 : "Expected listID to be 21";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 15") : "Expected listName to be 'LIST 15', but got " + listName;
			break;
		case 22:
			assert listID == 22 : "Expected listID to be 22";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 16") : "Expected listName to be 'LIST 16', but got " + listName;
			break;
		case 23:
			assert listID == 23 : "Expected listID to be 23";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 17") : "Expected listName to be 'LIST 17', but got " + listName;
			break;
		case 24:
			assert listID == 24 : "Expected listID to be 24";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LISt 18") : "Expected listName to be 'LIST 18', but got " + listName;
			break;
		case 25:
			assert listID == 25 : "Expected listID to be 25";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIst 19") : "Expected listName to be 'LIST 19', but got " + listName;
			break;
		case 26:
			assert listID == 26 : "Expected listID to be 26";
			assert catID == 1 : "Expected catID to be 1";
			assert listName.equals("LIST 20") : "Expected listName to be 'LIST 20', but got " + listName;
			break;
		default:
			System.out.println("No assertions for listID: " + listID);
		}

	}

	@Test
	public void updateRecordsTest() throws JsonProcessingException {

		OfferRequestModel offerRequest = new OfferRequestModel();

		// Set values for the OfferRequest object
		offerRequest.setMode("ADD");

		// Create and set OfferScheduleGetModel
		OfferScheduleGetModel offerScheduleGetModel = new OfferScheduleGetModel();
		offerScheduleGetModel.setLoyaltySlab(0);
		offerScheduleGetModel.setIsCustCatOff(0);
		offerScheduleGetModel.setnCustomers(0);
		offerScheduleGetModel.setOfferSalesPeriod(0);
		offerScheduleGetModel.setSalesPeriodMin("2024-10-18T08:25:47.153Z");
		offerScheduleGetModel.setLoyaltyPoint(0);
		offerScheduleGetModel.setSalesPeriodFrom("");
		offerScheduleGetModel.setCustomerType(0);
		offerScheduleGetModel.setHappyDays(0);
		offerScheduleGetModel.setEndDay(0);
		offerScheduleGetModel.setOfferForFirstNCustomers(0);
		offerScheduleGetModel.setSalesPeriodTo("");
		offerScheduleGetModel.setOfferToDate("2024-10-20 13:55:47");
		offerScheduleGetModel.setStartDay(0);
		offerScheduleGetModel.setHappyHours(0);
		offerScheduleGetModel.setOfferPeriod(1);
		offerScheduleGetModel.setHappyDates(0);
		offerScheduleGetModel.setOverrideOffer(0);
		offerScheduleGetModel.setOfferFromDate("2024-10-19 13:55:47");
		offerScheduleGetModel.setHappyHourUniqueIndex(0);
		offerScheduleGetModel.setEveryNBill(0);
		offerScheduleGetModel.setOfferOnNextShopping(0);
		offerScheduleGetModel.setApplyForCust(0);

		// Set EveryNBillDetails
		List<EveryNBillDetail> everyNBillDetails = new ArrayList<>();
		EveryNBillDetail everyNBillDetail = new EveryNBillDetail();
		everyNBillDetail.setOnEvery(0);
		everyNBillDetail.setnBillNumber(0);
		everyNBillDetails.add(everyNBillDetail);
		offerScheduleGetModel.setEveryNBillDetails(everyNBillDetails);

		// Set HappyDayDetails
		List<HappyDayDetail> happyDayDetails = new ArrayList<>();
		for (int i = 1; i <= 7; i++) {
			HappyDayDetail happyDayDetail = new HappyDayDetail();
			happyDayDetail.setDayName(getDayNames(i));
			happyDayDetail.setDayNumber(i);
			happyDayDetail.setDayStatus(0);
			happyDayDetails.add(happyDayDetail);
		}
		offerScheduleGetModel.setHappyDayDetails(happyDayDetails);

		// Set CustomerTypeDetails
		List<CustomerTypeDetail> customerTypeDetails = new ArrayList<>();
		String[] customerTypeNames = { "DEFAULT", "Normal", "AAA", "CUST TYPE RE" };
		for (int i = 0; i < customerTypeNames.length; i++) {
			CustomerTypeDetail customerTypeDetail = new CustomerTypeDetail();
			customerTypeDetail.setCustomerTypeId(i);
			customerTypeDetail.setCustomerTypeName(customerTypeNames[i]);
			customerTypeDetail.setIsApplicable(0);
			customerTypeDetails.add(customerTypeDetail);
		}
		offerScheduleGetModel.setCustomerTypeDetails(customerTypeDetails);

		// Set HappyHourDetails
		List<HappyHourDetail> happyHourDetails = new ArrayList<>();
		HappyHourDetail happyHourDetail = new HappyHourDetail();
		happyHourDetail.setUniqueIndex(0);
		happyHourDetail.setHappyHourFrom("00:00");
		happyHourDetail.setHappyHourTo("00:00");
		happyHourDetails.add(happyHourDetail);
		offerScheduleGetModel.setHappyHourDetails(happyHourDetails);

		// Set OfferScheduleGetModel to OfferRequest
		offerRequest.setOfferScheduleGetModel(offerScheduleGetModel);

		// Create and set OfferOutletSpecificHdrModel
		OfferOutletSpecificHdrModel offerOutletSpecificHdrModel = new OfferOutletSpecificHdrModel();
		List<OfferOutletSpecificModel> outletModels = new ArrayList<>();
		outletModels.add(createOutletModel("ARUN SUPERMARKET", 101));
		outletModels.add(createOutletModel("DHEVA SUPERMARKET", 102));
		offerOutletSpecificHdrModel.setOfferOutletSpecificModels(outletModels);
		offerRequest.setOfferOutletSpecificHdrModel(offerOutletSpecificHdrModel);

		// Set OfferProductsRequestModel and OfferIssuesRequestModel (empty for now)
		OfferProductsRequestModel offerProductsRequestModel = new OfferProductsRequestModel();
		offerRequest.setOfferProductsRequestModel(offerProductsRequestModel);

		OfferIssuesRequestModel offerIssuesRequestModel = new OfferIssuesRequestModel();
		offerRequest.setOfferIssuesRequestModel(offerIssuesRequestModel);

		OfferCustCatHdrModel offerCustCatHdrModel = new OfferCustCatHdrModel();

		offerRequest.setOfferCustCatHdrModel(offerCustCatHdrModel);

		// Create and set OfferBillGridModel
		OfferBillGridModel offerBillGridModel = new OfferBillGridModel();
		offerBillGridModel.setOfferExtraQty(0);
		offerBillGridModel.setOfferExtraCondition(1);
		offerRequest.setOfferBillGridModel(offerBillGridModel);

		OfferCustomersHdrModel offerCustomersHdrModel = new OfferCustomersHdrModel();

		offerRequest.setOfferCustomersHdrModel(offerCustomersHdrModel);

		// Create and set OfferPromotionModel
		OfferPromotionModelData offerPromotionModel = new OfferPromotionModelData();
		offerPromotionModel.setOfferOnEachItem(1);
		offerPromotionModel.setFamilyDesc("Buy X and Y and get N % discount offer on X");
		offerPromotionModel.setBatchWiseOffer(0);
		offerPromotionModel.setFamilyType("Dis %");
		offerPromotionModel.setIsParent(1);
		offerPromotionModel.setOfferName("IOS16MODELDISCOUNT");
		offerPromotionModel.setBlockSalesReturn(0);
		offerPromotionModel.setSchemeType(1);
		offerPromotionModel.setSmsDesc("");
		offerPromotionModel.setOfferOnMrp(0);
		offerPromotionModel.setOfferPackType(1);
		offerPromotionModel.setFamilyId(5);
		offerPromotionModel.setOfferTypeId(1);
		offerPromotionModel.setVerticalName("SUPER MARKET");
		offerPromotionModel.setOfferNature(1);
		offerPromotionModel.setFamilyName("Item - Disc %");
		offerPromotionModel.setItemUomWiseOffer(0);
		offerPromotionModel.setAllowMaxQuantity(0);
		offerPromotionModel.setOfferId(166);
		offerPromotionModel.setProductPackType(1);
		offerPromotionModel.setApplySpan(1);
		offerRequest.setOfferPromotionModel(offerPromotionModel);

		mapper = new ObjectMapper();

		// Convert OfferRequest to JSON
		requestPayload = mapper.writeValueAsString(offerRequest);
		System.out.println("Serialized JSON:\n" + requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/save"); // Change

		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		if (response.getStatusCode() != 200) {
			// Log or throw an error based on your testing framework
			throw new RuntimeException(
					"Failed: HTTP error code: " + response.getStatusCode() + ", Response: " + responseBody);
		}

		// Deserialize the JSON string into a Response object
		ResponseBodyDataCon addMode = mapper.readValue(responseBody, ResponseBodyDataCon.class);

		fetchAndPrintProductDetails("Before Update - In ADD MODE", addMode);
		String nodebeforeupdate = mapper.writeValueAsString(offerRequest);
		JsonNode beforeUpdateNode = mapper.readTree(nodebeforeupdate);

		offerRequest.setMode("UPDATE"); // Change ADD to UPDATE
		offerPromotionModel.setOfferName("ACCORD");

		requestPayload = mapper.writeValueAsString(offerRequest);
		System.out.println("Serialized JSON:\n" + requestPayload);
		String nodeafterupdate = mapper.writeValueAsString(offerRequest);
		JsonNode afterUpdateNode = mapper.readTree(nodeafterupdate);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("offer/save"); // Change

		System.out.println("Response Status Code: " + response.getStatusCode());
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		// Deserialize the JSON string into a Response object
		ResponseBodyDataCon updatedata = mapper.readValue(responseBody, ResponseBodyDataCon.class);
		fetchAndPrintProductDetails("After Update - In UPDATE MODE", updatedata);

		if (beforeUpdateNode.equals(afterUpdateNode)) {
			System.out.println("Both JSON objects are equal.");
		} else {
			System.out.println("JSON objects are different.");
			// Optional: Print differences
			compareJsonNodes(beforeUpdateNode, afterUpdateNode);
		}

	}

	private void compareJsonNodes(JsonNode beforeUpdateNode, JsonNode afterUpdateNode) {
		if (!beforeUpdateNode.equals(afterUpdateNode)) {
			System.out.println("Differences between before and after update:");

			beforeUpdateNode.fieldNames().forEachRemaining(fieldName -> {
				JsonNode beforeValue = beforeUpdateNode.get(fieldName);
				JsonNode afterValue = afterUpdateNode.get(fieldName);

				// Recursively handle nested JsonNode objects
				if (beforeValue.isObject() && afterValue.isObject()) {
					System.out.println("Nested Field: " + fieldName);
					compareJsonNodes(beforeValue, afterValue);
				} else if (!beforeValue.equals(afterValue)) {
					System.out.println("Field: " + fieldName);
					System.out.println("Before Update: " + beforeValue);
					System.out.println("After Update: " + afterValue);
				}
			});
		}

	}

	private void fetchAndPrintProductDetails(String state, ResponseBodyDataCon rbd) {

		System.out.println(state + ":");
		// Fetch values using getters
		String status = rbd.getStatus();
		String message = rbd.getMessage();
		int data = rbd.getData();

		System.out.println("Before Updation - ADD MODE");
		System.out.println("Status: " + status);
		System.out.println("Message: " + message);
		System.out.println("Data: " + data);
		System.out.println("---------------------------------");

	}

	private OfferOutletSpecificModel createOutletModel(String outletName, int outletId) {
		OfferOutletSpecificModel model = new OfferOutletSpecificModel();
		model.setOutletName(outletName);
		model.setAreaName("NA");
		model.setSendOutlet(1);
		model.setOutletId(outletId);
		model.setToolsConfig("tools" + outletId);
		model.setVatAreaName("CHENNAI");
		model.setConfirmation(1);
		model.setStatus(1);
		return model;
	}

	private String getDayNames(int dayNumber) {
		switch (dayNumber) {
		case 1:
			return "Sunday";
		case 2:
			return "Monday";
		case 3:
			return "Tuesday";
		case 4:
			return "Wednesday";
		case 5:
			return "Thursday";
		case 6:
			return "Friday";
		case 7:
			return "Saturday";
		default:
			return "";
		}

	}

	@Test
	public void hashMapToJson() {
		Map<String, Object> jsonMap = new HashMap<>();

		// Add key-value pairs
		jsonMap.put("buttonCaption", "Save and Send");
		jsonMap.put("targetOutletId", 101);
		jsonMap.put("shipToOutletId", 101);
		jsonMap.put("locationId", "1");
		jsonMap.put("expiryDate", "2572-05-26");
		jsonMap.put("poDate", "22/10/2024");
		jsonMap.put("deliveryDate", "2298-08-07");
		jsonMap.put("supplierId", "1N60000011");
		jsonMap.put("poRemarks", "Testing-123");
		jsonMap.put("poType", "All");
		jsonMap.put("categoryId", 0);
		jsonMap.put("freightCharge", 0);
		jsonMap.put("cashDiscPerc", "0");
		jsonMap.put("cashDiscAmount", 0);
		jsonMap.put("cessAmount", 0);
		jsonMap.put("cessPerc", 0);
		jsonMap.put("edCessAmount", 0);
		jsonMap.put("edCessPerc", 0);
		jsonMap.put("addiEdCessAmount", 0);
		jsonMap.put("addiEdCessPerc", 0);
		jsonMap.put("exciseDutyAmount", 0);
		jsonMap.put("exciseDutyPerc", 0);
		jsonMap.put("packAmount", 0);
		jsonMap.put("extraCessAmount", 0);
		jsonMap.put("poNo", "");
		jsonMap.put("poAmount", 200);

		// Create itemDetails Array
		List<Map<String, Object>> itemDetails = new ArrayList<>();
		Map<String, Object> item = new HashMap<>();
		item.put("cp_id", 0);
		item.put("itemCode", 51);
		item.put("costPrice", 20);
		item.put("uomQty", 10);
		item.put("uomType", "Unit");
		item.put("convFactor", 1);
		item.put("purchaseDiscPerc", 0);
		item.put("purchaseDiscAmount", 0);
		item.put("sellingPrice", 40);
		item.put("mrp", 60);
		item.put("freeQty", 0);
		item.put("tax", 0);
		item.put("taxAmount", 0);
		item.put("amount", 200);
		item.put("surchargePerc", 0);
		item.put("surchargeAmount", 0);
		item.put("additionalTaxPerc", 0);
		item.put("additionalTaxAmount", 0);
		item.put("cessPerc", 0);
		item.put("cessAmount", 0);
		item.put("edCessPerc", 0);
		item.put("edCessAmount", 0);
		item.put("addiEdCessPerc", 0);
		item.put("addiEdCessAmount", 0);
		item.put("extraCessAmount", 0);
		item.put("exciseDutyPerc", 0);
		item.put("exciseDutyAmount", 0);
		item.put("packAmount", 0);
		item.put("formulaId", 0);
		item.put("combinationId", "COMBID");
		item.put("saletaxPerc", 0);
		item.put("cpFreightCharge", 0);
		item.put("orderQty", 10);
		item.put("cashDiscAmount", 0);
		item.put("margin", 0);
		item.put("netOrderRate", 200);
		item.put("gstTaxCode", 0);

		// Add item to itemDetails list
		itemDetails.add(item);

		// Add itemDetails to the main map
		jsonMap.put("itemDetails", itemDetails);

		// Add empty storeAllocation array
		jsonMap.put("storeAllocation", new ArrayList<>());

		// Convert HashMap to JSON String using Jackson ObjectMapper
		try {
			mapper = new ObjectMapper();
			requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonMap);
			System.out.println(requestPayload);

			response = RestAssured.given().log().all().header("Content-Type", "application/json")
					.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchase/raisePO"); // Change

			System.out.println("Response Status Code: " + response.getStatusCode());
			responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);

			PurchaseOrderResponse poResponse = mapper.readValue(responseBody, PurchaseOrderResponse.class);

			// Fetch all values using getter methods
			System.out.println("PO Amount: " + poResponse.getPoAmount());
			System.out.println("Supplier ID: " + poResponse.getSupplierId());
			System.out.println("Cash Discount Amount: " + poResponse.getCashDiscAmount());
			System.out.println("PO Remarks: " + poResponse.getPoRemarks());
			System.out.println("Target Outlet ID: " + poResponse.getTargetOutletId());
			System.out.println("Expiry Date: " + poResponse.getExpiryDate());
			System.out.println("Cash Discount Percentage: " + poResponse.getCashDiscPerc());
			System.out.println("PO No: " + poResponse.getPoNo());
			System.out.println("Status: " + poResponse.getStatus());
			System.out.println("Status Code: " + poResponse.getStatusCode());
			System.out.println("Message: " + poResponse.getMessage());
			System.out.println("Store Allocation: " + poResponse.getStoreAllocation());

			// Fetch item details
			for (ItemDetailsModelResponse itemresmodel : poResponse.getItemDetails()) {
				System.out.println("Item Code: " + itemresmodel.getItemCode());
				System.out.println("Purchase Discount Percentage: " + itemresmodel.getPurchaseDiscPerc());
				System.out.println("Purchase Discount Amount: " + itemresmodel.getPurchaseDiscAmount());
				System.out.println("UOM Quantity: " + itemresmodel.getUomQty());
				System.out.println("UOM Type: " + itemresmodel.getUomType());
				System.out.println("Cost Price: " + itemresmodel.getCostPrice());
				System.out.println("Order Rate: " + itemresmodel.getOrderRate());
				System.out.println("Order Quantity: " + itemresmodel.getOrderQty());
				System.out.println("Conversion Factor: " + itemresmodel.getConvFactor());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void contentTypeSerialDeserial() throws JAXBException, JsonMappingException, JsonProcessingException {

		PurchaseOrder po = new PurchaseOrder();
		po.setButtonCaption("Save and Send");
		po.setTargetOutletId(101);
		po.setShipToOutletId(101);
		po.setLocationId("1");
		po.setExpiryDate("2024-10-30");
		po.setPoDate("06/10/2024");
		po.setDeliveryDate("2024-10-07");
		po.setSupplierId("1N60000397");
		po.setPoRemarks("jmn");
		po.setPoType("All");
		po.setCategoryId(0);
		po.setFreightCharge(0);
		po.setCashDiscPerc("0");
		po.setCashDiscAmount(0);
		po.setCessAmount(0);
		po.setCessPerc(0);
		po.setEdCessAmount(0);
		po.setEdCessPerc(0);
		po.setAddiEdCessAmount(0);
		po.setAddiEdCessPerc(0);
		po.setExciseDutyAmount(0);
		po.setExciseDutyPerc(0);
		po.setPackAmount(0);
		po.setExtraCessAmount(0);
		po.setPoNo("");
		po.setPoAmount(92.7);

		// Create ItemDetails and set fields
		ItemDetail itemDetail = new ItemDetail();
		itemDetail.setCp_id(0);
		itemDetail.setItemCode(991794);
		itemDetail.setCostPrice(9);
		itemDetail.setUomQty(10);
		itemDetail.setUomType("AKILAN");
		itemDetail.setConvFactor(1);
		itemDetail.setPurchaseDiscPerc(0);
		itemDetail.setPurchaseDiscAmount(0);
		itemDetail.setSellingPrice(10);
		itemDetail.setMrp(12);
		itemDetail.setFreeQty(0);
		itemDetail.setTax(3);
		itemDetail.setTaxAmount(2.7);
		itemDetail.setAmount(90);
		itemDetail.setSurchargePerc(0);
		itemDetail.setSurchargeAmount(0);
		itemDetail.setAdditionalTaxPerc(0);
		itemDetail.setAdditionalTaxAmount(0);
		itemDetail.setCessPerc(0);
		itemDetail.setCessAmount(0);
		itemDetail.setEdCessPerc(0);
		itemDetail.setEdCessAmount(0);
		itemDetail.setAddiEdCessPerc(0);
		itemDetail.setAddiEdCessAmount(0);
		itemDetail.setExtraCessAmount(0);
		itemDetail.setExciseDutyPerc(0);
		itemDetail.setExciseDutyAmount(0);
		itemDetail.setPackAmount(0);
		itemDetail.setFormulaId(0);
		itemDetail.setCombinationId("COMBID");
		itemDetail.setSaletaxPerc(3);
		itemDetail.setCpFreightCharge(0);
		itemDetail.setOrderQty(10);
		itemDetail.setCashDiscAmount(0);
		itemDetail.setMargin(100);
		itemDetail.setNetOrderRate(92.7);
		itemDetail.setGstTaxCode(0);

		// Add item detail to PurchaseOrder
		po.setItemDetails(List.of(itemDetail)); // Using List.of for simplicity

		// Initialize storeAllocation with an empty list
		po.setStoreAllocation(new ArrayList<>()); // Initialize to an empty list

		// Serialize to JSON
		mapper = new ObjectMapper();

		requestPayload = serialize(po, "application/json", mapper);
		System.out.println("JSON Output: " + requestPayload);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchase/raisePO"); // Change to your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		String contenttype = response.getContentType();
		System.out.println(contenttype);
		// PurchaseOrderResponse purchaseOrder = mapper.readValue(responseBody,
		// PurchaseOrderResponse.class);
		// String xmlData = serialize(purchaseOrder, "application/xml", mapper);
		// System.out.println("Serialized XML:\n" + xmlData);

		PurchaseOrderResponse poResponse = deserialize(responseBody, PurchaseOrderResponse.class, contenttype, mapper);
		System.out.println("PO Amount: " + poResponse.getPoAmount());
		System.out.println("Supplier ID: " + poResponse.getSupplierId());
		System.out.println("Cash Discount Amount: " + poResponse.getCashDiscAmount());
		System.out.println("PO Remarks: " + poResponse.getPoRemarks());
		System.out.println("Target Outlet ID: " + poResponse.getTargetOutletId());
		System.out.println("Expiry Date: " + poResponse.getExpiryDate());
		System.out.println("Cash Discount Percentage: " + poResponse.getCashDiscPerc());
		System.out.println("PO No: " + poResponse.getPoNo());
		System.out.println("Status: " + poResponse.getStatus());
		System.out.println("Status Code: " + poResponse.getStatusCode());
		System.out.println("Message: " + poResponse.getMessage());
		System.out.println("Store Allocation: " + poResponse.getStoreAllocation());

		// Fetch item details
		for (ItemDetailsModelResponse itemresmodel : poResponse.getItemDetails()) {
			System.out.println("Item Code: " + itemresmodel.getItemCode());
			System.out.println("Purchase Discount Percentage: " + itemresmodel.getPurchaseDiscPerc());
			System.out.println("Purchase Discount Amount: " + itemresmodel.getPurchaseDiscAmount());
			System.out.println("UOM Quantity: " + itemresmodel.getUomQty());
			System.out.println("UOM Type: " + itemresmodel.getUomType());
			System.out.println("Cost Price: " + itemresmodel.getCostPrice());
			System.out.println("Order Rate: " + itemresmodel.getOrderRate());
			System.out.println("Order Quantity: " + itemresmodel.getOrderQty());
			System.out.println("Conversion Factor: " + itemresmodel.getConvFactor());
		}

	}

	public static String serialize(Object object, String contentType, ObjectMapper mapper) throws JAXBException {
		if ("application/json".equals(contentType)) {
			try {
				// JSON serialization using Jackson
				return mapper.writeValueAsString(object);
			} catch (Exception e) {
				throw new RuntimeException("Failed to serialize object to JSON", e);
			}
		} else if ("application/xml".equals(contentType)) {
			// XML serialization using JAXB
			JAXBContext jaxbContext = JAXBContext.newInstance(object.getClass());
			Marshaller marshaller = jaxbContext.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			StringWriter sw = new StringWriter();
			marshaller.marshal(object, sw);
			return sw.toString();
		}
		throw new IllegalArgumentException("Unsupported Content-Type: " + contentType);
	}

	public static <T> T deserialize(String data, Class<T> clazz, String contentType, ObjectMapper mapper)
			throws JAXBException {
		if ("application/json".equals(contentType)) {
			try {
				// JSON deserialization using Jackson
				return mapper.readValue(data, clazz);
			} catch (Exception e) {
				throw new RuntimeException("Failed to deserialize JSON to object", e);
			}
		} else if ("application/xml".equals(contentType)) {
			// XML deserialization using JAXB
			JAXBContext jaxbContext = JAXBContext.newInstance(clazz);
			Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
			StringReader sr = new StringReader(data);

			return clazz.cast(unmarshaller.unmarshal(sr));
		}
		throw new IllegalArgumentException("Unsupported Content-Type: " + contentType);
	}

	@Test
	public void xmlSerializationAndDeserialization() throws JsonProcessingException, JAXBException {

		PurchaseOrderNewItems purchaseOrder = new PurchaseOrderNewItems();

		purchaseOrder.setItemSelection("All");
		purchaseOrder.setPoNo(0);
		purchaseOrder.setDistCode("1N60000011");
		purchaseOrder.setIsDC("");
		purchaseOrder.setIsCST("");
		purchaseOrder.setPurType("VAT");
		purchaseOrder.setIsGST("");
		purchaseOrder.setCstTax("0");
		purchaseOrder.setCategory("0");
		purchaseOrder.setOutletId(101);
		purchaseOrder.setCsvUpload(false);
		purchaseOrder.setItemType(0);

		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(purchaseOrder);

		response = RestAssured.given().log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchaseEntry/items"); // Change to your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);
		String contenttype = response.getContentType();
		System.out.println(contenttype);

		ResponseNewItems purchaseOrderNewItems = mapper.readValue(responseBody, ResponseNewItems.class);
		String xmlData = serialize(purchaseOrderNewItems, "application/xml", mapper);
		// System.out.println("Serialized XML:\n" + xmlData);
		ResponseNewItems poResponse = deserialize(xmlData, ResponseNewItems.class, "application/xml", mapper);

		// Fetch the values using getter methods
		System.out.println("Status: " + poResponse.getStatus());
		System.out.println("Message: " + poResponse.getMessage());

		Data data = poResponse.getData();

		System.out.println("Delivery Date: " + data.getDeliveryDate());
		System.out.println("Expiry Date: " + data.getExpiryDate());
		System.out.println("Terms and Condition: " + data.getTermsAndCondition());
		System.out.println("GST Registration Type: " + data.getGstRegistrationType());
		System.out.println("Calc Extra Cess: " + data.isCalcExtraCess());
		System.out.println("Item Available: " + data.isItemAvailable());

		// Print purchase entry items list
		for (purchaseEntryItemsList item : data.getPurchaseEntryItemsList()) {
			System.out.println("The CP ID is : " + item.getCp_id());
			System.out.println("Item Code: " + item.getItemCode());
			System.out.println("The Item Free Qty is :" + item.getFreeQty());
			System.out.println("Order Rate: " + item.getOrderRate());
			System.out.println("Purchase Discount Percent: " + item.getPurchaseDiscPerc());
			System.out.println("Purchase Discount Amount: " + item.getPurchaseDiscAmount());
			System.out.println("Tax: " + item.getTax());
			System.out.println("Tax Amount: " + item.getTaxAmount());
			System.out.println("Amount: " + item.getAmount());
			System.out.println("Net Order Rate: " + item.getNetOrderRate());
			System.out.println("MRP: " + item.getMrp());
			System.out.println("Selling Price: " + item.getSellingPrice());
			System.out.println("Margin: " + item.getMargin());
			System.out.println("Cash Discount Amount: " + item.getCashDiscAmount());
			System.out.println("Order Quantity: " + item.getOrderQty());
			System.out.println("Freight Charge: " + item.getCpFreightCharge());
			System.out.println("Sale Tax Percent: " + item.getSaletaxPerc());
			System.out.println("Combination ID: " + item.getCombinationId());
			System.out.println("Profit: " + item.getProfit());
			System.out.println("Formula ID: " + item.getFormulaId());
			System.out.println("Surcharge Percent: " + item.getSurchargePerc());
			System.out.println("Surcharge Amount: " + item.getSurchargeAmount());
			System.out.println("Additional Tax Amount: " + item.getAdditionalTaxAmount());
			System.out.println("Additional Tax Percent: " + item.getAdditionalTaxPerc());
			System.out.println("Cess Amount: " + item.getCessAmount());
			System.out.println("Cess Percent: " + item.getCessPerc());
			System.out.println("ED Cess Amount: " + item.getEdCessAmount());
			System.out.println("ED Cess Percent: " + item.getEdCessPerc());
			System.out.println("Additional ED Cess Amount: " + item.getAddiEdCessAmount());
			System.out.println("Additional ED Cess Percent: " + item.getAddiEdCessPerc());
			System.out.println("Extra Cess Amount: " + item.getExtraCessAmount());
			System.out.println("Excise Duty Amount: " + item.getExciseDutyAmount());
			System.out.println("Excise Duty Percent: " + item.getExciseDutyPerc());
			System.out.println("Pack Amount: " + item.getPackAmount());
			System.out.println("UOM Quantity: " + item.getUomQty());
			System.out.println("UOM Type: " + item.getUomType());
			System.out.println("Conversion Factor: " + item.getConvFactor());
			System.out.println("Cost Price: " + item.getCostPrice());
			System.out.println("Temporary Cost Price: " + item.getTempCostPrice());
			System.out.println("GST Tax Code: " + item.getGstTaxCode());
			System.out.println("Item Name: " + item.getItemName());
			System.out.println("Supplier Purchase Type: " + item.getSupPurType());
			System.out.println("Suggested Quantity: " + item.getSuggestedQty());
			System.out.println("UOM Pack Unit: " + item.getUomPackUnit());
			System.out.println("Quantity: " + item.getQty());
			System.out.println("Net Cost: " + item.getNetCost());
			System.out.println("Cost Discount Percent: " + item.getCostDiscPerc());
			System.out.println("Cost Discount Amount: " + item.getCostDiscAmt());
			System.out.println("Open PO: " + item.getOpenPO());
			System.out.println("Decimal Point: " + item.getDecimalPoint());
			System.out.println("Sales Tax: " + item.getSalesTax());
			System.out.println("Net Amount: " + item.getNetAmt());
			System.out.println("Outlet ID: " + item.getOutletId());
			System.out.println("RORD Quantity: " + item.getRordQty());
			System.out.println("Item Max Stock: " + item.getItemMaxStock());
			System.out.println("Combination Margin: " + item.getCombMargin());
			System.out.println("Ingredient: " + item.isIngredient());

		}
		for (PurchaseEntryOpenPO openPO : data.getPurchaseEntryOpenPOList()) {
			System.out.println("Open PO Item Code: " + openPO.getItemCode());
			System.out.println("Open PO Item Name: " + openPO.getItemName());
			System.out.println("Open PO Quantity: " + openPO.getQty());
		}
		for (purchaseOrderReturnHdrList rethdr : data.getPurchaseOrderReturnHdrList()) {
			System.out.println("Purchase Order Return Header: " + rethdr);
		}

	}

	@Test
	public void characterReqEncoding() throws JsonProcessingException {

		PurchaseOrderNewItems purchaseOrder = new PurchaseOrderNewItems();

		purchaseOrder.setItemSelection("All");
		purchaseOrder.setPoNo(0);
		purchaseOrder.setDistCode("1N60000011");
		purchaseOrder.setIsDC("");
		purchaseOrder.setIsCST("");
		purchaseOrder.setPurType("VAT");
		purchaseOrder.setIsGST("");
		purchaseOrder.setCstTax("0");
		purchaseOrder.setCategory("0");
		purchaseOrder.setOutletId(101);
		purchaseOrder.setCsvUpload(false);
		purchaseOrder.setItemType(0);

		mapper = new ObjectMapper();

		requestPayload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(purchaseOrder);
		RestAssured.config = RestAssured.config().sessionConfig(new SessionConfig().sessionIdName("Cookie"));

		/*
		 * RestAssured.config = RestAssured.config()
		 * .encoderConfig(EncoderConfig.encoderConfig().encodeContentTypeAs(
		 * "application/json", ContentType.JSON)); RestAssured.config =
		 * RestAssured.config()
		 * .encoderConfig(EncoderConfig.encoderConfig().defaultContentCharset("US-ASCII"
		 * ));
		 */

		RestAssured.config = RestAssured.config()
				.decoderConfig(DecoderConfig.decoderConfig().defaultContentCharset("UTF-8") // Set default charset for
																							// decoding
						.defaultCharsetForContentType("application/json", "UTF-8")); // Specify charset for JSON content

		RestAssured.config = RestAssuredConfig.config().encoderConfig(
				EncoderConfig.encoderConfig().defaultCharsetForContentType("UTF-16", "application/json"));
		RestAssured.config = RestAssuredConfig.config().encoderConfig(
				EncoderConfig.encoderConfig().appendDefaultContentCharsetToContentTypeIfUndefined(false));
//Tells whether REST Assured should automatically append the content charset to the content-type header if not defined explicitly. 

		RestAssured.config = RestAssured.config()
				.connectionConfig(ConnectionConfig.connectionConfig().closeIdleConnectionsAfterEachResponse());

		RestAssured.config = RestAssured.config()
				.jsonConfig(JsonConfig.jsonConfig().numberReturnType(NumberReturnType.BIG_DECIMAL));

		response = RestAssured.given()
				.config(RestAssuredConfig.config()
						.decoderConfig(DecoderConfig.decoderConfig().contentDecoders(ContentDecoder.DEFLATE)))
				.redirects().max(12).redirects().follow(true).log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("purchaseEntry/items"); // Change to your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

		List<BigDecimal> purchaseEntryItemsListItemCodes = response.jsonPath()
				.getList("data.purchaseEntryItemsList.itemCode", BigDecimal.class);

		if (purchaseEntryItemsListItemCodes == null || purchaseEntryItemsListItemCodes.isEmpty()) {
			System.out.println("No item codes found in purchaseEntryItemsList.");
		} else {
			System.out.println("Item Codes from purchaseEntryItemsList: " + purchaseEntryItemsListItemCodes);
		}

		// Extract itemCode from purchaseEntryOpenPOList
		List<BigDecimal> purchaseEntryOpenPOListItemCodes = response.jsonPath()
				.getList("data.purchaseEntryOpenPOList.itemCode", BigDecimal.class);

		if (purchaseEntryOpenPOListItemCodes == null || purchaseEntryOpenPOListItemCodes.isEmpty()) {
			System.out.println("No item codes found in purchaseEntryOpenPOList.");
		} else {
			System.out.println("Item Codes from purchaseEntryOpenPOList: " + purchaseEntryOpenPOListItemCodes);
		}
	}

	@Test
	public void clientConfiguredRestAssuredTest() throws JsonProcessingException {

		ProductPrice product = new ProductPrice();

		// Initialize values using setter methods
		product.setDistCode("1N60000011");
		product.setProductType("1");
		product.setItemCode(null); // Setting itemCode to null
		product.setIsUomWise(0);

		// Create an ObjectMapper instance for serialization
		mapper = new ObjectMapper();

		requestPayload = mapper.writeValueAsString(product);

		// Print the JSON string
		System.out.println("Serialized JSON: " + requestPayload);

		RestAssured.config = RestAssured.config().httpClient(
				HttpClientConfig.httpClientConfig().httpClientFactory(new HttpClientConfig.HttpClientFactory() {
					@Override
					public CloseableHttpClient createHttpClient() {
						// Use system default HTTP client configuration
						return HttpClients.createSystem(); // Non-deprecated alternative
					}
				}));

		// RestAssured.config = RestAssuredConfig.config()
		// .httpClient(HttpClientConfig.httpClientConfig().reuseHttpClientInstance());

		response = RestAssured.given()
				.config(RestAssuredConfig.config()
						.decoderConfig(DecoderConfig.decoderConfig().contentDecoders(ContentDecoder.DEFLATE)))
				.redirects().max(12).redirects().follow(true).log().all().header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).body(requestPayload).post("trans/supplier-price-master/items"); // Change
																														// to
																														// your
		// endpoint path

		// Print the response status code
		System.out.println("Response Status Code: " + response.getStatusCode());

		// Print the response body for debugging
		responseBody = response.getBody().asString();
		System.out.println("Response Body: " + responseBody);

	}

	@Test
	public void paramConfigTest() {
		int maxRetries = 3; // Maximum number of retries
		int attempt = 0; // Attempt counter

		RestAssured.config = RestAssuredConfig.config().failureConfig(FailureConfig.failureConfig()

		);

		RestAssured.config = RestAssuredConfig.config()
				.paramConfig(ParamConfig.paramConfig().queryParamsUpdateStrategy(UpdateStrategy.REPLACE));

		while (attempt < maxRetries) {
			try {
				response = RestAssured.given().relaxedHTTPSValidation("TLS")
						.config(RestAssuredConfig.config()
								.paramConfig(ParamConfig.paramConfig().replaceAllParameters()))
						.queryParam("outletId", "101").queryParam("distName", "1N60000205").log().all()
						.header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
						.get("purchaseEntry/taxPerc");

				// Validate response
				if (response.statusCode() == 200) {
					System.out.println("Request succeeded: " + response.body().asString());
					break; // Exit loop on success
				} else {
					System.err.println("Unexpected status code: " + response.statusCode());
				}
			} catch (Exception e) {
				System.err.println("Attempt " + (attempt + 1) + " failed: " + e.getMessage());
			}

			attempt++;
			if (attempt < maxRetries) {
				try {
					Thread.sleep((long) Math.pow(2, attempt) * 100); // Exponential backoff
				} catch (InterruptedException ie) {
					Thread.currentThread().interrupt(); // Restore interrupted status
				}
			}
		}
		if (response != null && response.statusCode() == 200) {
			String responseBody = response.getBody().asString();
			System.out.println("Response Body: " + responseBody);
			mapper = new ObjectMapper();
			try {
				// Deserialize JSON into POJO
				GSTRoot gstRoot = mapper.readValue(responseBody, GSTRoot.class);

				// Fetch and print values using Getter methods
				System.out.println("Status: " + gstRoot.getStatus());
				System.out.println("Message: " + gstRoot.getMessage());

				// Fetching the list of data
				for (GSTData gstData : gstRoot.getData()) {
					System.out.println("GST: " + gstData.getGst());
					System.out.println("Tax Description: " + gstData.getTaxDesc());
					System.out.println("SC: " + gstData.getSc());
					System.out.println("Tax Code: " + gstData.getTaxCode());
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			System.err.println("Max retries reached or no valid response. Exiting.");
		}
	}

	@Test
	public void failureEventTriggerListenerEvenOnEndPoint() {
		ResponseValidationFailureListener logOnFailure = (reqSpec, respSpec, resp) -> {
			System.err.println("Test failed! Status code was: " + resp.statusCode());
			System.err.println("Response body: " + resp.body().asString());
		};

		// RestAssured.config = RestAssured.config()
		// .failureConfig(FailureConfig.failureConfig().with().failureListeners(logOnFailure));
		RestAssured.config = RestAssuredConfig.config().sslConfig(SSLConfig.sslConfig().allowAllHostnames());
		response = RestAssured.given()
				.config(RestAssuredConfig.config()
						.failureConfig(FailureConfig.failureConfig().with().failureListeners(logOnFailure)))
				.queryParam("offerName", "").header("Content-Type", "application/json")
				.header("Cookie", getAuthCookieID()).log().all().when().get("offer/parent-offer").then().statusCode(200)
				.body("status", equalTo("success")).body("message", equalTo("Success")).rootPath("data")
				.body("[0].offerId", notNullValue()) // Check that the first offer has an "offerId"
				.body("[0].offerName", notNullValue()) // Check that the first offer has an "offerName"
				.body("[1].offerId", notNullValue()) // Check that the second offer has an "offerId"
				.body("[1].offerName", notNullValue()) // Check that the second offer has an "offerName"
				.body("[0].offerName", containsString("KJKHHHJHJHKJKHHHJHJHJHJHJNJBNKNKNKNKNKNJKHNJKBJBJBJNJMNJMBJM")) // Validate
																														// specific
																														// offerName
																														// in
																														// the
																														// first
																														// object
				.body("[1].offerName", containsString("ITEM DSIC AMT SYST")).extract().response();
		System.out.println("Request succeeded: " + response.body().asString());
		mapper = new ObjectMapper();
		try {
			// Deserialize JSON into POJO
			ApiResponse apiResponse = mapper.readValue(response.body().asString(), ApiResponse.class);

			// Fetch and print values using Getter methods
			System.out.println("Status: " + apiResponse.getStatus());
			System.out.println("Message: " + apiResponse.getMessage());

			// Fetching the list of offers
			for (OfferModel offer : apiResponse.getData()) {
				System.out.println("Offer ID: " + offer.getOfferId());
				System.out.println("Offer Name: " + offer.getOfferName());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void urlEncodingForm() throws UnsupportedEncodingException {

		String baseUrl = "purchaseEntry/taxPerc";

		// Parameters to encode
		String outletId = "101"; // This does not need encoding, but it's good practice
		String distName = "1N60000011"; // This does not need encoding, but it's good practice

		// Construct the full URL
		String url = String.format("%s?outletId=%s&distName=%s", baseUrl,
				URLEncoder.encode(outletId, StandardCharsets.UTF_8.toString()),
				URLEncoder.encode(distName, StandardCharsets.UTF_8.toString()));
		response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.get(url);
		responseBody = response.body().asPrettyString();
		System.out.println(responseBody);
		mapper = new ObjectMapper();
		try {
			// Deserialize JSON into POJO
			GSTRoot gstRoot = mapper.readValue(responseBody, GSTRoot.class);

			// Fetch and print values using Getter methods
			System.out.println("Status: " + gstRoot.getStatus());
			System.out.println("Message: " + gstRoot.getMessage());

			// Fetching the list of data
			for (GSTData gstData : gstRoot.getData()) {
				System.out.println("GST: " + gstData.getGst());
				System.out.println("Tax Description: " + gstData.getTaxDesc());
				System.out.println("SC: " + gstData.getSc());
				System.out.println("Tax Code: " + gstData.getTaxCode());
				
			}
			
			 Path filePath = Paths.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\objectMapperJackson\\expectedjsondataVerification.json");
	            byte[] fileBytes = Files.readAllBytes(filePath);  // Read file as bytes
	            String content = new String(fileBytes);  // Convert bytes to string
	            System.out.println(content);
			
			Map<String, Object> map1 = jsonToMap(content);
            Map<String, Object> map2 = jsonToMap(responseBody);
            boolean areEqual = map1.equals(map2);
	        System.out.println("Are JSON objects equal? " + areEqual); 

            // Compare the two maps
           // boolean areEqual = areJsonObjectsEqual(map1, map2);
         //   System.out.println("Are JSON objects equal? " + areEqual);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	 public static Map<String, Object> jsonToMap(String json) throws IOException {
	        ObjectMapper objectMapper = new ObjectMapper();
	        return objectMapper.readValue(json, new TypeReference<Map<String, Object>>() {
	        });
	    }
	 public static boolean areJsonObjectsEqual(Map<String, Object> map1, Map<String, Object> map2) {
	        return new TreeMap<>(map1).equals(new TreeMap<>(map2));
	    }

}
