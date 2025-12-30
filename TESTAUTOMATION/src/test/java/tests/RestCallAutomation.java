package tests;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookiePolicy;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.nio.file.Files;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

import org.apache.commons.io.FileUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.HttpMultipartMode;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.impl.client.BasicResponseHandler;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import POJO.ProductDetails;
import POJOCLASS.ItemModel;
import POJOCLASS.Uom;
import io.restassured.path.json.JsonPath;
import jsondeserialization.ItemDetailsData;

import kong.unirest.core.JsonNode;
import kong.unirest.core.Unirest;
import kong.unirest.core.UnirestException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import pojoclasses.ApiResponse;
import pojoclasses.ItemConvData;
import pojoclasses.ItemData;
import pojoclasses.PriceLevelDtl;
import pojoclasses.RequestDataJson;
import pojoclasses.Root;

public class RestCallAutomation {

	public String getCookieID() {
		return "JSESSIONID=9F6F33937C8B4CDB19EE9C6D8A813A53.jvm1;";

	}

	@Test
	public void saveOffer() throws IOException {

		File f = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\ReqBody.json");

		OkHttpClient client = new OkHttpClient.Builder().readTimeout(Duration.ofSeconds(30)) // Set read timeout
				.build();
//ReadTimeOut is the Time To read the resource or the data From the Server in the Given Time specified as a Argument.

		MediaType mediaType = MediaType.parse("application/json");
		RequestBody body = RequestBody.create(f, mediaType);

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/save").post(body)
				.addHeader("Cookie", getCookieID()).build();

		try (Response response = client.newCall(request).execute()) {
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}
			System.out.println("Response code: " + response.code());
			System.out.println("Response body: " + response.body().string());
		}
	}

	@Test
	public void offerHeaderCreation() throws IOException {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer"; // Replace with your API endpoint

		File f = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerCreation.json");
		String content = Files.readString(f.toPath(), StandardCharsets.UTF_8);
		// System.out.println(content);
		try {
			// JSON payload to send in the request body

			kong.unirest.core.HttpResponse<JsonNode> jsonResponse = Unirest.post(url)
					.header("Content-Type", "application/json").header("Cookie", getCookieID()).body(content).asJson();

			int status = jsonResponse.getStatus();
			JsonNode responseBody = jsonResponse.getBody();

			System.out.println("Response Status: " + status);
			System.out.println("Response Body: " + responseBody);

		} catch (UnirestException e) {
			System.err.println("Error making POST request: " + e.getMessage());
		}
	}

	@Test
	public void filterDetailsForFlatOffer() throws IOException {

		String s = "{\r\n" + "    \"screenCode\": \"flatOffer\",\r\n" + "    \"screenName\": \"Flat Offer\",\r\n"
				+ "    \"filterMaxHistory\": 10,\r\n" + "    \"replaceIfExists\": true,\r\n"
				+ "    \"filterInfo\": [\r\n" + "        {\r\n" + "            \"filterValue\": \"1N60000044\",\r\n"
				+ "            \"filterValueDescription\": \"KUMARS EH\",\r\n"
				+ "            \"filterName\": \"Supplier\",\r\n" + "            \"filterCode\": \"supplier\"\r\n"
				+ "        }\r\n" + "    ]\r\n" + "}";
		byte bytes[] = s.getBytes();

		OkHttpClient client = new OkHttpClient.Builder().readTimeout(Duration.ofSeconds(30)) // Set read timeout
				.build();

		MediaType mediaType = MediaType.parse("application/json");
		RequestBody body = RequestBody.create(bytes, mediaType);
//ReadTimeOut is the Time To read the resource or the data From the Server in the Given Time specified as a Argument.

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/hq/filter/flatoffer")
				.post(body).addHeader("Cookie", getCookieID()).build();

		try (Response response = client.newCall(request).execute()) {
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}
			System.out.println("Response code: " + response.code());
			System.out.println("Response body: " + response.body().string());

		}
	}

	@Test
	public void offerOutletDetails() throws IOException, InterruptedException, URISyntaxException {
		URL url = new URL("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/offer-outlet?outletName=");
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.addRequestProperty("Cookie", getCookieID());
		// Set connection timeout to 10 seconds (in milliseconds)
		connection.setConnectTimeout(10000);

		// Set read timeout to 30 seconds (in milliseconds)
		connection.setReadTimeout(30000);

		// Optional: Set request method (GET by default)
		connection.setRequestMethod("GET");

		// Optional: Set request headers if needed
		// connection.setRequestProperty("Content-Type", "application/json");

		// Execute the request
		int responseCode = connection.getResponseCode();
		System.out.println("Response Code: " + responseCode);

		// Read the response
		BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
		String inputLine;
		StringBuffer response = new StringBuffer();

		while ((inputLine = in.readLine()) != null) {
			response.append(inputLine);
		}
		in.close();

		// Print response
		System.out.println("Response Body: " + response.toString());

		// Disconnect the connection
		connection.disconnect();
	}

	@Test
	public void flatOfferDetailsCreation() throws URISyntaxException, IOException, InterruptedException {

		java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)) // Connection
																														// timeout
				.build();

		File f = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\flatofferProducts.json");

		try (FileInputStream fis = new FileInputStream(f)) { // Create a byte array
			byte[] bytesArray = new byte[(int) f.length()];

			fis.read(bytesArray);

			// byte[] bytesArray = FileUtils.readFileToByteArray(f);
			String s = new String(bytesArray);
			HttpRequest request = HttpRequest.newBuilder()
					.uri(new URI("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/61/flatofferproducts"))
					.timeout(Duration.ofSeconds(30)) // Read timeout
					.header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(s))
					.headers("Cookie", getCookieID()).build();

			java.net.http.HttpResponse<String> response = client.send(request,
					java.net.http.HttpResponse.BodyHandlers.ofString());

			System.out.println("Response Code: " + response.statusCode());
			System.out.println("Response Body: " + response.body());

		}

	}

	@Test
	public void filterItemCodesForOfferAppliance() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/64/filter";
		String requestBody = "{\r\n" + "    \"defaultOfferOn\": \"Quantity\",\r\n"
				+ "    \"defaultOfferCondition\": \"Equal To\",\r\n" + "    \"defaultOfferValueFrom\": 0,\r\n"
				+ "    \"defaultOfferValueTo\": 0,\r\n" + "    \"defaultOfferValue\": 0,\r\n"
				+ "    \"defaultOfferApplyTo\": \"All Items\",\r\n" + "    \"defaultOfferApplyToValue\": 0,\r\n"
				+ "    \"batchWiseOffer\": 0,\r\n" + "    \"itemUomWiseOffer\": 1,\r\n"
				+ "    \"distributorId\": \"1N60000011\",\r\n" + "    \"allItems\": \"false\"\r\n" + "}";

		HttpURLConnection connection = null;
		OutputStreamWriter writer = null;
		BufferedReader reader = null;

		try {
			// Create HttpURLConnection
			URL apiUrl = new URL(url);
			connection = (HttpURLConnection) apiUrl.openConnection();

			// Set connection properties
			connection.setRequestMethod("POST");
			connection.addRequestProperty("Cookie", getCookieID());
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setConnectTimeout(10000); // 10 seconds
			connection.setReadTimeout(30000); // 30 seconds

			// Enable input/output
			connection.setDoOutput(true);

			// Write request body
			writer = new OutputStreamWriter(connection.getOutputStream());
			writer.write(requestBody);
			writer.flush();

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read response body
			reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
			StringBuilder response = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
				response.append(line);
			}
			System.out.println("Response Body: " + response.toString());

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	@Test
	public void flatOfferCreation() throws IOException {

		JSONArray batchList = new JSONArray();
		System.out.println("The json array is : " + batchList);

		// Create an empty uomList array
		JSONArray uomList = new JSONArray();

		// Create a JSONObject for flatOfferDetails
		JSONObject flatOfferDetailsObject = new JSONObject();
		flatOfferDetailsObject.put("batchList", batchList);
		flatOfferDetailsObject.put("convCode", "0");
		flatOfferDetailsObject.put("convFactor", "0.0");
		flatOfferDetailsObject.put("itemCode", 25);
		flatOfferDetailsObject.put("itemName", "CHOCOLATE ITEM 122");
		flatOfferDetailsObject.put("maxQuantity", 0);
		flatOfferDetailsObject.put("offerApplyTo", "All Items");
		flatOfferDetailsObject.put("offerApplyToValue", 0);
		flatOfferDetailsObject.put("offerCondition", "Equal To");
		flatOfferDetailsObject.put("offerFor", "1");
		flatOfferDetailsObject.put("offerOn", "Amount");
		flatOfferDetailsObject.put("offerValue", 2);
		flatOfferDetailsObject.put("offerValueFrom", 100);
		flatOfferDetailsObject.put("offerValueTo", 200);
		flatOfferDetailsObject.put("productItemType", 0);
		flatOfferDetailsObject.put("sNo", 1);
		flatOfferDetailsObject.put("uomList", uomList);

		// Create an array for flatOfferDetails and add flatOfferDetailsObject to it
		JSONArray flatOfferDetailsArray = new JSONArray();
		flatOfferDetailsArray.put(flatOfferDetailsObject);

		// Create the main JSONObject for the entire structure
		JSONObject mainObject = new JSONObject();
		mainObject.put("flatOfferDetails", flatOfferDetailsArray);
		mainObject.put("batchWiseOffer", 0);
		mainObject.put("itemUomWiseOffer", 0);

		// Print the JSON object for verification
		System.out.println(mainObject.toString());

		String postUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/71/flatofferproducts";
		String jsonPayload = mainObject.toString();

		// Create URL object
		URL url = new URL(postUrl);

		// Open a connection using HttpURLConnection
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		// Set the HTTP Method to POST
		connection.setRequestMethod("POST");

		// Set headers
		connection.setRequestProperty("Content-Type", "application/json");
		connection.setRequestProperty("Accept", "application/json");
		connection.addRequestProperty("Cookie", getCookieID());
		// Enable output and set content length
		connection.setDoOutput(true);
		connection.setFixedLengthStreamingMode(jsonPayload.getBytes().length);

		// Write JSON data to OutputStream
		try (OutputStream os = connection.getOutputStream()) {
			byte[] input = jsonPayload.getBytes("utf-8");
			os.write(input, 0, input.length);
		}

		// Read response from server
		try (BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream(), "utf-8"))) {
			StringBuilder response = new StringBuilder();
			String responseLine = null;
			while ((responseLine = br.readLine()) != null) {
				response.append(responseLine.trim());
			}
			System.out.println("Response from server:");
			System.out.println(response.toString());
		}

		// Disconnect the HttpURLConnection
		connection.disconnect();
	}

	@Test
	public void csvImportForOffer() throws IOException {

		OkHttpClient client = new OkHttpClient();

		// Replace with your file path and target URL
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\outletstatusimport.csv";
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/importcsv";

		File file = new File(filePath);

		byte[] bytesArray = FileUtils.readFileToByteArray(file);
		MediaType type = MediaType.parse("multipart/form-data; boundary=----WebKitFormBoundaryDc0Iy98KE33zbKd8");
		RequestBody body = RequestBody.create(bytesArray, type);
		// Create multipart request body using MultipartBody.Builder
		RequestBody requestBody = new MultipartBody.Builder().setType(MultipartBody.FORM)
				.addFormDataPart("file", file.getName(), body).build();

		// Create POST request with the constructed body
		Request request = new Request.Builder().url(url).post(requestBody).addHeader("Cookie", getCookieID()).build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print response body
			System.out.println("Response body: " + response.body().string());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void fetchingOutletDetails() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/offer-outlet";

		try {
			kong.unirest.core.HttpResponse<JsonNode> jsonResponse = Unirest.get(url)
					.header("Content-Type", "application/json").queryString("outletName", "")
					.header("Cookie", getCookieID())
					// Optional query parameter
					.asJson();

			int status = jsonResponse.getStatus();
			JsonNode responseBody = jsonResponse.getBody();

			System.out.println("Response Status: " + status);
			System.out.println("Response Body: " + responseBody);

		} catch (UnirestException e) {
			System.err.println("Error making GET request: " + e.getMessage());
		}

	}

	@Test
	public void itemOfferDetails() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/items";

		try {
			kong.unirest.core.HttpResponse<JsonNode> jsonResponse = Unirest.get(url)
					.header("Content-Type", "application/json").queryString("offerFor", "Item")
					.queryString("itemName", "").queryString("isBatchWiseOffer", "0").header("Cookie", getCookieID())
					// Optional query parameter
					.asJson();

			int status = jsonResponse.getStatus();
			JsonNode responseBody = jsonResponse.getBody();

			System.out.println("Response Status: " + status);
			System.out.println("Response Body: " + responseBody);

		} catch (UnirestException e) {
			System.err.println("Error making GET request: " + e.getMessage());
		}

	}

	@Test
	public void savingOffer() throws ParseException, IOException {
		RequestConfig config = RequestConfig.custom().setConnectTimeout(10000) // Connection timeout in milliseconds
				.setSocketTimeout(30000) // Read timeout in milliseconds
				.build();

		CloseableHttpClient client = HttpClients.custom().setDefaultRequestConfig(config).build();

		File f = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offer.json");

		byte[] bytesArray = FileUtils.readFileToByteArray(f);
		String s = new String(bytesArray);

		// Define HTTP POST request
		HttpPost postRequest = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/save");
		postRequest.addHeader("Content-Type", "application/json");
		postRequest.addHeader("Cookie", getCookieID());

		// Set request body
		postRequest.setEntity(new StringEntity(s));

		// Execute the request
		try (CloseableHttpResponse response = client.execute(postRequest)) {
			// Process the response
			System.out.println("Response Code: " + response.getStatusLine().getStatusCode());
			System.out.println("Response Body: " + EntityUtils.toString(response.getEntity()));
		} finally {
			client.close(); // Close the HttpClient
		}
	}

	@Test
	public void saveOff() throws IOException {

		JSONObject offerRequest = new JSONObject();

		// Mode
		offerRequest.put("mode", "UPDATE");

		// offerPromotionModel
		JSONObject offerPromotionModel = new JSONObject();
		offerPromotionModel.put("isParent", 1);
		offerPromotionModel.put("familyName", "Item - Disc %");
		offerPromotionModel.put("familyId", 5);
		offerPromotionModel.put("verticalName", "SUPER MARKET");
		offerPromotionModel.put("familyType", "Dis %");
		offerPromotionModel.put("familyDesc", "Buy X and Y and get N % discount offer on X");
		offerPromotionModel.put("offerName", generateRandomString());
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
		JSONObject object = new JSONObject(jsonString);

		try {
			org.apache.http.client.HttpClient httpClient = HttpClients.createDefault();
			String endpointUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/save";

			HttpPost httpPost = new HttpPost(endpointUrl);

			httpPost.setHeader("Content-Type", "application/json");
			StringEntity entity = new StringEntity(object.toString(), ContentType.APPLICATION_JSON);
			httpPost.setEntity(entity);
			httpPost.addHeader("Cookie", getCookieID());

			HttpResponse response = httpClient.execute(httpPost);

			// Handle the response
			int statusCode = response.getStatusLine().getStatusCode();
			System.out.println("Response Status Code: " + statusCode);

			HttpEntity responseEntity = response.getEntity();
			if (responseEntity != null) {
				String responseString = EntityUtils.toString(responseEntity);
				System.out.println("Response Body: " + responseString);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static String generateRandomString() {
		int length = 10;
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random();
		StringBuilder sb = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int randomIndex = random.nextInt(characters.length());
			sb.append(characters.charAt(randomIndex));
		}

		return sb.toString();
	}

	@Test
	public void offerUpdate() throws IOException {
		String content;
		String URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/bulkofferupdate/bulkofferupdatepost";
		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerUpdate.json");
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			StringBuilder stringBuilder = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
				stringBuilder.append(line);
				stringBuilder.append(System.lineSeparator()); // Append newline character if needed
			}
			content = stringBuilder.toString();

			System.out.println("File content:");
			System.out.println(content);
		}

		try {
			kong.unirest.core.HttpResponse<JsonNode> jsonResponse = Unirest.post(URL)
					.header("Content-Type", "application/json").header("Cookie", getCookieID()).body(content).asJson();

			// Handling the response
			int status = jsonResponse.getStatus();
			JsonNode responseBody = jsonResponse.getBody();

			System.out.println("Response Status: " + status);
			System.out.println("Response Body: " + responseBody);

		} catch (UnirestException e) {
			System.err.println("Error making POST request: " + e.getMessage());
		}
	}

	public int getRandomNum() {
		// Create an instance of Random class
		Random random = new Random();

		// Generate a random number between 1 and 10
		int randomNumber = random.nextInt(10) + 1;
		return randomNumber;

	}

	@Test
	public void fetchCatListValues() {

		org.apache.http.impl.client.CloseableHttpClient httpClient = HttpClients.createDefault();

		// Define the URL endpoint
		String url = "http://10.63.39.201:8181/RayMedi_HQ/api/listvalues?q=catID==" + getRandomNum() + "";
		System.out.println(url.trim());
		HttpGet httpGet = new HttpGet(url);
		httpGet.addHeader("Cookie", getCookieID());

		try {
			// Define the ResponseHandler
			ResponseHandler<String> responseHandler = new ResponseHandler<String>() {
				@Override
				public String handleResponse(HttpResponse response) throws IOException {
					// Check the response status
					int status = response.getStatusLine().getStatusCode();
					if (status >= 200 && status < 300) {
						// Process the response entity
						return EntityUtils.toString(response.getEntity());
					} else {
						throw new IOException("Unexpected status :" + status);
					}
				}
			};

			// Execute the GET request and handle the response
			String responseBody = httpClient.execute(httpGet, responseHandler);

			// Print the response body
			System.out.println("Response Body:");
			System.out.println(responseBody);

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the HttpClient instance
			try {
				httpClient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void offerNameDuplicationCheck() {

		org.apache.http.impl.client.CloseableHttpClient httpClient = HttpClients.createDefault();

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/offer-name-duplicate?offerId=0&offerName="
				+ generateRandomString() + "&mode=A";
		System.out.println(url);
		HttpGet httpGet = new HttpGet(url);
		httpGet.addHeader("Cookie", getCookieID());

		ResponseHandler<String> responseHandler = new BasicResponseHandler();

		try {
			// Execute the GET request and handle the response
			String responseBody = httpClient.execute(httpGet, responseHandler);

			// Print the response body
			System.out.println("Response Body:");
			System.out.println(responseBody);

		} catch (HttpResponseException e) {
			System.err.println("HTTP Response Error: " + e.getMessage());
			// Handle specific HTTP response errors
		} catch (ClientProtocolException e) {
			System.err.println("HTTP Protocol Error: " + e.getMessage());
			// Handle protocol errors
		} catch (IOException e) {
			System.err.println("IO Error: " + e.getMessage());
			// Handle general I/O errors
		} finally {
			// Close the HttpClient instance
			try {
				httpClient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void offerConfig() throws URISyntaxException {

		org.apache.http.impl.client.CloseableHttpClient httpclient = HttpClients.createDefault();

		URIBuilder uriBuilder = new URIBuilder("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/config");

		URI uri = uriBuilder.build();
		System.out.println("Final URI with parameters: " + uri);

		String urltype = uri.toString();
		System.out.println("The URL is :  " + urltype);

		HttpUriRequest request = new HttpGet(uri);
		request.addHeader("Cookie", getCookieID());
		try {
			// Execute the GET request
			HttpResponse response = httpclient.execute(request);

			// Print out the response status
			System.out.println("Response Status: " + response.getStatusLine());

			// Get the response entity
			String responseBody = EntityUtils.toString(response.getEntity());
			System.out.println("Response Body: ");
			System.out.println(responseBody);

			// Ensure the response entity is fully consumed
			EntityUtils.consume(response.getEntity());

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the HttpClient instance
			try {
				httpclient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void loadFamilyNamesandIDs() throws URISyntaxException {

		org.apache.http.impl.client.CloseableHttpClient httpclient = HttpClients.createDefault();

		URIBuilder uriBuilder = new URIBuilder("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/family");

		// Create a list of NameValuePairs for query parameters
		List<NameValuePair> params = new ArrayList<>();
		params.add(new BasicNameValuePair("familyName", ""));
		params.add(new BasicNameValuePair("familyId", ""));

		// Add query parameters to URI
		uriBuilder.addParameters(params);

		// Build the final URI
		URI uri = uriBuilder.build();
		System.out.println("Final URI with parameters: " + uri);

		String urltype = uri.toString();
		System.out.println("The URL is :  " + urltype);

		HttpUriRequest request = new HttpGet(uri);
		request.addHeader("Cookie", getCookieID());
		try {
			// Execute the GET request
			HttpResponse response = httpclient.execute(request);

			// Print out the response status
			System.out.println("Response Status: " + response.getStatusLine());

			// Get the response entity
			String responseBody = EntityUtils.toString(response.getEntity());
			System.out.println("Response Body: ");
			System.out.println(responseBody);

			// Ensure the response entity is fully consumed
			EntityUtils.consume(response.getEntity());

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close the HttpClient instance
			try {
				httpclient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	@Test
	public void getOfferType() throws IOException, InterruptedException {

		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("seed", "");
		queryParams.put("ajaxid", "offertype");

		// Step 2: Convert Map to query string
		String queryString = toQueryString(queryParams);

		// Print the result
		System.out.println(queryString);

		java.net.http.HttpClient httpClient = java.net.http.HttpClient.newHttpClient();
		HttpRequest request = null;
		try {
			request = HttpRequest.newBuilder()
					.uri(new URI("http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view?" + queryString))
					.header("Cookie", getCookieID()).build();

		} catch (URISyntaxException e) {

			e.printStackTrace();
		}

		java.net.http.HttpResponse<String> response = null;
		try {
			response = httpClient.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
		} catch (IOException e) {

			e.printStackTrace();
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

		System.out.println("Response status code: " + response.statusCode());
		System.out.println("Response body:\n" + response.body());

	}

	public static String toQueryString(Map<String, String> params) {
		StringBuilder sb = new StringBuilder();

		Set<Map.Entry<String, String>> entrySet = params.entrySet();
		for (Map.Entry<String, String> entry : entrySet) {
			if (sb.length() > 0) {
				sb.append("&");
			}

			String key = encode(entry.getKey());
			String value = encode(entry.getValue());
			sb.append(key).append("=").append(value);
		}

		return sb.toString();
	}

	private static String encode(String value) {
		if (value == null) {
			return "";
		}
		try {
			System.out.println(URLEncoder.encode(value, StandardCharsets.UTF_8.toString()));

			return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
		} catch (UnsupportedEncodingException e) {
			throw new RuntimeException("Encoding not supported", e);
		}
	}

	@Test
	public void offerNamesAndIDs() {
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("offerName", "");

		// Step 2: Convert Map to query string
		String queryString = toQueryString(queryParams);

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/parent-offer?" + queryString)
				.addHeader("Cookie", getCookieID()).build();

		try {
			Response response = client.newCall(request).execute();

			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print response body
			System.out.println(response.body().string());

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void catDeptCodes() throws IOException, InterruptedException {

		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("seed", "");
		queryParams.put("ajaxid", "item_dept");

		// Step 2: Convert Map to query string
		String queryString = toQueryString(queryParams);

		// Print the result
		System.out.println(queryString);

		java.net.http.HttpClient httpClient = java.net.http.HttpClient.newHttpClient();
		HttpRequest request = null;
		try {
			request = HttpRequest.newBuilder()
					.uri(new URI("http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view?" + queryString))
					.header("Cookie", getCookieID()).build();

		} catch (URISyntaxException e) {

			e.printStackTrace();
		}

		java.net.http.HttpResponse<String> response = null;
		try {
			response = httpClient.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
		} catch (IOException e) {

			e.printStackTrace();
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

		System.out.println("Response status code: " + response.statusCode());
		System.out.println("Response body:\n" + response.body());

	}

	@Test
	public void cusTypeOfferValue() throws IOException, InterruptedException {

		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("seed", "0");
		queryParams.put("ajaxid", "offercusttypeval");
		queryParams.put("rid", "1");

		// Step 2: Convert Map to query string
		String queryString = toQueryString(queryParams);

		// Print the result
		System.out.println(queryString);

		java.net.http.HttpClient httpClient = java.net.http.HttpClient.newHttpClient();
		HttpRequest request = null;
		try {
			request = HttpRequest.newBuilder()
					.uri(new URI("http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view?" + queryString))
					.header("Cookie", getCookieID()).build();

		} catch (URISyntaxException e) {

			e.printStackTrace();
		}

		java.net.http.HttpResponse<String> response = null;
		try {
			response = httpClient.send(request, java.net.http.HttpResponse.BodyHandlers.ofString());
		} catch (IOException e) {

			e.printStackTrace();
		} catch (InterruptedException e) {

			e.printStackTrace();
		}

		System.out.println("Response status code: " + response.statusCode());
		System.out.println("Response body:\n" + response.body());

	}

	@Test
	public void offerOutletSpecific() throws URISyntaxException {

		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/outlet-specific";

		// Create URIBuilder instance
		URIBuilder uriBuilder = new URIBuilder(baseUrl);

		// Add query parameters
		uriBuilder.addParameter("offerId", "0");
		uriBuilder.addParameter("process", "outletspecific");

		// Build the URI
		URI uri = uriBuilder.build();

		// Print the result
		System.out.println("URL with query parameters: " + uri.toString());
		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(uri.toString()).addHeader("Cookie", getCookieID()).build();

		client.newCall(request).enqueue(new Callback() {
			@Override
			public void onFailure(Call call, IOException e) {
				e.printStackTrace();
			}

			@Override
			public void onResponse(Call call, Response response) throws IOException {
				if (!response.isSuccessful()) {
					throw new IOException("Unexpected code " + response);
				}
				System.out.println(response.body().string());
			}
		});

	}

	@Test
	public void flatOfferItemsFetch() throws URISyntaxException, UnsupportedEncodingException {
		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/api/flatofferitems";

		String encodedQueryParam = "q=status%3D%3DACTIVE";

		String decodedQueryParam = URLDecoder.decode(encodedQueryParam, StandardCharsets.UTF_8.toString());
		String fullUrl = constructUrl(baseUrl, decodedQueryParam);

		// Print the result
		System.out.println("Constructed URL: " + fullUrl);

		java.net.http.HttpClient httpClient = java.net.http.HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder().uri(new URI(fullUrl)).header("Cookie", getCookieID()).build();

		CompletableFuture<java.net.http.HttpResponse<String>> futureResponse = httpClient.sendAsync(request,
				java.net.http.HttpResponse.BodyHandlers.ofString());

		Consumer<java.net.http.HttpResponse<String>> consumer = response -> System.out
				.println(response.statusCode() + " " + response.body());

		CompletableFuture<Void> consumer12 = futureResponse
				.thenAccept((Consumer<? super java.net.http.HttpResponse<String>>) consumer);
		// Blocking to wait for the async operation to complete
		consumer12.join();

	}

	private static String constructUrl(String baseUrl, String queryParam) {
		// Append the query parameter to the base URL
		// Ensure that the base URL does not already end with a "?" to avoid double
		// question marks
		if (!baseUrl.endsWith("?")) {
			baseUrl += "?";
		}
		return baseUrl + queryParam;
	}

	@Test
	public void mainCategoriesFetch() throws IOException {
		OkHttpClient client = new OkHttpClient();
		String BASE_URL = "http://10.63.39.201:8181/RayMedi_HQ";
		HttpUrl.Builder urlBuilder = HttpUrl.parse(BASE_URL + "/api/hqcategories").newBuilder();
		urlBuilder.addQueryParameter("order", "catID");

		String url = urlBuilder.build().toString(); // url of the Request.

		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();
		Call call = client.newCall(request);
		Response response = null;
		try {
			response = call.execute();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}

		ResponseBody b = response.body();
		System.out.println(b.string());

		Assert.assertEquals(response.code(), 200);
		assertThat(response.code(), equalTo(200));

	}

	@Test
	public void supplierDetailsLoad() throws IOException {
		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/api/markSupplier")
				.addHeader("Content-Type", "application/json") // add request headers
				.addHeader("Cookie", getCookieID()).build();

		try (Response response = client.newCall(request).execute()) {

			if (!response.isSuccessful())
				throw new IOException("Unexpected code " + response);

			// Get response headers
			Headers responseHeaders = response.headers();
			for (int i = 0; i < responseHeaders.size(); i++) {
				System.out.println(responseHeaders.name(i) + ": " + responseHeaders.value(i));
			}

			// Get response body
			System.out.println(response.body().string());
		}

	}

	@Test
	public void fetchResponseHeadersUsingCallBack() {

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/api/edioutlets")
				.addHeader("Content-Type", "application/json") // add request headers
				.addHeader("Cookie", getCookieID()).build();
		client.newCall(request).enqueue(new Callback() {
			@Override
			public void onFailure(Call call, IOException e) {
				e.printStackTrace();
			}

			@Override
			public void onResponse(Call call, Response response) throws IOException {
				try (ResponseBody responseBody = response.body()) {
					if (!response.isSuccessful())
						throw new IOException("Unexpected code " + response);

					// Get response headers
					Headers responseHeaders = response.headers();
					for (int i = 0, size = responseHeaders.size(); i < size; i++) {
						System.out.println(responseHeaders.name(i) + ": " + responseHeaders.value(i));
					}

					// Get response body
					System.out.println(responseBody.string());
				}
			}
		});

	}

	@Test
	public void itemsPreparationFetch() throws IOException {
		OkHttpClient client = new OkHttpClient();
		String BASE_URL = "http://10.63.39.201:8181/RayMedi_HQ";
		HttpUrl.Builder urlBuilder = HttpUrl.parse(BASE_URL + "/rest/offer/preparations").newBuilder();

		String url = urlBuilder.build().toString(); // url of the Request.

		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();
		Call call = client.newCall(request);
		Response response = null;
		try {
			response = call.execute();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

		}

		ResponseBody b = response.body();
		System.out.println(b.string());

		Assert.assertEquals(response.code(), 200);
		assertThat(response.code(), equalTo(200));

	}

	@Test
	public void loadOfferDetails() throws IOException {
		JSONObject jsonObject = new JSONObject();

		// Populate the JSONObject with the data
		jsonObject.put("applyForEachItem", 1);
		jsonObject.put("batchWiseOffer", 0);
		jsonObject.put("blockReturn", 0);
		jsonObject.put("isParent", JSONObject.NULL); // Use JSONObject.NULL for null values
		jsonObject.put("itemUOMWise", 0);
		jsonObject.put("maxQuantity", 0);
		jsonObject.put("offerFamilyId", 5);
		jsonObject.put("offerName", "Christ");
		jsonObject.put("offerSpan", 1);
		jsonObject.put("offeronmrp", 0);
		jsonObject.put("smsDesc", "");

		// Convert the JSONObject to a string
		String jsonString = jsonObject.toString(4); // 4 is the indentation level for pretty printing
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer";
		URL urlObj = new URL(url);
		HttpURLConnection conn = (HttpURLConnection) urlObj.openConnection();

		conn.setDoOutput(true); // Allow output (i.e., sending data)
		conn.setRequestMethod("POST");
		conn.setRequestProperty("Content-Type", "application/json");
		conn.setRequestProperty("Cookie", getCookieID());
		try (OutputStream os = conn.getOutputStream()) {
			byte[] input = jsonString.getBytes(StandardCharsets.UTF_8);
			os.write(input, 0, input.length);
			os.flush();
			os.close();
		}

		int responseCode = conn.getResponseCode();
		System.out.println("Response Code: " + responseCode);

		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + responseCode);
		System.out.println("The POST Request Response Message : " + conn.getResponseMessage());
		if (responseCode == HttpURLConnection.HTTP_OK) {

			InputStreamReader irObj = new InputStreamReader(conn.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) { // true
				sb.append(input);
			}
			br.close();

			conn.disconnect();
			// printing the response
			System.out.println(sb.toString());
		} else {
			// connection was not successful
			System.out.println("POST Request did not work.");
		}
	}

	@Test
	public void loadCategoryListValues() throws IOException, URISyntaxException {

		// Original URL
		String url = "http://10.63.39.201:8181/RayMedi_HQ/api/listvalues?q=catID==2";
		String queryParam = "q=catID==2";
		// Remove the 'q' query parameter and print the result
		String modifiedUrl = removeQueryParam(url, "q");
		System.out.println("Modified URL: " + modifiedUrl);

		String[] result = separateKeyValue(queryParam);

		// Print the results
		if (result != null) {

			String value = result[1];
			String uri = modifiedUrl + "?" + value;
			System.out.println("The url is : " + uri);

			OkHttpClient client = new OkHttpClient();

			HttpUrl.Builder urlBuilder = HttpUrl.parse(uri).newBuilder();

			String urlform = urlBuilder.build().toString(); // url of the Request.

			Request request = new Request.Builder().url(urlform).addHeader("Cookie", getCookieID()).build();
			Call call = client.newCall(request);
			Response response = null;

			response = call.execute();

			ResponseBody b = response.body();
			System.out.println(b.string());

			Assert.assertEquals(response.code(), 200);
			assertThat(response.code(), equalTo(200));

		} else {

			System.out.println("The Result array is Null and hence the Key and value cannot be Extracted");
		}
	}

	public static String removeQueryParam(String url, String paramName) throws URISyntaxException {
		URI uri = new URI(url);
		String baseUrl = uri.getScheme() + "://" + uri.getAuthority() + uri.getPath(); // Base URL without query
		String query = uri.getQuery(); // Query string
		System.out.println(query);
		if (query != null && !query.isEmpty()) {
			// Split query parameters into a list
			String[] params = query.split("&");
			List<String> newParams = new ArrayList<>();

			// Add all parameters except the one to remove
			for (String param : params) {
				if (!param.startsWith(paramName)) { // ?
					newParams.add(param);
				}
			}

			// Reconstruct the URL
			String newQuery = String.join("&", newParams);
			return newQuery.isEmpty() ? baseUrl : baseUrl + "?" + newQuery;
		} else {
			// If there is no query string, return the base URL
			return baseUrl;
		}
	}

	public static String[] separateKeyValue(String param) {
		// Split the string at the first occurrence of '='
		int index = param.indexOf('=');

		// Check if '=' is found
		if (index != -1) {
			String key = param.substring(0, index);
			String value = param.substring(index + 1);
			return new String[] { key, value };
		} else {
			// Return null if '=' is not found
			return null;
		}
	}

	@Test
	public void sendOfferOutlet() throws URISyntaxException {
		OkHttpClient client = new OkHttpClient();

		// Define the URL
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/send-xml?type=1";

		Request request = new Request.Builder().url(url).post(RequestBody.create(new byte[0]))
				.addHeader("Cookie", getCookieID()) // Specify an empty body
				.build();

		// Execute the Request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Handle the response
				System.out.println(response.body().string());
			} else {
				// Handle the error
				System.out.println("Request failed with code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getOfferNames() {
		String urlString = "http://10.63.39.201:8181/RayMedi_HQ/rest/bulkofferupdate/getoffernames"; // Replace with
																										// your URL

		HttpURLConnection connection = null;
		BufferedReader reader = null;
		StringBuilder response = new StringBuilder();

		try {
			// Create a URL object
			URL url = new URL(urlString);

			// Open a connection to the URL
			connection = (HttpURLConnection) url.openConnection();

			// Set the request method to GET
			connection.setRequestMethod("GET");

			// Set request headers if needed
			connection.setRequestProperty("Accept", "application/json");
			connection.setRequestProperty("Cookie", getCookieID());

			// Get the response code
			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read the response
			if (responseCode == HttpURLConnection.HTTP_OK) {
				reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				String line;
				while ((line = reader.readLine()) != null) {
					response.append(line);
				}
				System.out.println("Response: " + response.toString());
			} else {
				System.out.println("GET request failed.");
			}

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	@Test
	public void offerNamesLoadBasedOnDates() throws URISyntaxException {

		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/bulkofferupdate/getoffernames";

		// Create URIBuilder instance
		URIBuilder uriBuilder = new URIBuilder(baseUrl);

		// Add query parameters
		uriBuilder.addParameter("startDate", pastDateFetch());
		uriBuilder.addParameter("endDate", currentDateFetch());

		// Build the URI
		URI uri = uriBuilder.build();

		// Print the result
		System.out.println("URL with query parameters: " + uri.toString());
		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(uri.toString()).addHeader("Cookie", getCookieID()).build();

		client.newCall(request).enqueue(new Callback() {
			@Override
			public void onFailure(Call call, IOException e) {
				e.printStackTrace();
			}

			@Override
			public void onResponse(Call call, Response response) throws IOException {
				if (!response.isSuccessful()) {
					throw new IOException("Unexpected code " + response);
				}
				System.out.println(response.body().string());
			}
		});

	}

	public String pastDateFetch() {
		// Create a LocalDate object for 2024-02-22
		LocalDate date = LocalDate.of(2024, 2, 22);

		// Print the date
		System.out.println("Date: " + date);

		// Format the date to a specific pattern
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String formattedDate = date.format(formatter);
		System.out.println("Formatted Date: " + formattedDate);
		return formattedDate;

	}

	public String currentDateFetch() {
		// Create a LocalDate object for 2024-02-22
		LocalDate today = LocalDate.now();

		// Define the desired date format
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

		// Format today's date to the desired format
		String formattedDate = today.format(formatter);

		// Print the formatted date
		System.out.println("Today's date in yyyy-MM-dd format: " + formattedDate);
		return formattedDate;

	}

	@Test
	public void updateOfferWithTodaysDate() throws Exception {
		HttpClient httpClient = HttpClients.createDefault();
		HttpPost httpPost = new HttpPost(
				"http://10.63.39.201:8181/RayMedi_HQ/rest/bulkofferupdate/bulkofferupdatepost");

		// Request headers (optional)
		httpPost.addHeader("Content-Type", "application/json");
		httpPost.addHeader("Cookie", getCookieID());

		// Request body
		String jsonInputString = "{\r\n" + "    \"endDate\": \"2024-07-31\",\r\n" + "    \"offerId\": [\r\n"
				+ "        1,\r\n" + "        118\r\n" + "    ],\r\n" + "    \"offerExpiryDate\": [\r\n"
				+ "        \"2024-07-31 00:00:00\",\r\n" + "        \"2024-07-30 00:00:00\"\r\n" + "    ]\r\n" + "}";
		StringEntity jsonEntity = new StringEntity(jsonInputString);
		httpPost.setEntity(jsonEntity);

		// Execute the request
		HttpResponse httpResponse = httpClient.execute(httpPost);

		// Print out the response from server
		String responseBody = EntityUtils.toString(httpResponse.getEntity());
		System.out.println("Response content: " + responseBody);

	}

	@Test
	public void saveAsNewOffer() {
		try (org.apache.http.impl.client.CloseableHttpClient httpclient = HttpClients.createDefault()) {

			HttpPost httpPost = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/37/saveasnewoffer");

			OfferNew offer = new OfferNew(customStringGenearator());

			ObjectWriter ow = new ObjectMapper().writer();
			String strJson = ow.writeValueAsString(offer);
			System.out.println(strJson);

			StringEntity strEntity = new StringEntity(strJson, ContentType.APPLICATION_JSON);
			httpPost.setEntity(strEntity);
			httpPost.setHeader("Content-type", "application/json");
			httpPost.setHeader("Cookie", getCookieID());

			try (org.apache.http.client.methods.CloseableHttpResponse response = httpclient.execute(httpPost)) {
				System.out.println(response.getStatusLine() + " " + response.getStatusLine().getReasonPhrase() + " "
						+ response.getStatusLine().getStatusCode());

				HttpEntity entity = response.getEntity();
				if (entity != null) {
					String result = EntityUtils.toString(entity);
					System.out.println(result);

					EntityUtils.consume(entity); // Ensure the Entity (HTTPEntity) is completely comsumed.
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}

	}

	public class OfferNew {

		@Override
		public String toString() {
			return "OfferNew [newOfferName=" + newOfferName + "]";
		}

		public OfferNew() {
			super();
		}

		public OfferNew(String newOfferName) {

			this.newOfferName = newOfferName;
		}

		private String newOfferName;

		public String getNewOfferName() {
			return newOfferName;
		}

		public void setNewOfferName(String newOfferName) {
			this.newOfferName = newOfferName;
		}

	}

	public String customStringGenearator() {

		UUID uuid = UUID.randomUUID();

		String randomString = uuid.toString().replace("-", "");

		String shortRandomString = randomString.substring(0, 8); // Get first 8 characters

		System.out.println("Custom Random String: " + shortRandomString);
		return shortRandomString;
	}

	@Test
	public void offerApplianceVATAreas() throws URISyntaxException {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/vatAreaMaster/all";
		java.net.http.HttpClient httpClient = java.net.http.HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder().uri(new URI(url)).header("Cookie", getCookieID()).build();

		CompletableFuture<java.net.http.HttpResponse<String>> futureResponse = httpClient.sendAsync(request,
				java.net.http.HttpResponse.BodyHandlers.ofString());

		futureResponse.thenAccept(response -> {
			// Print response status code
			System.out.println("Response Code: " + response.statusCode());

			// Print response body
			System.out.println("Response Body: " + response.body());
		}).exceptionally(ex -> {
			// Handle exceptions
			ex.printStackTrace();
			return null;
		});
	}

	@Test
	public void offerSendOutletArea() {
		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/vatAreaMaster/outlets?areaId=0"; // Replace with your URL

		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).header("Cookie", getCookieID()).build();

		try {

			java.net.http.HttpResponse<String> response = client.send(request,
					java.net.http.HttpResponse.BodyHandlers.ofString());

			System.out.println("Response Code: " + response.statusCode());

			System.out.println("Response Body: " + response.body());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void sendXMLToOutletForOffer() throws ClientProtocolException, IOException {
		org.apache.http.impl.client.CloseableHttpClient client = HttpClients.createDefault();
		HttpPost post = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/send-xml?type=3");

		ObjectMapper mapper = new ObjectMapper();

		ObjectNode jsonObject = mapper.createObjectNode();

		jsonObject.put("offerIds", "");

		// Create a JSON array and add elements
		ArrayNode outletsArray = mapper.createArrayNode();
		outletsArray.add(2);
		outletsArray.add(4);

		// Add the array to the JSON object
		jsonObject.set("outlets", outletsArray);

		String jsonString = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
		System.out.println(jsonString);

		StringEntity stringEntity = new StringEntity(jsonString);
		post.setEntity(stringEntity);
		post.setHeader("Accept", "application/json");
		post.setHeader("Content-type", "application/json");
		post.setHeader("Cookie", getCookieID());
		org.apache.http.client.methods.CloseableHttpResponse response = client.execute(post);
		System.out.println("Status: " + response.getStatusLine());
		HttpEntity entity = response.getEntity();
		if (entity != null) {
			// Get the response content as a string
			String responseBody = EntityUtils.toString(entity);
			System.out.println("Response content: " + responseBody);
		}

	}

	@Test
	public void sendXMLToOutletForAreas() throws ClientProtocolException, IOException {
		org.apache.http.impl.client.CloseableHttpClient client = HttpClients.createDefault();
		HttpPost post = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/send-xml?type=3");

		JsonObject jsonObject = new JsonObject();

		// Add a string field
		jsonObject.addProperty("offerIds", "");

		// Create a JSON array and add elements
		JsonArray outletsArray = new JsonArray();
		outletsArray.add(2);
		outletsArray.add(4);

		// Add the array to the JSON object
		jsonObject.add("outlets", outletsArray);

		// Print the JSON object
		System.out.println(jsonObject.toString());

		StringEntity stringEntity = new StringEntity(jsonObject.toString());
		post.setEntity(stringEntity);
		post.setHeader("Accept", "application/json");
		post.setHeader("Content-type", "application/json");
		post.setHeader("Cookie", getCookieID());
		org.apache.http.client.methods.CloseableHttpResponse response = client.execute(post);
		System.out.println("Status: " + response.getStatusLine());
		HttpEntity entity = response.getEntity();
		if (entity != null) {
			// Get the response content as a string
			String responseBody = EntityUtils.toString(entity);
			System.out.println("Response content: " + responseBody);
		}

	}

	@Test
	public void inactiveselectedOffer() throws IOException {
		// The message that is going to be sent to the server
		// using the POST request
		final String messageContent = "[\r\n" + "    {\r\n" + "        \"offerId\": \"72\",\r\n"
				+ "        \"rowIndex\": 2\r\n" + "    }\r\n" + "]";
		// Printing the message
		System.out.println(messageContent);
		// URL of the API or Server
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/inactive-selected-offer";
		URL urlObj = new URL(url);
		HttpURLConnection postCon = (HttpURLConnection) urlObj.openConnection();
		postCon.setRequestMethod("POST");
		postCon.setRequestProperty("Cookie", getCookieID());
		// Setting the message content type as JSON
		postCon.setRequestProperty("Content-Type", "application/json");
		postCon.setDoOutput(true);
		// for writing the message content to the server
		OutputStream osObj = postCon.getOutputStream(); // For Writing the data to the Server
		osObj.write(messageContent.getBytes()); // Returns an output stream that writes to this connection.
		// closing the output stream
		osObj.flush();
		osObj.close();
		int respCode = postCon.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + postCon.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {

			InputStreamReader irObj = new InputStreamReader(postCon.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) { // true
				sb.append(input);
			}
			br.close();

			postCon.disconnect();
			// printing the response
			System.out.println(sb.toString());
		} else {
			// connection was not successful
			System.out.println("POST Request did not work.");
		}
	}

	@Test
	public void deleteOfferProducts() throws IOException {
		org.apache.http.impl.client.CloseableHttpClient httpclient = HttpClients.createDefault();

		String JSON_STRING = "{\r\n" + "    \"itemList\": []\r\n" + "}";

		StringEntity requestEntity = new StringEntity(JSON_STRING, ContentType.APPLICATION_JSON);

		HttpPost postMethod = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/122/deleteOfferProducts");
		postMethod.setEntity(requestEntity);

		postMethod.setHeader("Cookie", getCookieID());
		org.apache.http.client.methods.CloseableHttpResponse rawResponse = httpclient.execute(postMethod);

		HttpEntity entity = rawResponse.getEntity();
		String response = EntityUtils.toString(entity);
		System.out.println(response);

	}

	@Test
	public void csvImportProcessTypeForOffer() {
		Map<String, String> queryParams = new HashMap<>();
		queryParams.put("offerId", "5");
		queryParams.put("process", "import");

		// Step 2: Convert Map to query string
		String queryString = toQueryString(queryParams);

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/offer/outlet-specific?" + queryString)
				.addHeader("Cookie", getCookieID()).build();

		try {
			Response response = client.newCall(request).execute();

			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print response body
			System.out.println(response.body().string());

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void offerImportBasedOnProductCode() throws IOException {

		String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/importcsv"; // Replace with your API

		File uploadFile = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerimport.csv");

		OkHttpClient client = new OkHttpClient();

		RequestBody fileRequestBody = RequestBody.create(uploadFile, MediaType.parse("application/json"));
		// Create MultipartBody for the POST request
		RequestBody requestBody = new MultipartBody.Builder().setType(MultipartBody.FORM)
				.addFormDataPart("file", uploadFile.getName(), fileRequestBody).build();

		// Create POST request
		Request request = new Request.Builder().url(apiUrl).post(requestBody).addHeader("Cookie", getCookieID())
				.addHeader("Accept", "application/json, text/plain, */*").addHeader("Accept-Encoding", "gzip, deflate")
				.addHeader("Content-Type", "multipart/form-data").build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected HTTP code " + response);
			}

			// Print response body
			System.out.println("Response status: " + response.code());
			System.out.println("Response body: " + response.body().string());
		}
	}

	@Test
	public void itemImportOfferFor() throws IOException {
		// using the POST request

		String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/importcsv"; // Replace with your API
																					// endpoint
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemimport_offerfor.csv"; // Replace

		CloseableHttpClient httpClient = HttpClients.createDefault();

		// Create HttpPost
		HttpPost httpPost = new HttpPost(apiUrl);

		// Create MultipartEntityBuilder
		MultipartEntityBuilder builder = MultipartEntityBuilder.create();
		builder.addPart("file", new FileBody(new File(filePath), ContentType.DEFAULT_BINARY));
		// Add other form data
		builder.addTextBody("description", "File upload example");

		// Build HttpEntity
		HttpEntity multipart = builder.build();
		httpPost.setEntity(multipart);
		httpPost.addHeader("Cookie", getCookieID());

		// Execute the request
		HttpResponse response = httpClient.execute(httpPost);

		// Handle response
		int statusCode = response.getStatusLine().getStatusCode();
		String responseBody = EntityUtils.toString(response.getEntity());

		System.out.println("Response status: " + statusCode);
		System.out.println("Response body: " + responseBody);

		// Ensure the response entity is fully consumed
		EntityUtils.consume(response.getEntity());

		// Close HttpClient
		httpClient.close();
	}

	@Test
	public void fileUploadPostRequest12() throws IOException {
		// using the POST request

		String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/importcsv"; // Replace with your API
																					// endpoint
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\itemimport_offerto.csv"; // Replace

		CloseableHttpClient httpClient = HttpClients.createDefault();

		// Create HttpPost
		HttpPost httpPost = new HttpPost(apiUrl);

		// Create MultipartEntityBuilder
		MultipartEntityBuilder builder = MultipartEntityBuilder.create();
		builder.setMode(HttpMultipartMode.BROWSER_COMPATIBLE);
		File csvFile = new File(filePath);
		builder.addBinaryBody("file", csvFile, ContentType.DEFAULT_BINARY, csvFile.getName());

		// Add other form data if needed
		builder.addTextBody("description", "CSV file upload example");

		// Build HttpEntity
		HttpEntity multipart = builder.build();
		httpPost.setEntity(multipart);
		httpPost.addHeader("Cookie", getCookieID());

		// Execute the request
		HttpResponse response = httpClient.execute(httpPost);

		// Handle response
		int statusCode = response.getStatusLine().getStatusCode();
		String responseBody = EntityUtils.toString(response.getEntity());

		System.out.println("Response status: " + statusCode);
		System.out.println("Response body: " + responseBody);

		// Ensure the response entity is fully consumed
		EntityUtils.consume(response.getEntity());

		// Close HttpClient
		httpClient.close();
	}

	@Test
	public void csvFileUploadProcessForOfferItemImport() throws IOException {
		String uploadUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/importcsv";

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offerimport.csv";

		try {

			File file = new File(filePath);
			URL url = new URL(uploadUrl);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();

			// Enable both input and output streams
			connection.setDoOutput(true);
			connection.setDoInput(true);

			// Set HTTP method to POST
			connection.setRequestMethod("POST");
			String boundary = Long.toHexString(System.currentTimeMillis());
			System.out.print(boundary);
			System.out.println(System.currentTimeMillis());
			// Set headers
			connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
			connection.addRequestProperty("Cookie", getCookieID());

			// Create a boundary string

			// Open output stream
			try (OutputStream outputStream = connection.getOutputStream();
					PrintWriter writer = new PrintWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8),
							true)) {

				// Add file part
				writer.append("--" + boundary).append("\r\n");
				writer.append("Content-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"")
						.append("\r\n");
				writer.append("Content-Type: application/octet-stream").append("\r\n");
				writer.append("\r\n");
				writer.flush();

				outputStream.flush();
				writer.append("\r\n");
				try (FileInputStream inputStream = new FileInputStream(filePath)) {
					byte[] buffer = new byte[4096];
					int bytesRead;
					while ((bytesRead = inputStream.read(buffer)) != -1) {
						outputStream.write(buffer, 0, bytesRead);
					}
				}

				// End of multipart/form-data
				writer.append("--" + boundary + "--").append("\r\n");
			}

			int responseCode = connection.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
				// Successfully uploaded
				try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
					String line;
					while ((line = reader.readLine()) != null) {
						System.out.println(line);
					}
				}
			} else {
				// Handle error
				try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()))) {
					String line;
					while ((line = reader.readLine()) != null) {
						System.out.println(line);
					}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void uploadFileUsingHTTPURLConnection() throws FileNotFoundException, IOException {
		String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/importcsv";

		File uploadFile = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\outletstatusimport.csv");

		// Create URL and HttpURLConnection
		URL url = new URL(apiUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		// Set up connection
		connection.setRequestMethod("POST");
		connection.setDoOutput(true); // Allow output (i.e., sending data to the server)
		connection.setRequestProperty("Content-Type",
				"multipart/form-data; boundary=" + java.util.UUID.randomUUID().toString());
		connection.setRequestProperty("Cookie", getCookieID());
		String a = "file";
		// Create output stream writer
		try (OutputStream outputStream = connection.getOutputStream();
				PrintWriter writer = new PrintWriter(new OutputStreamWriter(outputStream, "UTF-8"), true);
				FileInputStream fileInputStream = new FileInputStream(uploadFile)) {

			// Start boundary
			writer.append("--" + connection.getRequestProperty("Content-Type").split("=")[1]).append("\r\n");

			writer.append(
					"Content-Disposition: form-data; name=\"" + a + "\"; filename=\"" + uploadFile.getName() + "\"")
					.append("\r\n");
			writer.append("Content-Type: application/octet-stream").append("\r\n");
			writer.append("\r\n").flush();
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = fileInputStream.read(buffer)) != -1) {
				outputStream.write(buffer, 0, bytesRead);
			}
			outputStream.flush();

			// End boundary

			writer.append("\r\n").flush();
			writer.append("--" + connection.getRequestProperty("Content-Type").split("=")[1] + "--").append("\r\n")
					.flush();

			// Get response code
			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read response
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				System.out.println("Response: " + response.toString());
			}
		} finally {
			// Disconnect and close resources
			connection.disconnect();
		}
	}

	@Test
	public void okHttpUsingFormRequest() throws IOException {

		OkHttpClient client = new OkHttpClient();

		String json = new StringBuilder().append("{").append("\"productType\": \"1\",").append("\"type\": \"S\",")
				.append(" \"base\": \"0\",").append("\"groupCode\": \"\",").append("  \"bulkType\": \"\",")
				.append("\"spBasedOn\": \"0\",").append("\"applyFor\": \"0\",").append("\"refOutlet\": \"\",")
				.append("\"refArea\": \"\",").append("\"catCode\": \"\",").append("\"catValueCode\": \"\",")
				.append("\"itemCode\": \"3\",").append("\"isChildItems\": \"false\",").append("\"hstock\": \"false\",")
				.append("\"catName\": \"\"").append("}").toString();

		// json request body
		RequestBody body = RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));

		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items")
				.addHeader("Cookie", getCookieID()).post(body).build();

		try (Response response = client.newCall(request).execute()) {

			if (!response.isSuccessful())
				throw new IOException("Unexpected code " + response);

			// Get response body
			System.out.println(response.body().string());
		}

	}

	@Test
	public void getCSItemsList() throws ClientProtocolException, IOException {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		String json = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
				+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
				+ "    \"spBasedOn\": \"0\",\r\n" + "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n"
				+ "    \"refArea\": \"\",\r\n" + "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
				+ "    \"itemCode\": \"25\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
				+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";

		String res = postJSON(url, json);
		System.out.println("The Resposne JSON Body is : " + res);

	}

	public String postJSON(String urlToRead, String o) throws ClientProtocolException, IOException {

		String responseString = null;

		CloseableHttpClient httpClient = HttpClients.createDefault();
		try {
			HttpPost httpPost = new HttpPost(urlToRead);

			// Request body

			StringEntity stringEntity = new StringEntity(o);
			httpPost.setEntity(stringEntity);
			httpPost.setHeader("Content-Type", "application/json");
			httpPost.setHeader("Cookie", getCookieID());

			CloseableHttpResponse response = httpClient.execute(httpPost);
			try {
				// Handle response
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					responseString = EntityUtils.toString(responseEntity);
					System.out.println("Response: " + responseString);
				}
			} finally {
				response.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				httpClient.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return responseString;
	}

	@Test
	public void getJsonObject() throws Exception {
		JSONObject json = getJSONResponseBody();

		System.out.println(json);
		JSONObject o = json.getJSONObject("data");
		System.out.println(o);
		JSONArray array = o.getJSONArray("csListItem");

		System.out.println(array.get(0));
		JSONArray arrays = o.getJSONArray("parentItemList");

		System.out.println(arrays);

		JsonPath p = new JsonPath(json.toString());
		Object object = p.get("status");
		Assert.assertEquals(object, "success");
		Object objectpath = p.get("message");
		System.out.println(object);
		System.out.println(objectpath);
		Assert.assertEquals(objectpath, "Change Selling Data Fetched successfully");

	}

	public JSONObject getJSONResponseBody() throws Exception {

		JSONObject jsonobject;
		ItemDetailsData data = new ItemDetailsData("1", "S", "0", "", "", "0", "0", "", "", "", "", "5", "true", "true",
				"");

		Gson gson = new Gson();
		JsonElement element = gson.toJsonTree(data);
		JsonObject object = element.getAsJsonObject();

		// System.out.println(object);

		StringEntity requestEntity = new StringEntity(object.toString(), ContentType.APPLICATION_JSON);
		String url = "http://10.63.39.172:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		HttpPost httpPost = new HttpPost(url);
		httpPost.addHeader("Cookie", getCookieID());
		httpPost.addHeader("Content-Type", "application/json");

		httpPost.setEntity(requestEntity);

		CloseableHttpClient httpClient = HttpClients.createDefault();
		CloseableHttpResponse response = null;
		try {
			response = httpClient.execute(httpPost);
		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Handle response here
		System.out.println(response.getStatusLine());
		HttpEntity entity = response.getEntity();
		if (entity != null) {
			String responseString = null;
			try {
				responseString = EntityUtils.toString(entity);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			// System.out.println("Response content: " + responseString);
			jsonobject = new JSONObject(responseString);
		} else {

			throw new Exception();
		}
		return jsonobject;

	}

	@Test
	public void saveChangeSellingPrice() {
		String jsonString = null;

		ObjectMapper mapper = new ObjectMapper();

		// Create the main JSON object
		ObjectNode mainObject = mapper.createObjectNode();
		mainObject.put("sender", "0");
		mainObject.put("type", "S");
		mainObject.put("base", "0");
		mainObject.put("hstock", "1");
		mainObject.put("catCode", "");
		mainObject.put("catName", "");
		mainObject.put("catValue", "");
		mainObject.put("selectedOutlet", "101");
		mainObject.put("selectedAreas", "");
		mainObject.put("sendOutlet", "0");
		mainObject.put("deliveryDate", "30/07/2024 4:00 PM");
		mainObject.put("basedOn", "0");
		mainObject.put("spgroupCode", "");
		mainObject.put("spgroup", "");
		mainObject.put("childItems", "1");
		mainObject.put("conform", "0");

		// Create the parentItemList array (empty array)
		ArrayNode parentItemList = mapper.createArrayNode();
		mainObject.set("parentItemList", parentItemList);

		// Create the changeSellingListItem array with one object
		ArrayNode changeSellingListItem = mapper.createArrayNode();
		ObjectNode itemObject = mapper.createObjectNode();
		itemObject.put("itemCode", "4");
		itemObject.put("itemName", "CHOCOLATE ITEM 101");
		itemObject.put("oldMRP", "50");
		itemObject.put("newMRP", "50");
		itemObject.put("oldSP", "39");
		itemObject.put("newSP", 33);
		itemObject.put("compId", "");
		itemObject.put("purchasePrice", "18.7");
		itemObject.put("batchNum", "NA");
		itemObject.put("eanCode", "");
		itemObject.put("newMinSP", "0");
		itemObject.put("newMinSPCC", "0");
		itemObject.put("additionalAmt", "");
		itemObject.put("changeId", "0");
		itemObject.put("subValueMRP", 0);
		itemObject.put("subValueSP", 0);

		// Add the item to the changeSellingListItem array
		changeSellingListItem.add(itemObject);
		mainObject.set("changeSellingListItem", changeSellingListItem);

		// Print the JSON object
		try {
			jsonString = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(mainObject);
			System.out.println(jsonString);
		} catch (Exception e) {
			e.printStackTrace();
		}

		HttpClient httpClient = HttpClients.createDefault();
		HttpPost httpPost = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save");

		try {
			// Request headers (optional)
			httpPost.addHeader("Content-Type", "application/json");

			StringEntity jsonEntity = new StringEntity(jsonString);
			httpPost.setEntity(jsonEntity);
			httpPost.addHeader("Cookie", getCookieID());
			// Execute the request
			HttpResponse httpResponse = httpClient.execute(httpPost);
			HttpEntity responseEntity = httpResponse.getEntity();

			// Print out the response from server
			if (responseEntity != null) {
				System.out.println("Response content: " + EntityUtils.toString(responseEntity));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void changeSellingDataProcUsingMap() throws IOException {

		String postURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		Map<String, String> data = new HashMap<>();
		data.put("productType", "1");
		data.put("type", "S");
		data.put("base", "0");
		data.put("groupCode", "");
		data.put("bulkType", "");
		data.put("spBasedOn", "0");
		data.put("applyFor", "0");
		data.put("refOutlet", "");
		data.put("refArea", "");
		data.put("catCode", "");
		data.put("catValueCode", "");
		data.put("itemCode", "4");
		data.put("isChildItems", "false");
		data.put("hstock", "false");
		data.put("catName", "");

		URL url = new URL(postURL);
		URLConnection con = url.openConnection();
		HttpURLConnection http = (HttpURLConnection) con;
		http.setRequestMethod("POST"); // PUT is another valid option
		http.addRequestProperty("Cookie", getCookieID());
		http.setDoOutput(true);
		StringJoiner sj = new StringJoiner("&");
		for (Map.Entry<String, String> entry : data.entrySet())
			sj.add(URLEncoder.encode(entry.getKey(), "UTF-8") + "=" + URLEncoder.encode(entry.getValue(), "UTF-8"));
		String out = sj.toString();
		String decodedString = URLDecoder.decode(out, "UTF-8");

		// Split into key-value pairs
		String[] pairs = decodedString.split("&");

		// Create a map to hold key-value pairs
		Map<String, String> map = new HashMap<>();
		for (String pair : pairs) {
			String[] keyValue = pair.split("=");
			String key = keyValue[0];
			String value = keyValue.length > 1 ? keyValue[1] : ""; // Handle cases where value is empty
			map.put(key, value);
		}

		// Convert map to JSON using Gson
		Gson gson = new Gson();
		String json = gson.toJson(map);

		// Print JSON
		System.out.println("Converted JSON:");
		System.out.println(json);
		byte[] out1 = json.getBytes();
		int length = out1.length;
		System.out.println(length);
		System.out.println(sj.toString());
		http.setFixedLengthStreamingMode(length);
		http.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
		http.connect();
		OutputStream os = http.getOutputStream();
		os.write(out1);
		os.flush();
		os.close();
		int respCode = http.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + http.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {
			// reaching here means the connection has been established
			// By default, InputStream is attached to a keyboard.
			// Therefore, we have to direct the InputStream explicitly
			// towards the response of the server
			InputStreamReader irObj = new InputStreamReader(http.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) {
				sb.append(input);
			}
			br.close();
			http.disconnect();
			// printing the response
			System.out.println(sb.toString());

		}

	}

	@Test
	public void getCSItems() throws Exception {

		ItemDetailsData data = new ItemDetailsData("1", "S", "0", "", "", "0", "0", "", "", "", "", "789823", "true", "true",
				"");

		Gson gson = new Gson();
		JsonElement element = gson.toJsonTree(data);
		JsonObject object = element.getAsJsonObject();

		System.out.println(object);

		StringEntity requestEntity = new StringEntity(object.toString(), ContentType.APPLICATION_JSON);
		String url = "http://10.63.39.172:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		HttpPost httpPost = new HttpPost(url);
		httpPost.addHeader("Cookie", getCookieID());
		httpPost.addHeader("Content-Type", "application/json");

		httpPost.setEntity(requestEntity);

		CloseableHttpClient httpClient = HttpClients.createDefault();
		CloseableHttpResponse response = null;
		try {
			response = httpClient.execute(httpPost);
		} catch (ClientProtocolException e) {

			e.printStackTrace();
		} catch (IOException e) {
			// TODO A-generated catch block
			e.printStackTrace();
		}

		// Handle response here
		System.out.println(response.getStatusLine());
		HttpEntity entity = response.getEntity();
		if (entity != null) {
			String responseString = null;
			try {
				responseString = EntityUtils.toString(entity);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Response content: " + responseString);

		} else {

			throw new Exception();
		}

	}

	@Test
	public void saveGroupingForChangeSelling() throws ClientProtocolException, IOException {

		org.apache.http.impl.client.CloseableHttpClient httpclient = HttpClients.createDefault();
		ObjectMapper mapper = new ObjectMapper();

		ObjectNode mainObject = mapper.createObjectNode();

		mainObject.put("groupCode", "");
		mainObject.put("groupName", "CHANGESELLINGGrouping");

		ArrayNode groupItemsArray = mapper.createArrayNode();

		ObjectNode itemObject = mapper.createObjectNode();
		itemObject.put("id", 3);
		itemObject.put("text", "CHOCOLATE ITEM 100");

		groupItemsArray.add(itemObject);

		mainObject.set("groupItems", groupItemsArray);

		String jsonString = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(mainObject);

		StringEntity entity = new StringEntity(jsonString, ContentType.APPLICATION_JSON);
		HttpPost postMethod = new HttpPost(
				"http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save/group-items");
		postMethod.setEntity(entity);
		postMethod.addHeader("Cookie", getCookieID());

		org.apache.http.client.methods.CloseableHttpResponse rawResponse = httpclient.execute(postMethod);

		HttpEntity entity1 = rawResponse.getEntity();
		String response = EntityUtils.toString(entity1);
		System.out.println(response);

	}

	@Test
	public void pathParamUsingMap() throws IOException {

		OkHttpClient client = new OkHttpClient();

		// Sample HashMap with parameters
		Map<String, String> params = new HashMap<>();
		params.put("spType", "S");
		params.put("itemName", "");
		params.put("outlet", null);
		params.put("area", null);
		params.put("isItemCodeSearch", "27");

		// Convert parameters to URL query parameters
		StringBuilder urlBuilder = new StringBuilder(
				"http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info");
		urlBuilder.append("?");
		System.out.println(urlBuilder);
		for (Map.Entry<String, String> entry : params.entrySet()) {
			urlBuilder.append(entry.getKey()).append("=").append(entry.getValue()).append("&");
		}
		String url = urlBuilder.toString();
		System.out.println(url.length());

		url = url.substring(0, url.length() - 1); // Remove the trailing "&"

		// Create a GET request
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Execute the request
		try {
			Response response = client.newCall(request).execute();
			System.out.println(response.body().string());
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void postRequestUsingFormEncodedFormat() throws IOException {

		String productType = "1";
		String type = "S";
		String base = "0";
		String groupCode = "";
		String bulkType = "";
		String spBasedOn = "0";
		String applyFor = "0";
		String refOutlet = "";
		String refArea = "";
		String catCode = "";
		String catValueCode = "";
		String itemCode = "29";
		String isChildItems = "true";
		String hstock = "true";
		String catName = "";

		// Construct form data string
		StringBuilder formDataBuilder = new StringBuilder();
		formDataBuilder.append("productType=").append(URLEncoder.encode(productType, "UTF-8"));
		formDataBuilder.append("&type=").append(URLEncoder.encode(type, "UTF-8"));
		formDataBuilder.append("&base=").append(URLEncoder.encode(base, "UTF-8"));
		formDataBuilder.append("&groupCode=").append(URLEncoder.encode(groupCode, "UTF-8"));
		formDataBuilder.append("&bulkType=").append(URLEncoder.encode(bulkType, "UTF-8"));
		formDataBuilder.append("&spBasedOn=").append(URLEncoder.encode(spBasedOn, "UTF-8"));
		formDataBuilder.append("&applyFor=").append(URLEncoder.encode(applyFor, "UTF-8"));
		formDataBuilder.append("&refOutlet=").append(URLEncoder.encode(refOutlet, "UTF-8"));
		formDataBuilder.append("&refArea=").append(URLEncoder.encode(refArea, "UTF-8"));
		formDataBuilder.append("&catCode=").append(URLEncoder.encode(catCode, "UTF-8"));
		formDataBuilder.append("&catValueCode=").append(URLEncoder.encode(catValueCode, "UTF-8"));
		formDataBuilder.append("&itemCode=").append(URLEncoder.encode(itemCode, "UTF-8"));
		formDataBuilder.append("&isChildItems=").append(URLEncoder.encode(isChildItems, "UTF-8"));
		formDataBuilder.append("&hstock=").append(URLEncoder.encode(hstock, "UTF-8"));
		formDataBuilder.append("&catName=").append(URLEncoder.encode(catName, "UTF-8"));
		String formData = formDataBuilder.toString();
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		// Create URL object
		URL obj = new URL(url);

		// Open HttpURLConnection connection
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();

		// Set HTTP method to POST
		con.setRequestMethod("POST");

		// Set Content-Type header for form data
		con.setRequestProperty("Content-Type", "application/json");
		con.setRequestProperty("Cookie", getCookieID());

		// Enable input and output streams
		con.setDoOutput(true);

		// Define form data
		String decodedFormData = URLDecoder.decode(formData, "UTF-8");
		System.out.println(decodedFormData);

		// Split form data into key-value pairs
		String[] keyValuePairs = decodedFormData.split("&");

		// Create a Map to hold key-value pairs
		Map<String, String> formDataMap = new HashMap<>();
		for (String pair : keyValuePairs) {
			String[] entry = pair.split("=");
			if (entry.length > 1) {
				formDataMap.put(entry[0], entry[1]);
			} else {
				formDataMap.put(entry[0], ""); // Handle cases where value is empty
			}
		}

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonBody = gson.toJson(formDataMap);
		// Write data to OutputStream
		try (OutputStream os = con.getOutputStream()) {
			byte[] input = jsonBody.getBytes("utf-8");
			os.write(input, 0, input.length); // Write the entire byte array
			// Optionally, you can write only part of the byte array if needed
			// os.write(input, 0, 5); // Example: write only the first 5 bytes
		}

		// Get the HTTP response code
		int responseCode = con.getResponseCode();
		System.out.println("Response Code: " + responseCode);

		// Read response body
		try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
			String inputLine;
			StringBuffer response = new StringBuffer();
			while ((inputLine = in.readLine()) != null) {
				response.append(inputLine);
			}
			System.out.println("Response body: " + response.toString());
		}

		// Close the HttpURLConnection connection
		con.disconnect();

	}

	@Test
	public void getSuppliersDetails() {

		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier";

		// Create a Request object
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void decimalPointLength() {

		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/decimal-point-length";

		// Create a Request object
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void loadOutletDetails() {

		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/hq/product-type";

		// Create a Request object
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void productTypeFetch() {

		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/hq/product-type";

		// Create a Request object
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void loadConfig() {

		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/config";

		// Create a Request object
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Perform the GET request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				String responseBody = response.body().string();
				System.out.println("Response Body: " + responseBody);
			} else {
				System.err.println("Request failed. Response code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void loadPurchaseOrderDetails() throws IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("itemSelection", "All");
		map.put("poNo", 0);
		map.put("distCode", "1N60000011");
		map.put("isDC", "");
		map.put("isCST", "");
		map.put("purType", "VAT");
		map.put("isGST", "");
		map.put("cstTax", "0");
		map.put("category", "0");
		map.put("outletId", 101);
		map.put("searchItemParam", "");
		map.put("itemType", 0);

		ObjectMapper mapper = new ObjectMapper();

		String jsonString = mapper.writeValueAsString(map);

		HttpPost postRequest = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/newItems");
		postRequest.setHeader("content-type", "application/json");
		postRequest.addHeader("cookie", getCookieID());

		StringEntity params = new StringEntity(jsonString);
		postRequest.setEntity(params);
		ResponseHandler<String> responseHandler = new BasicResponseHandler();
		String result = httpClient.execute(postRequest, responseHandler);
		System.out.println(result);

	}

	@Test
	public void loadConfigForPOs() throws IOException {

		OkHttpClient client = new OkHttpClient.Builder().readTimeout(10000, TimeUnit.MILLISECONDS).build();

		// Example request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/columnConfig";
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			System.out.println("Response code: " + response.code());
			System.out.println("Response body: " + response.body().string());
		}
	}

	@Test
	public void configPO() throws IOException, InterruptedException, URISyntaxException {
		java.net.http.HttpClient client = java.net.http.HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)) // Connection
																														// timeout
				.build();

		HttpRequest request = HttpRequest.newBuilder()
				.uri(new URI("http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/config"))
				.timeout(Duration.ofSeconds(30)) // Read timeout
				.GET().header("Cookie", getCookieID()).build();

		java.net.http.HttpResponse<String> response = client.send(request,
				java.net.http.HttpResponse.BodyHandlers.ofString());

		System.out.println("Response Code: " + response.statusCode());
		System.out.println("Response Body: " + response.body());

	}

	@Test
	public void loadingPOItems() throws IOException {

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("itemSelection", "All");
		map.put("poNo", 0);
		map.put("distCode", "1N60000011");
		map.put("isDC", "");
		map.put("isCST", "");
		map.put("purType", "VAT");
		map.put("isGST", "");
		map.put("cstTax", "0");
		map.put("category", "0");
		map.put("outletId", 101);
		map.put("csvUpload", false); // Boolean value
		map.put("itemType", 0);

		List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
		ObjectMapper mapper = new ObjectMapper();

		for (Entry<String, Object> entry : map.entrySet()) {
			String key = entry.getKey();
			Object val = map.get(key);

			// Check if the value is of type Boolean
			if (val instanceof Boolean) {
				// Typecast the value to Boolean and then convert to String
				Boolean booleanValue = (Boolean) val;
				String value = booleanValue.toString();

				nameValuePairs.add(new BasicNameValuePair(key, value));
			} else

			if (val instanceof Integer) {
				Integer intval = (Integer) val;
				String value = intval.toString();

				nameValuePairs.add(new BasicNameValuePair(key, value));

			} else {
				String keys = entry.getKey();
				String value = (String) entry.getValue();
				nameValuePairs.add(new BasicNameValuePair(keys, value));

			}

		}
		Object o[] = nameValuePairs.toArray();
		String[] stringArray = new String[o.length];
		for (int i = 0; i < o.length; i++) {
			stringArray[i] = String.valueOf(o[i]);
		}
		System.out.println("String Array:");
		for (String value : stringArray) {
			System.out.println(value);

		}
		ObjectNode jsonNode = mapper.createObjectNode();

		// Process each element in the array
		for (String pair : stringArray) {
			// Split the pair into key and value
			String[] keyValue = pair.split("=", 2);
			if (keyValue.length == 2) {
				// Add key-value pair to the JSON object
				jsonNode.put(keyValue[0], keyValue[1]);
			} else if (keyValue.length == 1) {
				// Handle cases where the value is empty
				jsonNode.put(keyValue[0], "");
			}
		}

		// Convert ObjectNode to JSON string
		String jsonString = jsonNode.toString();
		System.out.println("JSON String: " + jsonString);

		org.apache.http.impl.client.CloseableHttpClient client = HttpClients.createDefault();
		HttpPost post = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/items");

		StringEntity stringEntity = new StringEntity(jsonString);
		post.setEntity(stringEntity);
		post.setHeader("Accept", "application/json");
		post.setHeader("Content-type", "application/json");
		post.setHeader("Cookie", getCookieID());
		org.apache.http.client.methods.CloseableHttpResponse response = client.execute(post);
		System.out.println("Status: " + response.getStatusLine());
		HttpEntity entity = response.getEntity();
		if (entity != null) {
			// Get the response content as a string
			String responseBody = EntityUtils.toString(entity);
			System.out.println("Response content: " + responseBody);
		}

	}

	@Test
	public void changeSellingItems() throws IOException {

		Map<String, Object> data = new HashMap<String, Object>();
		data.put("productType", "1");
		data.put("type", "S");
		data.put("base", "0");
		data.put("groupCode", "");
		data.put("bulkType", "");
		data.put("spBasedOn", "0");
		data.put("applyFor", "0");
		data.put("refOutlet", "");
		data.put("refArea", "");
		data.put("catCode", "");
		data.put("catValueCode", "");
		data.put("itemCode", "4");
		data.put("isChildItems", "false");
		data.put("hstock", "false");
		data.put("catName", "");
		List<NameValuePair> nameValuePairs = new ArrayList<NameValuePair>();
		ObjectMapper mapper = new ObjectMapper();

		for (Entry<String, Object> entry : data.entrySet()) {
			String key = entry.getKey();
			String value = (String) entry.getValue();
			nameValuePairs.add(new BasicNameValuePair(key, value));
		}
		Object o[] = nameValuePairs.toArray();
		String[] stringArray = new String[o.length];
		for (int i = 0; i < o.length; i++) {
			stringArray[i] = String.valueOf(o[i]);
		}
		System.out.println("String Array:");
		for (String value : stringArray) {
			System.out.println(value);

		}
		ObjectNode jsonNode = mapper.createObjectNode();

		// Process each element in the array
		for (String pair : stringArray) {
			// Split the pair into key and value
			String[] keyValue = pair.split("=", 2);
			if (keyValue.length == 2) {
				// Add key-value pair to the JSON object
				jsonNode.put(keyValue[0], keyValue[1]);
			} else if (keyValue.length == 1) {
				// Handle cases where the value is empty
				jsonNode.put(keyValue[0], "");
			}
		}

		// Convert ObjectNode to JSON string
		String jsonString = jsonNode.toString();
		System.out.println("JSON String: " + jsonString);

		org.apache.http.impl.client.CloseableHttpClient client = HttpClients.createDefault();
		HttpPost post = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items");

		StringEntity stringEntity = new StringEntity(jsonString);
		post.setEntity(stringEntity);
		post.setHeader("Accept", "application/json");
		post.setHeader("Content-type", "application/json");
		post.setHeader("Cookie", getCookieID());
		org.apache.http.client.methods.CloseableHttpResponse response = client.execute(post);
		System.out.println("Status: " + response.getStatusLine());
		HttpEntity entity = response.getEntity();
		if (entity != null) {
			// Get the response content as a string
			String responseBody = EntityUtils.toString(entity);
			System.out.println("Response content: " + responseBody);
		}

	}

	@Test
	public void serializeDeserializeJavaValue() throws IOException {
		CloseableHttpClient httpClient = HttpClients.createDefault();

		Map<String, Object> map = new HashMap<String, Object>();
		map.put("itemSelection", "All");
		map.put("poNo", 0);
		map.put("distCode", "1N60000011");
		map.put("isDC", "");
		map.put("isCST", "");
		map.put("purType", "VAT");
		map.put("isGST", "");
		map.put("cstTax", "0");
		map.put("category", "0");
		map.put("outletId", 101);
		map.put("csvUpload", false); // Boolean value
		map.put("itemType", 0);

		ObjectMapper mapper = new ObjectMapper();

		// Create a POJO Class based on the Reuquest Type and convert into java object
		// value.
		ItemDetails items = mapper.convertValue(map, ItemDetails.class);
		System.out.println(items);

		String stringValue = mapper.writeValueAsString(items);
		HttpPost postRequest = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/items");
		postRequest.setHeader("content-type", "application/json");
		postRequest.addHeader("cookie", getCookieID());

		StringEntity params = new StringEntity(stringValue);
		params.setContentType("application/json");
		postRequest.setEntity(params);

		HttpResponse response = httpClient.execute(postRequest);

		HttpEntity responseEntity = response.getEntity();

		System.out.println("Response Status: " + response.getStatusLine());

		if (responseEntity != null) {
			System.out.println("Response Content: " + responseEntity.getContent().toString());

		}

	}

	@Test
	public void salesOrderTest() {
		OkHttpClient client = new OkHttpClient();
		String filepath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\salesorder.json";

		StringBuilder contentBuilder = new StringBuilder();

		try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {
			String line;
			while ((line = br.readLine()) != null) {
				contentBuilder.append(line).append(System.lineSeparator());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		String content = contentBuilder.toString();

		MediaType mediaType = MediaType.parse("application/json");
		RequestBody requestBody = RequestBody.create(content, mediaType);

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/clusterportal/raiseso")
				.post(requestBody).addHeader("Cookie", getCookieID()).build();

		try {
			Response response = client.newCall(request).execute();
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}
			System.out.println(response.body().string());

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void raisePurchaseOrder() throws IOException {

		StringBuilder sb = new StringBuilder();

		// Create the JSON object
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("buttonCaption", "Save and Send");
		jsonObject.put("targetOutletId", 101);
		jsonObject.put("shipToOutletId", 101);
		jsonObject.put("locationId", "1");
		jsonObject.put("expiryDate", "2572-03-01");
		jsonObject.put("poDate", "31/07/2024");
		jsonObject.put("deliveryDate", "2298-05-16");
		jsonObject.put("supplierId", "1N60000011");
		jsonObject.put("poRemarks", "Testing-123");
		jsonObject.put("poType", "All");
		jsonObject.put("categoryId", 0);
		jsonObject.put("freightCharge", 0);
		jsonObject.put("cashDiscPerc", "0");
		jsonObject.put("cashDiscAmount", 0);
		jsonObject.put("cessAmount", 0);
		jsonObject.put("cessPerc", 0);
		jsonObject.put("edCessAmount", 0);
		jsonObject.put("edCessPerc", 0);
		jsonObject.put("addiEdCessAmount", 0);
		jsonObject.put("addiEdCessPerc", 0);
		jsonObject.put("exciseDutyAmount", 0);
		jsonObject.put("exciseDutyPerc", 0);
		jsonObject.put("packAmount", 0);
		jsonObject.put("extraCessAmount", 0);
		jsonObject.put("poNo", "");
		jsonObject.put("poAmount", 1000);

		// Create itemDetails array
		JSONArray itemDetails = new JSONArray();
		JSONObject item = new JSONObject();
		item.put("cp_id", 0);
		item.put("itemCode", 1);
		item.put("costPrice", 100);
		item.put("uomQty", 10);
		item.put("uomType", "Unit");
		item.put("convFactor", 1);
		item.put("purchaseDiscPerc", 0);
		item.put("purchaseDiscAmount", 0);
		item.put("sellingPrice", 200);
		item.put("mrp", 200);
		item.put("freeQty", 0);
		item.put("tax", 0);
		item.put("taxAmount", 0);
		item.put("amount", 1000);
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
		item.put("netOrderRate", 1000);
		item.put("gstTaxCode", 0);

		itemDetails.put(item);
		jsonObject.put("itemDetails", itemDetails);

		// Add an empty array for storeAllocation
		jsonObject.put("storeAllocation", new JSONArray());

		// Append JSON to StringBuilder
		sb.append(jsonObject.toString(4)); // Pretty print with indentation of 4 spaces

		// Print the StringBuilder content
		System.out.println(sb.toString());

		OkHttpClient client = new OkHttpClient.Builder().followRedirects(true).build();

		MediaType mediaType = MediaType.parse("application/json");
		RequestBody requestBody = RequestBody.create(sb.toString(), mediaType);

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO")
				.post(requestBody).addHeader("Cookie", getCookieID()).build();
		CookieManager cookie = new CookieManager();
		cookie.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
		CookieHandler.setDefault(cookie);

		Response response = client.newCall(request).execute();
		System.out.println(response.body().string());

	}

	@Test
	public void uploadCSVForPO() throws FileNotFoundException, IOException {
		String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/importcsv";

		File uploadFile = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\commoncp.csv");

		// Create URL and HttpURLConnection
		URL url = new URL(apiUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		// Set up connection
		connection.setRequestMethod("POST");
		connection.setDoOutput(true); // Allow output (i.e., sending data to the server)
		connection.setRequestProperty("Content-Type",
				"multipart/form-data; boundary=" + java.util.UUID.randomUUID().toString());
		connection.setRequestProperty("Cookie", getCookieID());
		String a = "file";
		// Create output stream writer
		try (OutputStream outputStream = connection.getOutputStream();
				PrintWriter writer = new PrintWriter(new OutputStreamWriter(outputStream, "UTF-8"), true);
				FileInputStream fileInputStream = new FileInputStream(uploadFile)) {

			// Start boundary
			writer.append("--" + connection.getRequestProperty("Content-Type").split("=")[1]).append("\r\n");

			writer.append(
					"Content-Disposition: form-data; name=\"" + a + "\"; filename=\"" + uploadFile.getName() + "\"")
					.append("\r\n");
			writer.append("Content-Type: application/octet-stream").append("\r\n");
			writer.append("\r\n").flush();
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = fileInputStream.read(buffer)) != -1) {
				outputStream.write(buffer, 0, bytesRead);
			}
			outputStream.flush();

			// End boundary

			writer.append("\r\n").flush();
			writer.append("--" + connection.getRequestProperty("Content-Type").split("=")[1] + "--").append("\r\n")
					.flush();

			// Get response code
			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read response
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				System.out.println("Response: " + response.toString());
			}
		} finally {
			// Disconnect and close resources
			connection.disconnect();
		}
	}

	@Test
	public void mailStatusForPO() throws IOException {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/bulkpo/mailStatus";
		String resBody = sendGetRequest(url);
		System.out.println(resBody);
	}

	public String sendGetRequest(String url) throws IOException {
		OkHttpClient client = new OkHttpClient();
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();
		try (Response response = client.newCall(request).execute()) {
			String responseBody = response.body().string();
			return responseBody;
		}
	}

	@Test
	public void changeSellingItemsList() throws IOException {

		String postURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		Map<String, String> data = new HashMap<>();
		data.put("productType", "1");
		data.put("type", "S");
		data.put("base", "0");
		data.put("groupCode", "");
		data.put("bulkType", "");
		data.put("spBasedOn", "0");
		data.put("applyFor", "0");
		data.put("refOutlet", "");
		data.put("refArea", "");
		data.put("catCode", "");
		data.put("catValueCode", "");
		data.put("itemCode", "4");
		data.put("isChildItems", "false");
		data.put("hstock", "false");
		data.put("catName", "");

		JSONObject object = getJSONFromUrl(postURL, data);
		System.out.println("The Response data Returned From the Server is :" + object.toString());

	}

	public JSONObject getJSONFromUrl(String str_url, Map<String, String> data) throws IOException {

		JSONObject jObj = null;

		URL url = new URL(str_url);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		connection.addRequestProperty("Content-type", "application/json");
		connection.addRequestProperty("Cookie", getCookieID());
		connection.setDoOutput(true);

		OutputStream osObj = connection.getOutputStream();

		String urlEncodedString = getEncodedParams(data);
		String decodedString = URLDecoder.decode(urlEncodedString, "UTF-8");

		// Split into key-value pairs
		String[] pairs = decodedString.split("&");

		// Create a map to hold key-value pairs
		Map<String, String> map = new HashMap<>();
		for (String pair : pairs) {
			String[] keyValue = pair.split("=");
			String key = keyValue[0];
			String value = keyValue.length > 1 ? keyValue[1] : ""; // Handle cases where value is empty
			map.put(key, value);
		}

		// Convert map to JSON using Gson
		Gson gson = new Gson();
		String json = gson.toJson(map);

		// Print JSON
		System.out.println("Converted JSON:");
		System.out.println(json);
		osObj.write(json.getBytes());

		// closing the output stream
		osObj.flush();
		osObj.close();
		int respCode = connection.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + connection.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {

			InputStreamReader irObj = new InputStreamReader(connection.getInputStream());
			BufferedReader reader = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = reader.readLine()) != null) {
				sb.append(input + "\n");
			}
			reader.close();
			connection.disconnect();

			String input1 = sb.toString();
			jObj = new JSONObject(input1);

		}
		return jObj;
	}

	// try parse the string to a JSON object. There are better ways to parse data.

	public String getEncodedParams(Map<String, String> data) {
		StringBuilder encodedFormData = new StringBuilder();
		try {
			for (Map.Entry<String, String> entry : data.entrySet()) {
				if (encodedFormData.length() > 0) {
					encodedFormData.append("&");
				}
				encodedFormData.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
				encodedFormData.append("=");
				encodedFormData.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
			}
			System.out.println("Encoded Form Data: " + encodedFormData.toString());
		} catch (UnsupportedEncodingException e) {
			System.err.println("Error encoding form data: " + e.getMessage());
		}
		return encodedFormData.toString();
	}

	@Test
	public void requestProcessUsingURLFormEncoding() throws ClientProtocolException, IOException {

		String a = null;
		String postURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		HttpPost post = new HttpPost(postURL);

		List<NameValuePair> params = new ArrayList<NameValuePair>();
		params.add(new BasicNameValuePair("productType", "1"));
		params.add(new BasicNameValuePair("type", "S"));
		params.add(new BasicNameValuePair("base", "0"));
		params.add(new BasicNameValuePair("groupCode", ""));
		params.add(new BasicNameValuePair("bulkType", ""));
		params.add(new BasicNameValuePair("spBasedOn", "0"));
		params.add(new BasicNameValuePair("applyFor", "0"));
		params.add(new BasicNameValuePair("refOutlet", ""));
		params.add(new BasicNameValuePair("refArea", ""));
		params.add(new BasicNameValuePair("catCode", ""));
		params.add(new BasicNameValuePair("catValueCode", ""));
		params.add(new BasicNameValuePair("itemCode", "29"));
		params.add(new BasicNameValuePair("isChildItems", "true"));
		params.add(new BasicNameValuePair("hstock", "true"));
		params.add(new BasicNameValuePair("catName", ""));

		UrlEncodedFormEntity ent = new UrlEncodedFormEntity(params, "UTF-8");
		post.setEntity(ent);
		post.addHeader("Cookie", getCookieID());
		post.addHeader("Content-Type", "application/json");

		CloseableHttpClient httpClient = HttpClients.createDefault();
		CloseableHttpResponse responsePOST = httpClient.execute(post);
		BufferedReader reader = new BufferedReader(new InputStreamReader(responsePOST.getEntity().getContent()), 2048);

		if (responsePOST != null) {
			StringBuilder sb = new StringBuilder();
			String line = null;
			while ((line = reader.readLine()) != null) {
				System.out.println(" line : " + line);
				a = sb.append(line).toString();
			}

			System.out.println(a);

		}

	}

	@Test
	public void fetchTaxDataForPO() {
		String urlString = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/taxPerc?outletId=101&distName=1N60000011";

		// Create a StringBuilder to hold the response
		StringBuilder response = new StringBuilder();

		HttpURLConnection connection = null;
		BufferedReader reader = null;

		try {
			// Create a URL object
			URL url = new URL(urlString);

			// Open a connection to the URL
			connection = (HttpURLConnection) url.openConnection();

			// Set the request method to GET
			connection.setRequestMethod("GET");

			// Optionally, set request headers
			connection.setRequestProperty("Accept", "application/json");
			connection.setRequestProperty("Cookie", getCookieID());

			// Get the response code
			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read the response if the request was successful
			if (responseCode == HttpURLConnection.HTTP_OK) {
				reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				String line;

				while ((line = reader.readLine()) != null) {
					response.append(line).append(System.lineSeparator());
				}

				// Print the response
				System.out.println("Response Body:");
				System.out.println(response.toString());
			} else {
				System.out.println("GET request failed.");
			}
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// Close resources
			if (reader != null) {
				try {
					reader.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	@Test
	public void supplierDetailsFetch() {

		try {
			// Perform a GET request
			kong.unirest.core.HttpResponse<String> response = Unirest
					.get("http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/supplier")
					.header("Accept", "application/json").header("Cookie", getCookieID()).queryString("outletID", "101")
					.asString();

			// Get the status code
			int statusCode = response.getStatus();
			System.out.println("Response Code: " + statusCode);

			// Get the response body
			String responseBody = response.getBody();
			System.out.println("Response Body:");
			System.out.println(responseBody);

		} catch (UnirestException e) {
			e.printStackTrace();
		} finally {
			// Clean up resources
			Unirest.shutDown();
		}
	}

	@Test
	public void locationDetailsForPO() {
		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/location?outletID=101";

		// Create a Request object
		Request request = new Request.Builder().url(url).header("Accept", "application/json")
				.header("Cookie", getCookieID()).build();

		// Execute the GET request
		try (Response response = client.newCall(request).execute()) {
			// Check if the response is successful
			if (response.isSuccessful()) {
				// Get the response body
				String responseBody = response.body().string();
				System.out.println("Response Body:");
				System.out.println(responseBody);
			} else {
				System.out.println("GET request failed with status code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void loadUOMDetails() throws IOException {

		Gson gson = new Gson();

		// Create a JSON object
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("search", "");
		jsonObject.addProperty("notIn", "0");

		// Convert JSON object to string
		String jsonString = gson.toJson(jsonObject);

		// Print the JSON string
		System.out.println(jsonString);
		String postURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/uomType";
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

			// Create an instance of HttpPost
			HttpPost post = new HttpPost(postURL);

			// Set the request headers
			post.setHeader("Content-Type", "application/json");
			post.setHeader("Accept", "application/json");
			post.setHeader("Cookie", getCookieID());

			// Set the JSON string entity to the POST request
			StringEntity stringEntity = new StringEntity(jsonString);
			post.setEntity(stringEntity);

			// Execute the POST request
			HttpResponse response = httpClient.execute(post);

			// Handle the response
			HttpEntity responseEntity = response.getEntity();
			if (responseEntity != null) {
				// Convert response entity to string
				String responseBody = EntityUtils.toString(responseEntity);
				System.out.println("Response Code: " + response.getStatusLine().getStatusCode());
				System.out.println("Response Body: " + responseBody);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void conversionTypes() {
		Gson gson = new Gson();

		// Create a JSON object
		JsonObject jsonObject = new JsonObject();
		jsonObject.addProperty("search", "");
		jsonObject.addProperty("notIn", "0");

		// Convert JSON object to string
		final String jsonString = gson.toJson(jsonObject);
		final String POST_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/conversionTypes";

		// Print the JSON string
		System.out.println(jsonString);
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create and configure HttpPost request
			HttpPost httpPost = createHttpPost(POST_URL, jsonString);

			// Execute the request and handle the response
			String responseBody = executeRequest(httpClient, httpPost);
			System.out.println("Response body:");
			System.out.println(responseBody);

		} catch (IOException e) {
			System.err.println("Error executing HTTP request: " + e.getMessage());
		}
	}

	private HttpPost createHttpPost(String url, String jsonInput) throws IOException {
		HttpPost httpPost = new HttpPost(url);
		StringEntity entity = new StringEntity(jsonInput);
		httpPost.setEntity(entity);
		httpPost.setHeader("Content-Type", "application/json");
		httpPost.setHeader("Cookie", getCookieID());
		return httpPost;
	}

	private static String executeRequest(CloseableHttpClient httpClient, HttpPost httpPost) throws IOException {
		ResponseHandler<String> responseHandler = new BasicResponseHandler();
		HttpResponse response = httpClient.execute(httpPost, HttpClientContext.create());
		return responseHandler.handleResponse(response);
	}

	@Test
	public void saveConversionData() {

		CloseableHttpClient httpClient = HttpClients.createDefault();
		ObjectMapper objectMapper = new ObjectMapper();

		try {
			// Define the endpoint URL
			String endpointUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/save-hq?selectAll=0";

			// Create HttpPost request
			HttpPost httpPost = new HttpPost(endpointUrl);

			// Set headers (if needed)
			httpPost.setHeader("Content-Type", "application/json");

			String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\conversionRequestData.json";
			try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
				StringBuilder stringBuilder = new StringBuilder();
				String line;

				while ((line = reader.readLine()) != null) {
					stringBuilder.append(line);
					stringBuilder.append("\n"); // Append newline character
				}

				String content = stringBuilder.toString();

				System.out.println("File content:");
				System.out.println(content);

				StringEntity entity = new StringEntity(content, ContentType.APPLICATION_JSON);
				httpPost.setEntity(entity);
			} catch (UnsupportedCharsetException e) {

				e.printStackTrace();
			}
			httpPost.addHeader("Cookie", getCookieID());
			// Execute the request
			HttpResponse response = httpClient.execute(httpPost);

			// Handle the response
			int statusCode = response.getStatusLine().getStatusCode();
			System.out.println("Response Status Code: " + statusCode);

			HttpEntity responseEntity = response.getEntity();
			if (responseEntity != null) {

				String jsonResponseString = EntityUtils.toString(responseEntity);
				System.out.println(jsonResponseString);

				ApiResponse reqData = objectMapper.readValue(jsonResponseString, ApiResponse.class);

				System.out.println("Deserialized User Object: " + reqData);
				ApiResponse responsedata = new ApiResponse("Success", "success");

				String json = objectMapper.writeValueAsString(responsedata);

				Assert.assertEquals(jsonResponseString, json);
			}

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				httpClient.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	@Test
	public void itemInfoForUOMTypes() throws IOException {

		String itemName = ""; // Empty or actual value
		String itemCode = ""; // Empty or actual value
		String isMapped = "no"; // Example value
		String selectAll = "1"; // Example value

		String encodedItemName = URLEncoder.encode(itemName, StandardCharsets.UTF_8.toString());
		String encodedItemCode = URLEncoder.encode(itemCode, StandardCharsets.UTF_8.toString());
		String encodedIsMapped = URLEncoder.encode(isMapped, StandardCharsets.UTF_8.toString());
		String encodedSelectAll = URLEncoder.encode(selectAll, StandardCharsets.UTF_8.toString());

		// Construct the query string
		String queryString = "itemName=" + encodedItemName + "&itemCode=" + encodedItemCode + "&isMapped="
				+ encodedIsMapped + "&selectAll=" + encodedSelectAll;

		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info";
		String encodedUrl = Base64.getUrlEncoder().encodeToString(baseUrl.getBytes());
		byte[] decodedBytes = Base64.getUrlDecoder().decode(encodedUrl);
		String decodedUrl = new String(decodedBytes);

		String completeUrl = decodedUrl + "?" + queryString;

		System.out.println("Complete URL: " + completeUrl);

		URL url = new URL(completeUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("GET");
		connection.setRequestProperty("Cookie", getCookieID());

		// Get the response code
		int responseCode = connection.getResponseCode();
		System.out.println("Response Code: " + responseCode);

		// Read the response
		BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
		String inputLine;
		StringBuilder response = new StringBuilder();

		while ((inputLine = in.readLine()) != null) {
			response.append(inputLine);
		}
		in.close();

		// Print the response
		System.out.println("Response: " + response.toString());

	}

	@Test
	public void saveConvData() {

		ItemConvData convData = new ItemConvData();
		convData.setSlNo("1");
		convData.setBaseQty("12");
		convData.setUomCode("5");
		convData.setConvQty("12");
		convData.setConvUOM("0");
		convData.setConvUnit("1");
		convData.setUomPrice("0");
		convData.setUomTypeCode("1");
		convData.setAllowedUom("4");
		convData.setIsApplicableOnline("true");
		convData.setSymbol("=");
		convData.setConvType("UOM");
		convData.setDivQty("12");

		ItemData itemData = new ItemData();
		itemData.setItemName("APPLE");
		itemData.setItemCode("145");
		itemData.setIsMapped("No");
		List<ItemConvData> itemConvDataList = new ArrayList<>();
		itemConvDataList.add(convData);
		itemData.setItemConvData(itemConvDataList);

		List<ItemData> itemDataList = new ArrayList<>();
		itemDataList.add(itemData);

		RequestDataJson response = new RequestDataJson(itemDataList, "Save", "ItemConversionService");

		Gson gson = new Gson();
		String jsonBody = gson.toJson(response);
		System.out.println(jsonBody);

		try {
			// Make a POST request using Unirest
			kong.unirest.core.HttpResponse<String> responsebody = Unirest
					.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/save-hq?selectAll=0")
					.header("Content-Type", "application/json").header("Cookie", getCookieID()).body(jsonBody)
					.asString();

			// Print response
			System.out.println("Response status: " + responsebody.getStatus());
			System.out.println("Response body:\n" + responsebody.getBody());
		} catch (UnirestException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void ingredientItemsFetchingForItemGroup() {

		OkHttpClient client = new OkHttpClient();

		// Define the URL for the GET request
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/detail/1/56";

		// Create a Request object
		Request request = new Request.Builder().url(url).header("Accept", "application/json")
				.header("Cookie", getCookieID()).build();

		// Execute the GET request
		try (Response response = client.newCall(request).execute()) {
			// Check if the response is successful
			if (response.isSuccessful()) {
				// Get the response body
				String responseBody = response.body().string();
				System.out.println("Response Body:");
				System.out.println(responseBody);
			} else {
				System.out.println("GET request failed with status code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void pricelevelOutletInfo() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/priceLevelOutletInf?priceLevel=115"; // Example
																												// URL

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful() && response.body() != null) {
				String responseBody = response.body().string();
				System.out.println("Response: " + responseBody);
			} else {
				System.out.println("Request failed with code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void loadPricelevelData() throws IOException {
		Map<String, Object> map = null;
		String jsonString = "{\n" + "    \"priceLevel\": \"115\",\n" + "    \"itemList\": [],\n"
				+ "    \"suppliers\": [],\n" + "    \"manufacturers\": [],\n" + "    \"categoryList\": [],\n"
				+ "    \"priceLevelType\": \"2\",\n" + "    \"loadAllItems\": \"False\",\n"
				+ "    \"basedOnFilter\": false,\n" + "    \"categoryid\": \"\",\n" + "    \"refOutletId\": \"101\"\n"
				+ "}";

		// Create ObjectMapper
		ObjectMapper mapper = new ObjectMapper();

		try {
			// Parse JSON string to JsonNode
			com.fasterxml.jackson.databind.JsonNode rootNode = mapper.readTree(jsonString);

			// Convert JsonNode to Map
			map = new HashMap<>();
			Iterator<Entry<String, com.fasterxml.jackson.databind.JsonNode>> fields = rootNode.fields();
			while (fields.hasNext()) {
				Entry<String, com.fasterxml.jackson.databind.JsonNode> field = fields.next();
				String key = field.getKey();
				com.fasterxml.jackson.databind.JsonNode valueNode = field.getValue();

				// Convert JsonNode value to appropriate Java type
				if (valueNode.isTextual()) {
					map.put(key, valueNode.asText());
				} else if (valueNode.isBoolean()) {
					map.put(key, valueNode.asBoolean());
				} else if (valueNode.isArray()) {
					// Convert JsonNode array to List
					map.put(key, mapper.convertValue(valueNode, List.class));
				} else if (valueNode.isObject()) {
					// Convert nested JsonNode object to Map
					map.put(key, mapper.convertValue(valueNode, Map.class));
				} else {
					map.put(key, valueNode.toString());
				}
			}

			// Print the Map
			System.out.println("Map: " + map);

		} catch (IOException e) {
			e.printStackTrace();
		}

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/loadPriceLevelData";
		ObjectMapper objectMapper = new ObjectMapper();
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpPost httpPost = new HttpPost(url);

			// Convert Map to JSON string
			String jsonInputString = objectMapper.writeValueAsString(map);

			// Set the entity with JSON string
			StringEntity stringEntity = new StringEntity(jsonInputString);
			stringEntity.setContentType("application/json");
			httpPost.setHeader("Cookie", getCookieID());
			httpPost.setEntity(stringEntity);

			// Execute the request
			HttpResponse response = httpClient.execute(httpPost);
			HttpEntity responseEntity = response.getEntity();

			if (responseEntity != null) {
				String responseString = EntityUtils.toString(responseEntity);
				System.out.println("Response: " + responseString);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void priceleveldataload() {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/loadPriceLevelData";

		// Create a Map to send in the request body
		Map<String, Object> requestData = new HashMap<>();
		requestData.put("priceLevel", "115");
		requestData.put("itemList", new String[] {});
		requestData.put("suppliers", new String[] {});
		requestData.put("manufacturers", new String[] {});
		requestData.put("categoryList", new String[] {});
		requestData.put("priceLevelType", "2");
		requestData.put("loadAllItems", "False");
		requestData.put("basedOnFilter", false);
		requestData.put("categoryid", "");
		requestData.put("refOutletId", "101");

		ObjectMapper objectMapper = new ObjectMapper();
		OkHttpClient client = new OkHttpClient();

		try {
			// Convert Map to JSON string
			String jsonInputString = objectMapper.writeValueAsString(requestData);

			// Create RequestBody
			RequestBody body = RequestBody.create(jsonInputString, MediaType.parse("application/json; charset=utf-8"));

			// Create Request
			Request request = new Request.Builder().url(url).post(body).addHeader("Cookie", getCookieID()).build();

			// Execute the request
			try (Response response = client.newCall(request).execute()) {
				if (response.isSuccessful() && response.body() != null) {
					String responseString = response.body().string();
					System.out.println("Response: " + responseString);
				} else {
					System.out.println("Request failed with code: " + response.code());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void editPriceLevelData() throws IOException {
		Map<String, Object> map = null;
		String jsonString = "{\r\n" + "    \"priceLevelName\": \"ItemBasedPriceLevel\",\r\n"
				+ "    \"priceLevelShortName\": \"It\",\r\n" + "    \"priceLevelStatus\": \"1\",\r\n"
				+ "    \"priceLevelType\": \"3\",\r\n" + "    \"oldPriceLevelName\": \"12345678901234567890\",\r\n"
				+ "    \"oldPriceLevelShortName\": \"sdddd\",\r\n" + "    \"priceLevelCode\": 113\r\n" + "}";
		// Create ObjectMapper
		ObjectMapper mapper = new ObjectMapper();

		try {
			// Parse JSON string to JsonNode
			com.fasterxml.jackson.databind.JsonNode rootNode = mapper.readTree(jsonString);

			// Convert JsonNode to Map
			map = new HashMap<>();
			Iterator<Entry<String, com.fasterxml.jackson.databind.JsonNode>> fields = rootNode.fields();
			while (fields.hasNext()) {
				Entry<String, com.fasterxml.jackson.databind.JsonNode> field = fields.next();
				String key = field.getKey();
				com.fasterxml.jackson.databind.JsonNode valueNode = field.getValue();

				// Convert JsonNode value to appropriate Java type
				if (valueNode.isTextual()) {
					map.put(key, valueNode.asText());
				} else if (valueNode.isBoolean()) {
					map.put(key, valueNode.asBoolean());
				} else if (valueNode.isArray()) {
					// Convert JsonNode array to List
					map.put(key, mapper.convertValue(valueNode, List.class));
				} else if (valueNode.isObject()) {
					// Convert nested JsonNode object to Map
					map.put(key, mapper.convertValue(valueNode, Map.class));
				} else {
					map.put(key, valueNode.toString());
				}
			}

			// Print the Map
			System.out.println("Map: " + map);

		} catch (IOException e) {
			e.printStackTrace();
		}

		String posturl = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/editPriceLevel";
		ObjectMapper objectMapper = new ObjectMapper();
		String jsonInputString = objectMapper.writeValueAsString(map);
		System.out.println(jsonInputString);
		URL urlObj = new URL(posturl);
		HttpURLConnection postCon = (HttpURLConnection) urlObj.openConnection();
		postCon.setRequestMethod("POST");
		postCon.setRequestProperty("Cookie", getCookieID());
		// Setting the message content type as JSON
		postCon.setRequestProperty("Content-Type", "application/json");
		postCon.setDoOutput(true);
		// for writing the message content to the server
		OutputStream osObj = postCon.getOutputStream(); // For Writing the data to the Server
		osObj.write(jsonInputString.getBytes()); // Returns an output stream that writes to this connection.
		// closing the output stream
		osObj.flush();
		osObj.close();
		int respCode = postCon.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + postCon.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {

			InputStreamReader irObj = new InputStreamReader(postCon.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) { // true
				sb.append(input);
			}
			br.close();

			postCon.disconnect();
			// printing the response
			System.out.println(sb.toString());
		} else {
			// connection was not successful
			System.out.println("POST Request did not work.");
		}
	}

	@Test
	public void createNewPriceLevel() throws IOException {

		String postURL = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/newPriceLevel";
		String jsonString = "{\n" + "    \"priceLevelName\": \"NewPricelevel123\",\n"
				+ "    \"priceLevelShortName\": \"p\",\n" + "    \"priceLevelStatus\": \"1\",\n"
				+ "    \"priceLevelType\": \"5\",\n" + "    \"oldPriceLevelName\": \"\",\n"
				+ "    \"oldPriceLevelShortName\": \"\",\n" + "    \"priceLevelCode\": 0\n" + "}";

		ObjectMapper objectMapper = new ObjectMapper();
		Map<String, Object> map = new HashMap<>();

		try {
			// Parse JSON string to JsonNode
			com.fasterxml.jackson.databind.JsonNode jsonNode = objectMapper.readTree(jsonString);

			// Iterate over fields and add to map
			Iterator<Entry<String, com.fasterxml.jackson.databind.JsonNode>> fields = jsonNode.fields();
			while (fields.hasNext()) {
				Entry<String, com.fasterxml.jackson.databind.JsonNode> field = fields.next();
				map.put(field.getKey(), field.getValue().asText());
			}

			// Print the map
			System.out.println("Map: " + map);

		} catch (IOException e) {
			e.printStackTrace();
		}
		URL url = new URL(postURL);
		URLConnection con = url.openConnection();
		HttpURLConnection http = (HttpURLConnection) con;
		http.setRequestMethod("POST"); // PUT is another valid option
		http.addRequestProperty("Cookie", getCookieID());
		http.setDoOutput(true);
		StringJoiner sj = new StringJoiner("&");
		for (Entry<String, Object> entry : map.entrySet())
			sj.add(URLEncoder.encode(entry.getKey(), "UTF-8") + "="
					+ URLEncoder.encode((String) entry.getValue(), "UTF-8"));
		String out = sj.toString();
		String decodedString = URLDecoder.decode(out, "UTF-8");

		// Split into key-value pairs
		String[] pairs = decodedString.split("&");

		// Create a map to hold key-value pairs
		Map<String, String> mapdata = new HashMap<>();
		for (String pair : pairs) {
			String[] keyValue = pair.split("=");
			String key = keyValue[0];
			String value = keyValue.length > 1 ? keyValue[1] : ""; // Handle cases where value is empty
			mapdata.put(key, value);
		}

		// Convert map to JSON using Gson
		Gson gson = new Gson();
		String json = gson.toJson(mapdata);

		// Print JSON
		System.out.println("Converted JSON:");
		System.out.println(json);
		byte[] out1 = json.getBytes();
		int length = out1.length;
		System.out.println(length);
		System.out.println(sj.toString());
		http.setFixedLengthStreamingMode(length);
		http.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
		http.connect();
		OutputStream os = http.getOutputStream();
		os.write(out1);
		os.flush();
		os.close();
		int respCode = http.getResponseCode();
		System.out.println("Response from the server is: \n");
		System.out.println("The POST Request Response Code :  " + respCode);
		System.out.println("The POST Request Response Message : " + http.getResponseMessage());
		if (respCode == HttpURLConnection.HTTP_OK) {
			// reaching here means the connection has been established
			// By default, InputStream is attached to a keyboard.
			// Therefore, we have to direct the InputStream explicitly
			// towards the response of the server
			InputStreamReader irObj = new InputStreamReader(http.getInputStream());
			BufferedReader br = new BufferedReader(irObj);
			String input = null;
			StringBuffer sb = new StringBuffer();
			while ((input = br.readLine()) != null) {
				sb.append(input);
			}
			br.close();
			http.disconnect();
			// printing the response
			System.out.println(sb.toString());

		}

	}

	@Test
	public void getPriceLevelNames() {

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getPriceLevel") // Replace
																															// with
																															// your
																															// URL
				.addHeader("Cookie", getCookieID()).build();

		// Asynchronous request
		client.newCall(request).enqueue(new Callback() {
			@Override
			public void onFailure(Call call, IOException e) {
				e.printStackTrace();
			}

			@Override
			public void onResponse(Call call, Response response) throws IOException {
				if (!response.isSuccessful()) {
					throw new IOException("Unexpected code " + response);
				}

				try (ResponseBody responseBody = response.body()) {
					if (responseBody != null) {
						System.out.println(responseBody.string());
					}
				}
			}
		});
	}

	@Test
	public void getManufactures() {
		OkHttpClient client = new OkHttpClient();

		// Step 3: Build a Request
		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getManufacturers") // Replace with your URL
				.addHeader("Cookie", getCookieID()).build();

		// Step 4: Execute the Request
		try (Response response = client.newCall(request).execute()) {
			// Step 5: Handle the Response
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print the response body
			try (ResponseBody responseBody = response.body()) {
				if (responseBody != null) {
					System.out.println(responseBody.string());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getSuppliers() {
		OkHttpClient client = new OkHttpClient();

		// Step 3: Build a Request
		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getSuppliers") // Replace
																														// with
																														// your
																														// URL
				.addHeader("Cookie", getCookieID()).build();

		// Step 4: Execute the Request
		try (Response response = client.newCall(request).execute()) {
			// Step 5: Handle the Response
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print the response body
			try (ResponseBody responseBody = response.body()) {
				if (responseBody != null) {
					System.out.println(responseBody.string());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getCategory() {
		OkHttpClient client = new OkHttpClient();

		// Step 3: Build a Request
		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getCategory") // Replace
																														// with
																														// your
																														// URL
				.addHeader("Cookie", getCookieID()).build();

		// Step 4: Execute the Request
		try (Response response = client.newCall(request).execute()) {
			// Step 5: Handle the Response
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print the response body
			try (ResponseBody responseBody = response.body()) {
				if (responseBody != null) {
					System.out.println(responseBody.string());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getOutlets() {
		OkHttpClient client = new OkHttpClient();

		// Step 3: Build a Request
		Request request = new Request.Builder().url("http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getOutlets") // Replace
																														// with
																														// your
																														// URL
				.addHeader("Cookie", getCookieID()).build();

		// Step 4: Execute the Request
		try (Response response = client.newCall(request).execute()) {
			// Step 5: Handle the Response
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print the response body
			try (ResponseBody responseBody = response.body()) {
				if (responseBody != null) {
					System.out.println(responseBody.string());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getOutletPriceLevelInfo() {
		OkHttpClient client = new OkHttpClient();

		// Step 3: Build a Request
		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/priceLevelOutletInf?priceLevel=112") // Replace
																												// with
																												// your
																												// URL
				.addHeader("Cookie", getCookieID()).build();

		// Step 4: Execute the Request
		try (Response response = client.newCall(request).execute()) {
			// Step 5: Handle the Response
			if (!response.isSuccessful()) {
				throw new IOException("Unexpected code " + response);
			}

			// Print the response body
			try (ResponseBody responseBody = response.body()) {
				if (responseBody != null) {
					System.out.println(responseBody.string());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void saveFormulaPriceLevel() {
		String posturl = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/savePriceLevelData";
		String jsonString = null;

		ObjectMapper objectMapper = new ObjectMapper();

		try {
			// Create a new ObjectNode
			ObjectNode rootNode = objectMapper.createObjectNode();

			// Create and populate priceleveldtl array
			ArrayNode priceLevelDtlArray = objectMapper.createArrayNode();
			ObjectNode priceLevelDtlNode = objectMapper.createObjectNode();
			priceLevelDtlNode.put("baseLatMrp", 0);
			priceLevelDtlNode.put("baseLatPur", 0);
			priceLevelDtlNode.put("baseLatSelling", 0);
			priceLevelDtlNode.put("basedOn", "Landing Cost");
			priceLevelDtlNode.put("convCode", 0);
			priceLevelDtlNode.put("convFactor", 1);
			priceLevelDtlNode.put("convType", "None");
			priceLevelDtlNode.put("itemCode", "0");
			priceLevelDtlNode.put("landingCost", 0);
			priceLevelDtlNode.put("landingCostWot", 0);
			priceLevelDtlNode.put("markOption", "U ~ Mark Up");
			priceLevelDtlNode.put("oldConvCode", 0);
			priceLevelDtlNode.put("priceLevel", "Amount");
			priceLevelDtlNode.put("roundOffOption", "None");
			priceLevelDtlNode.put("roundOffValue", "0");
			priceLevelDtlNode.put("value", 89);
			priceLevelDtlNode.put("selling", 0);
			priceLevelDtlArray.add(priceLevelDtlNode);

			// Add array and other fields to rootNode
			rootNode.set("priceleveldtl", priceLevelDtlArray);
			rootNode.put("priceLevelCode", "117");
			rootNode.put("priceLevelType", "5");
			rootNode.set("newPriceList", objectMapper.createArrayNode());
			rootNode.set("deletePriceList", objectMapper.createArrayNode());
			rootNode.set("changePriceList", objectMapper.createArrayNode());

			// Convert ObjectNode to JSON string
			jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);

			// Print the JSON string
			System.out.println(jsonString);

		} catch (Exception e) {
			e.printStackTrace();
		}

		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpPost httpPost = new HttpPost(posturl);

			// Set headers
			httpPost.setHeader("Content-Type", "application/json");

			// Set request body
			StringEntity stringEntity = new StringEntity(jsonString);
			httpPost.setEntity(stringEntity);
			httpPost.addHeader("Cookie", getCookieID());

			// Execute request
			HttpResponse response = httpClient.execute(httpPost);
			HttpEntity responseEntity = response.getEntity();

			// Print response
			if (responseEntity != null) {
				String responseString = EntityUtils.toString(responseEntity);
				System.out.println("Response: " + responseString);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void savePriceLevelData() throws ParseException, IOException {
		ObjectMapper objectMapper = new ObjectMapper();

		ObjectNode rootNode = objectMapper.createObjectNode();

		// Create and populate the priceleveldtl array
		ArrayNode priceLevelDtlArray = objectMapper.createArrayNode();
		ObjectNode priceLevelDtlNode = objectMapper.createObjectNode();
		priceLevelDtlNode.put("baseLatMrp", 0);
		priceLevelDtlNode.put("baseLatPur", 0);
		priceLevelDtlNode.put("baseLatSelling", 0);
		priceLevelDtlNode.put("basedOn", "Landing Cost");
		priceLevelDtlNode.put("cmRoi", "100.0");
		priceLevelDtlNode.put("convCode", 0);
		priceLevelDtlNode.put("convFactor", 1);
		priceLevelDtlNode.put("convType", "None");
		priceLevelDtlNode.put("csRoi", "100.0");
		priceLevelDtlNode.put("isAlreadyPresent",
				"<span style = 'color:#3498db;' class = 'glyphicon glyphicon-asterisk'></span>");
		priceLevelDtlNode.put("itemCategory", "SOAP");
		priceLevelDtlNode.put("itemCode", "1");
		priceLevelDtlNode.put("itemName", "HAMAAM");
		priceLevelDtlNode.put("landingCost", 100);
		priceLevelDtlNode.put("landingCostWot", 100);
		priceLevelDtlNode.put("latMrp", "200");
		priceLevelDtlNode.put("latPur", "100");
		priceLevelDtlNode.put("latSelling", "200");
		priceLevelDtlNode.put("markOption", "U ~ Mark Up");
		priceLevelDtlNode.put("oldConvCode", 0);
		priceLevelDtlNode.put("priceLevel", "Amount");
		priceLevelDtlNode.put("roundOffOption", "None");
		priceLevelDtlNode.put("roundOffValue", "0");
		priceLevelDtlNode.put("value", 90);
		priceLevelDtlNode.put("calulatedValue", 190);
		priceLevelDtlNode.put("arrivedPerc", 90);
		priceLevelDtlNode.put("selling", 0);
		priceLevelDtlArray.add(priceLevelDtlNode);

		// Add array and other fields to rootNode
		rootNode.set("priceleveldtl", priceLevelDtlArray);
		rootNode.put("priceLevelCode", "102");
		rootNode.put("priceLevelType", "3");
		rootNode.set("newPriceList", objectMapper.createArrayNode());
		rootNode.set("deletePriceList", objectMapper.createArrayNode());
		rootNode.set("changePriceList", objectMapper.createArrayNode());

		// Convert ObjectNode to JSON string
		String jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(rootNode);

		// Print the JSON string
		System.out.println(jsonString);

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/savePriceLevelData";
		// Print the JSON string
		System.out.println(jsonString);
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpPost httpPost = new HttpPost(url);

			// Set headers
			httpPost.setHeader("Content-Type", "application/json");

			// Set request body
			StringEntity stringEntity = new StringEntity(jsonString);
			httpPost.setEntity(stringEntity);
			httpPost.addHeader("Cookie", getCookieID());

			// Execute request
			HttpResponse response = httpClient.execute(httpPost);
			HttpEntity responseEntity = response.getEntity();

			// Print response
			if (responseEntity != null) {
				String responseString = EntityUtils.toString(responseEntity);
				System.out.println("Response: " + responseString);
			}

		}
	}

	@Test
	public void saveCategoryPriceleveldata() throws JsonProcessingException {

		PriceLevelDtl detail = new PriceLevelDtl(0, 0, 0, "M.R.P", 0, 1, "None",
				"<span style = 'color:#3498db;' class = 'glyphicon glyphicon-asterisk'></span>", "HJ", "3", 0, 0,
				"D ~ Mark Down", 0, "Amount", "None", "10", 1000, 0);
		List<PriceLevelDtl> priceLevelDtlList = new ArrayList<>();
		priceLevelDtlList.add(detail);

		List<Object> emptyList = new ArrayList<>();

		Root root = new Root(priceLevelDtlList, "110", "4", emptyList, emptyList, emptyList);
		System.out.println("Price Level Code: " + root.getPriceLevelCode());
		System.out.println("Price Level Type: " + root.getPriceLevelType());
		for (PriceLevelDtl detailItem : root.getPriceLevelDtl()) {
			System.out.println("Item Code: " + detailItem.getItemCode());
		}

		ObjectMapper objectMapper = new ObjectMapper();

		// Convert Root object to JSON string
		String jsonString = objectMapper.writeValueAsString(root);
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/savePriceLevelData";
			HttpPost httpPost = new HttpPost(url);

			// Set the content type to application/json
			httpPost.setHeader("Content-Type", "application/json");

			// Set the request body with StringEntity
			StringEntity stringEntity = new StringEntity(jsonString);
			httpPost.setEntity(stringEntity);
			httpPost.addHeader("Cookie", getCookieID());

			// Execute the POST request
			HttpResponse response = httpClient.execute(httpPost);

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusLine().getStatusCode());

			// Print the response body
			String responseBody = EntityUtils.toString(response.getEntity());
			System.out.println("Response Body: " + responseBody);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void formulaBasedPriceLevel() {
		String jsonString = null;
		POJO.PriceLevelDtl priceLevelDtl = new POJO.PriceLevelDtl(0, 0, 0, "Landing Cost", "300.0", 0, 1, "None",
				"300.0", "<span style = 'color:#3498db;' class = 'glyphicon glyphicon-asterisk'></span>", "SOAP", "1",
				"HAMAAM", 50, 50, "200", "50", "200", "U ~ Mark Up", 0, "Amount", "None", "0", 90, 140, 180, 0);

		// Create a Root object
		POJO.Root root = new POJO.Root(Collections.singletonList(priceLevelDtl), "102", // priceLevelCode
				"3", // priceLevelType
				Collections.emptyList(), // newPriceList
				Collections.emptyList(), // deletePriceList
				Collections.emptyList() // changePriceList
		);

		// Serialize Root object to JSON string
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			jsonString = objectMapper.writeValueAsString(root);
			System.out.println(jsonString);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create an instance of HttpPost
			String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/savePriceLevelData";
			HttpPost httpPost = new HttpPost(url);

			// Set the content type to application/json
			httpPost.setHeader("Content-Type", "application/json");

			// Set the request body with StringEntity
			StringEntity stringEntity = new StringEntity(jsonString);
			httpPost.setEntity(stringEntity);
			httpPost.addHeader("Cookie", getCookieID());

			// Execute the POST request
			HttpResponse response = httpClient.execute(httpPost);

			// Print the response status code
			System.out.println("Response Status Code: " + response.getStatusLine().getStatusCode());

			// Print the response body
			String responseBody = EntityUtils.toString(response.getEntity());
			System.out.println("Response Body: " + responseBody);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void savePriceLevelDataForFornulaBased() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/savePriceLevelData";

		POJO.PriceLevelDtl priceLevelDtl = new POJO.PriceLevelDtl(0, 0, 0, "Landing Cost", "300.0", 0, 1, "None",
				"300.0", "<span style = 'color:#3498db;' class = 'glyphicon glyphicon-asterisk'></span>", "SOAP", "1",
				"HAMAAM", 50, 50, "200", "50", "200", "U ~ Mark Up", 0, "Amount", "None", "0", 90, 140, 180, 0);

		// Create a Root object
		POJO.Root root = new POJO.Root(Collections.singletonList(priceLevelDtl), "102", // priceLevelCode
				"3", // priceLevelType
				Collections.emptyList(), // newPriceList
				Collections.emptyList(), // deletePriceList
				Collections.emptyList() // changePriceList
		);

		try {
			String a = postJSON(url, root);
			System.out.println(a);
		} catch (ClientProtocolException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public String postJSON(String urlToRead, Object o) throws ClientProtocolException, IOException {
		Gson gson = new Gson();

		String result = "";
		CloseableHttpClient httpClient = HttpClients.createDefault();
		try {
			HttpPost postRequest = new HttpPost(urlToRead);
			postRequest.setHeader("content-type", "application/json");

			String jsonString = gson.toJson(o);
			StringEntity params = new StringEntity(jsonString);
			params.setContentType("application/json");
			postRequest.setEntity(params);
			postRequest.addHeader("Cookie", getCookieID());
			ResponseHandler<String> responseHandler = new BasicResponseHandler();
			result = httpClient.execute(postRequest, responseHandler);
		} finally {
			httpClient.close();
			;
		}
		return result;
	}

	@Test
	public void fetchItemsForSupplierMaster() {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/items";
		ProductDetails productDetails = new ProductDetails("1N60000011", "1", null, 0);

		try {
			String a = returnItemData(url, productDetails);
			System.out.println(a);
		} catch (ClientProtocolException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	public String returnItemData(String url, Object o) throws ClientProtocolException, IOException {
		String result = "";
		java.net.http.HttpClient c = java.net.http.HttpClient.newHttpClient();

		ObjectMapper mapper = new ObjectMapper();
		String jsonString = mapper.writeValueAsString(o);

		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).header("Content-Type", "application/json")
				.header("Cookie", getCookieID()).POST(HttpRequest.BodyPublishers.ofString(jsonString)).build();

		try {
			// Send the POST request and handle the response asynchronously
			java.net.http.HttpResponse<String> response = c.send(request,
					java.net.http.HttpResponse.BodyHandlers.ofString());

			// Print the response status code and body
			System.out.println("Response Code: " + response.statusCode());
			result = response.body();
			// System.out.println(result);

			HttpHeaders headers = response.headers();
			headers.map().forEach((key, values) -> {
				System.out.println(key + ": " + String.join(", ", values));
			});
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Test
	public void getSuppliersDetailsForSP() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/suppliers"; // Replace

		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).header("Cookie", getCookieID()).build();

		try {
			java.net.http.HttpResponse<String> response = client.send(request,
					java.net.http.HttpResponse.BodyHandlers.ofString());
			System.out.println(response.body());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void getMatrixItemsForLov() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/matrix-items-lov"; // Replace

		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).header("Cookie", getCookieID()).build();

		try {
			java.net.http.HttpResponse<String> response = client.send(request,
					java.net.http.HttpResponse.BodyHandlers.ofString());
			System.out.println(response.body());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void getCatDetails() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/getCategory"; // Replace

		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).header("Cookie", getCookieID()).build();

		try {
			java.net.http.HttpResponse<String> response = client.send(request,
					java.net.http.HttpResponse.BodyHandlers.ofString());
			System.out.println(response.body());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void getManufacturesDetails() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/getItemDetails?aid=&listId=&distCode=1N60000011&mfrCode="; // Replace

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				System.out.println(response.body().string());
			} else {
				System.out.println("Request failed with code: " + response.code());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getOutletDetails() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/getOutlets"; // Replace

		OkHttpClient client = new OkHttpClient();

		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				System.out.println(response.body().string());
			} else {
				System.out.println("Request failed with code: " + response.code());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void updateSellingPrice() throws IOException {
		OkHttpClient client = new OkHttpClient();

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/save";

		ObjectMapper mapper = new ObjectMapper();
		Uom uom = new Uom("KG", 1);
		ItemModel itemModel = new ItemModel("AAKASH KUMAR", 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
				"<b>PRODUCT TYPE :</b> SOAP<br><b>CAT5H :</b> ZY<br><b>SYST ATTRI :</b> ATTI<br><b>AID8DUPL :</b> 1234<br><b>WED171 :</b> 1",
				"PRODUCT TYPE : SOAPCAT5H : ZYSYST ATTRI : ATTIAID8DUPL : 1234WED171 : 1", "test", "HAMAAM", 100, 123,
				123, 18.69918699186992, 0, "01/08/2024", "31/08/2024", 0, 0, Collections.singletonList(uom), 0, 0, 0, 1,
				"KG");
		// Create Root object
		POJOCLASS.Root root = new POJOCLASS.Root("1N60000011", Arrays.asList(itemModel));

		// Create an ObjectWriter with default pretty printer
		ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();
		String json = writer.writeValueAsString(root);

		String resBody = OkHttpJsonRequestBodyExample(json, url, client);
		System.out.println(resBody);
	}

	public String OkHttpJsonRequestBodyExample(String Json, String URL, OkHttpClient httpclient) throws IOException {

		RequestBody requestBody = RequestBody.create((String) Json, MediaType.parse("application/json"));

		// Build the request
		Request request = new Request.Builder().url(URL).post(requestBody).header("Content-Type", "application/json")
				.header("Cookie", getCookieID()) // Ensure Content-Type header is
													// set correctly
				.build();
		Response response = httpclient.newCall(request).execute();
		String resBody = response.body().string();

		return resBody;
	}

	@Test
	public void saveSPrice() {
		String json = null;
		Uom uom = new Uom("KG", 1);
		ItemModel itemModel = new ItemModel("AAKASH KUMAR", 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
				"<b>PRODUCT TYPE :</b> SOAP<br><b>CAT5H :</b> ZY<br><b>SYST ATTRI :</b> ATTI<br><b>AID8DUPL :</b> 1234<br><b>WED171 :</b> 1",
				"PRODUCT TYPE : SOAPCAT5H : ZYSYST ATTRI : ATTIAID8DUPL : 1234WED171 : 1", "test", "HAMAAM", 100, 123,
				123, 18.69918699186992, 0, "01/08/2024", "31/08/2024", 0, 0, Collections.singletonList(uom), 0, 0, 0, 1,
				"KG");
		// Create Root object
		POJOCLASS.Root root = new POJOCLASS.Root("1N60000011", Arrays.asList(itemModel));

		// Serialize Root object to JSON string
		ObjectMapper objectMapper = new ObjectMapper();

		try {
			json = objectMapper.writeValueAsString(root);
			System.out.println(json);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

			// Create HTTP POST request
			HttpPost postRequest = new HttpPost(
					"http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/save");

			StringEntity stringEntity = new StringEntity(json);
			postRequest.setEntity(stringEntity);

			// Set the content type header to JSON
			postRequest.setHeader("Content-Type", "application/json");
			postRequest.addHeader("Cookie", getCookieID());

			// Execute the request
			try (CloseableHttpResponse response = httpClient.execute(postRequest)) {
				// Check the response status
				int statusCode = response.getStatusLine().getStatusCode();
				System.out.println("Response Status Code: " + statusCode);

				// Get the response entity
				HttpEntity responseEntity = response.getEntity();

				if (responseEntity != null) {
					// Convert the response entity to a string
					String responseString = EntityUtils.toString(responseEntity);
					System.out.println("Response Body: " + responseString);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String responseHandler() throws IOException {

		CloseableHttpClient httpClient = HttpClients.createDefault();
		String postUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/post/conv-info-bulk";

		// Define the endpoint URL
		String jsonInputString = "{\r\n" + "    \"ofilter\": \"101\",\r\n" + "    \"itemConvMastBulkModels\": [\r\n"
				+ "        {\r\n" + "            \"outletId\": 101,\r\n" + "            \"referenceOutletId\": 0,\r\n"
				+ "            \"outletName\": \"ARUN SUPERMARKET\",\r\n" + "            \"itemName\": \"HAMAAM\",\r\n"
				+ "            \"itemCode\": \"1\",\r\n" + "            \"convBaseName\": \"KG\",\r\n"
				+ "            \"convCode\": \"1\",\r\n" + "            \"uomPrice\": 123,\r\n"
				+ "            \"uomOnlinePrice\": 234\r\n" + "        }\r\n" + "    ]\r\n" + "}";

		// Create an HttpPost request
		HttpPost httpPost = new HttpPost(postUrl);

		// Create JSON content to send as the request body

		StringEntity entity = new StringEntity(jsonInputString);
		httpPost.setEntity(entity);
		httpPost.setHeader("Content-Type", "application/json");
		httpPost.setHeader("Cookie", getCookieID());

		CloseableHttpResponse response = httpClient.execute(httpPost);

		int status = response.getStatusLine().getStatusCode();
		if (status >= 200 && status < 300) {
			HttpEntity responseEntity = response.getEntity();
			return responseEntity != null ? EntityUtils.toString(responseEntity) : null;
		} else {
			throw new ClientProtocolException("Unexpected response status: " + status);
		}

	}

	@Test
	public void convBulkDetails() throws IOException {

		System.out.println(responseHandler());
	}

	@Test
	public void getCategoryDetailsForItemConv() {
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create a GET request
			HttpGet httpGet = new HttpGet(
					"http://10.63.39.201:8181/RayMedi_HQ/rest/item-conv-bulk-update/get-category-details");
			httpGet.setHeader("Cookie", getCookieID());
			// Execute the request
			try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
				// Check if response is not empty
				HttpEntity entity = response.getEntity();
				String responseEntity = EntityUtils.toString(entity);
				if (responseEntity != null && responseEntity.trim().length() > 0) {

					System.out.println("Response is not empty:" + responseEntity);
				} else {
					System.out.println("Response is empty");
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void getConversionDetailsForProductCodes() {
		OkHttpClient client = new OkHttpClient();

		// Create a request
		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/item-conv-bulk-update/get-conversion")
				.addHeader("Cookie", getCookieID()).build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			String responseBody = response.body().string();

			if (responseBody != null && responseBody.trim().length() > 0) {
				System.out.println("Response is not empty:" + responseBody);
			} else {
				System.out.println("Response is empty");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void getConversion() {
		OkHttpClient client = new OkHttpClient();

		// Create a request
		Request request = new Request.Builder()
				.url("http://10.63.39.201:8181/RayMedi_HQ/rest/item-conv-bulk-update/get-item-details?aid=&listId=")
				.addHeader("Cookie", getCookieID()).build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			String responseBody = response.body().string();

			if (responseBody != null && responseBody.trim().length() > 0) {
				System.out.println("Response is not empty:" + responseBody);
			} else {
				System.out.println("Response is empty");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void getItemConversionDetails() {
		JSONObject jsonObject = new JSONObject();

		// Create empty JSONArrays
		JSONArray categoryListValues = new JSONArray();
		JSONArray itemList = new JSONArray();
		JSONArray conversionList = new JSONArray();

		// Add JSONArrays to the JSONObject
		jsonObject.put("categoryListValues", categoryListValues);
		jsonObject.put("itemList", itemList);
		jsonObject.put("conversionList", conversionList);

		System.out.println(jsonObject.toString());

		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

			// Create a new HttpPost object with the target URL
			HttpPost httpPost = new HttpPost(
					"http://10.63.39.201:8181/RayMedi_HQ/rest/item-conv-bulk-update/get-item-conversion-details");

			// Set headers if needed
			httpPost.setHeader("Content-Type", "application/json");
			httpPost.setHeader("Cookie", getCookieID());

			// Set the payload as the request entity
			StringEntity stringEntity = new StringEntity(jsonObject.toString());
			httpPost.setEntity(stringEntity);

			// Execute the request
			try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
				// Extract and print the response
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					String responseString = EntityUtils.toString(responseEntity);
					System.out.println("Response Status: " + response.getStatusLine());
					System.out.println("Response Body: " + responseString);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void updateConvDetails() {

		String jsonString = "[\n" + "    {\n" + "        \"itemName\": \"HAMAAM\",\n" + "        \"itemCode\": 1,\n"
				+ "        \"conversionName\": \"KG\",\n" + "        \"conversionId\": 1,\n"
				+ "        \"appliesOnline\": \"No\",\n" + "        \"oldAppliesOnline\": \"Yes\"\n" + "    },\n"
				+ "    {\n" + "        \"itemName\": \"LIFEBOY\",\n" + "        \"itemCode\": 2,\n"
				+ "        \"conversionName\": \"PCS\",\n" + "        \"conversionId\": 3,\n"
				+ "        \"appliesOnline\": \"Yes\",\n" + "        \"oldAppliesOnline\": \"No\"\n" + "    }\n" + "]";

		JsonArray jsonArray = JsonParser.parseString(jsonString).getAsJsonArray();

		System.out.println(jsonArray.toString());
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

			// Create a new HttpPost object with the target URL
			HttpPost httpPost = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/item-conv-bulk-update/update");

			// Set headers if needed
			httpPost.setHeader("Content-Type", "application/json");
			httpPost.setHeader("Cookie", getCookieID());

			// Set the payload as the request entity
			StringEntity stringEntity = new StringEntity(jsonArray.toString());
			httpPost.setEntity(stringEntity);

			// Execute the request
			try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
				// Extract and print the response
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					String responseString = EntityUtils.toString(responseEntity);
					System.out.println("Response Status: " + response.getStatusLine());
					System.out.println("Response Body: " + responseString);
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Test
	public void itemConvUpdateDetails() {
		ObjectMapper mapper = new ObjectMapper();

		// Create JSON Objects
		ObjectNode item1 = mapper.createObjectNode();
		item1.put("itemName", "HAMAAM");
		item1.put("itemCode", 1);
		item1.put("conversionName", "KG");
		item1.put("conversionId", 1);
		item1.put("appliesOnline", "No");
		item1.put("oldAppliesOnline", "Yes");

		ObjectNode item2 = mapper.createObjectNode();
		item2.put("itemName", "LIFEBOY");
		item2.put("itemCode", 2);
		item2.put("conversionName", "PCS");
		item2.put("conversionId", 3);
		item2.put("appliesOnline", "Yes");
		item2.put("oldAppliesOnline", "No");

		// Create an ArrayNode and add ObjectNodes
		ArrayNode itemList = mapper.createArrayNode();
		itemList.add(item1);
		itemList.add(item2);
		try {
			System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(itemList));
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			// Set up the URL and payload
			String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/item-conv-bulk-update/update";

			// Send POST request
			kong.unirest.core.HttpResponse<JsonNode> response = Unirest.post(url)
					.header("Content-Type", "application/json").header("Cookie", getCookieID())
					.body(itemList.toPrettyString()).asJson();

			// Process the response
			if (response.getStatus() == 200) {
				System.out.println("Response Body: " + response.getBody());
			} else {
				System.out.println("Error: " + response.getStatus());
				System.out.println("Response Body: " + response.getBody());
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Clean up
			Unirest.shutDown();
		}

	}

	@Test
	public void saveIndentPortal() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/indentportal/saveindent";
		String json = "{\r\n" + "    \"dcId\": 101,\r\n" + "    \"outletId\": 102,\r\n" + "    \"items\": [\r\n"
				+ "        {\r\n" + "            \"itemCode\": 3,\r\n" + "            \"qty\": 7\r\n" + "        },\r\n"
				+ "        {\r\n" + "            \"itemCode\": 4,\r\n" + "            \"qty\": 9\r\n" + "        }\r\n"
				+ "    ]\r\n" + "}";// JSON payload

		// Create a CloseableHttpClient instance
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create a HttpPost object
			HttpPost post = new HttpPost(url);

			// Set the request body
			StringEntity entity = new StringEntity(json);
			post.setEntity(entity);

			// Set the content type
			post.setHeader("Content-Type", "application/json");
			post.setHeader("cookie", getCookieID());

			// Execute the request
			try (CloseableHttpResponse response = httpClient.execute(post)) {
				// Print the response status
				System.out.println("Response Status: " + response.getStatusLine());

				// Print the response body
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					try (BufferedReader reader = new BufferedReader(
							new InputStreamReader(responseEntity.getContent()))) {
						String line;
						while ((line = reader.readLine()) != null) {
							System.out.println(line);
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getDCDetailForIndentPortal() {
		OkHttpClient client = new OkHttpClient();
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/indentportal/getdcs";

		// Create the request
		Request request = new Request.Builder().url(url).addHeader("Cookie", getCookieID()).build();

		// Execute the request
		try (Response response = client.newCall(request).execute()) {
			if (response.isSuccessful()) {
				// Print the response body
				System.out.println("Response: " + response.body().string());
			} else {
				// Handle unsuccessful response
				System.out.println("Request failed with code: " + response.code());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getAllTemplates() {

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/indentportal/getalltemplates";

		// Create a CloseableHttpClient instance
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create an HttpGet object
			HttpGet get = new HttpGet(url);
			get.addHeader("Cookie", getCookieID());

			// Execute the GET request
			try (CloseableHttpResponse response = httpClient.execute(get)) {
				// Print the response status
				System.out.println("Response Status: " + response.getStatusLine());

				// Print the response body
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					try (BufferedReader reader = new BufferedReader(
							new InputStreamReader(responseEntity.getContent()))) {
						String line;
						while ((line = reader.readLine()) != null) {
							System.out.println(line);
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Test
	public void fetchOutletDetails() {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/indentportal/getOutlets?dcId=101";

		try {
			// Create a URL object
			URL obj = new URL(url);

			// Open a connection
			HttpURLConnection con = (HttpURLConnection) obj.openConnection();

			// Set the request method to GET
			con.setRequestMethod("GET");
			con.setRequestProperty("Cookie", getCookieID());

			// Get the response code
			int responseCode = con.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read the response
			try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
				String inputLine;
				StringBuilder response = new StringBuilder();
				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine);
				}
				// Print the response body
				System.out.println("Response: " + response.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void fetchTemplateDetails() {
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/indentportal/gettemplate?tid=1";

		try {
			// Create a URL object
			URL obj = new URL(url);

			// Open a connection
			HttpURLConnection con = (HttpURLConnection) obj.openConnection();

			// Set the request method to GET
			con.setRequestMethod("GET");
			con.setRequestProperty("Cookie", getCookieID());

			// Get the response code
			int responseCode = con.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read the response
			try (BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
				String inputLine;
				StringBuilder response = new StringBuilder();
				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine);
				}
				// Print the response body
				System.out.println("Response: " + response.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void saveIndent() {
		JsonObject mainObject = new JsonObject();

		// Create the JSON array for "items"
		JsonArray itemsArray = new JsonArray();

		// Create the JSON object for an item
		JsonObject itemObject = new JsonObject();
		itemObject.addProperty("advStaQty", 10);
		itemObject.addProperty("advisedStaQty", 0);
		itemObject.addProperty("balStock", 99003);
		itemObject.addProperty("categoryList",
				"[{\"listId\":2,\"catId\":1},{\"listId\":4,\"catId\":2},{\"listId\":5,\"catId\":5},{\"listId\":34,\"catId\":7},{\"listId\":6,\"catId\":8}]");
		itemObject.addProperty("cp", true);
		itemObject.addProperty("cpQty", 10);
		itemObject.addProperty("dcId", 101);
		itemObject.addProperty("itemAlias", "test");
		itemObject.addProperty("itemCode", "1");
		itemObject.addProperty("itemName", "HAMAAM");
		itemObject.addProperty("mainDistCode", "1N60000011");
		itemObject.addProperty("mainDistName", "AAKASH KUMAR");
		itemObject.addProperty("mfrCode", "1N5");
		itemObject.addProperty("midBalStock", 278);
		itemObject.addProperty("mrdApprovedQty", 0);
		itemObject.addProperty("mrdQty", 10);
		itemObject.addProperty("mrhNo", 12);
		itemObject.addProperty("openPoQty", 0);
		itemObject.addProperty("outletId", 102);
		itemObject.addProperty("poMarkedQty", 0);
		itemObject.addProperty("product", "RPOS6");
		itemObject.addProperty("reorderQty", 0);
		itemObject.addProperty("skuType", "DSD");
		itemObject.addProperty("soQty", 0);
		itemObject.addProperty("sta", false);
		itemObject.addProperty("stockInTransit", 0);
		itemObject.addProperty("sufQty", 10);
		itemObject.addProperty("supplyQty", 0);
		itemObject.addProperty("uomQty", 10);
		itemObject.addProperty("reorder",
				"<a target=\"_blank\" href=/RayMedi_HQ/itemReorder.do?operation=Update&itemCode=2&itemName=LIFEBOY><span class=\"glyphicon glyphicon-flash\"></span></a>");
		itemObject.addProperty("reqdCPQty", 0);

		// Add the item object to the items array
		itemsArray.add(itemObject);

		// Add the items array and other fields to the main JSON object
		mainObject.add("items", itemsArray);
		mainObject.addProperty("cpParam", "");
		mainObject.addProperty("indentNo", "16");
		mainObject.addProperty("outletId", 102);
		mainObject.addProperty("dcId", 101);
		mainObject.addProperty("replenishmentType", "STAIND");
		mainObject.addProperty("type", "indent");

		// Print the JSON object
		Gson gson = new Gson();
		String jsonString = gson.toJson(mainObject);
		System.out.println(jsonString);
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Create a HttpPost object
			HttpPost post = new HttpPost("http://10.63.39.201:8181/RayMedi_HQ/rest/replenishment/indentwise/save");

			// Set the request body
			StringEntity entity = new StringEntity(jsonString);
			post.setEntity(entity);

			// Set the content type
			post.setHeader("Content-Type", "application/json");

			post.setHeader("Cookie", getCookieID());
			// Execute the request
			try (CloseableHttpResponse response = httpClient.execute(post)) {
				// Print the response status
				System.out.println("Response Status: " + response.getStatusLine());

				// Print the response body
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					try (BufferedReader reader = new BufferedReader(
							new InputStreamReader(responseEntity.getContent()))) {
						String line;
						while ((line = reader.readLine()) != null) {
							System.out.println(line);
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void loadSpecificIndentNo() throws MalformedURLException {
		try {
			// Define the base URL and query parameters
			String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/replenishment/indentwise";
			URIBuilder uriBuilder = new URIBuilder(baseUrl);
			uriBuilder.addParameter("type", "indent");
			uriBuilder.addParameter("roId", "16");
			uriBuilder.addParameter("OutletId", "102");
			uriBuilder.addParameter("dc", "101");
			uriBuilder.addParameter("status", "P");

			// Create the HTTP GET request
			URI uri = uriBuilder.build();
			HttpGet httpGet = new HttpGet(uri);
			httpGet.addHeader("Cookie", getCookieID());

			// Create an instance of HttpClient
			CloseableHttpClient httpClient = HttpClients.createDefault();

			// Execute the GET request
			try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
				// Print the response status
				System.out.println("Response Status: " + response.getStatusLine());

				// Print the response body
				try (BufferedReader reader = new BufferedReader(
						new InputStreamReader(response.getEntity().getContent()))) {
					String line;
					while ((line = reader.readLine()) != null) {
						System.out.println(line);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void loadDCDetailsForIndentTemplate() {
		try {
			// Define the base URL and query parameters
			String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/indentportal/gettemplate";
			String param1 = URLEncoder.encode("1", "UTF-8");

			// Construct the full URL with query parameters
			String fullUrl = String.format("%s?tid=%s", baseUrl, param1);
			System.out.println(fullUrl);
			// Create a URL object
			URL url = new URL(fullUrl);

			// Open a connection
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setRequestProperty("Cookie", getCookieID());

			// Get the response code
			int responseCode = connection.getResponseCode();
			System.out.println("Response Code: " + responseCode);

			// Read the response
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String inputLine;
				StringBuilder response = new StringBuilder();
				while ((inputLine = in.readLine()) != null) {
					response.append(inputLine);
				}
				// Print the response body
				System.out.println("Response: " + response.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getTest1() throws UnsupportedEncodingException {

		HttpUrl url = new HttpUrl.Builder().scheme("http").host("10.63.39.201").addPathSegment("RayMedi_HQ/rest")
				.addPathSegment("indentportal/getOutlets").addQueryParameter("dcId", "101").build();
		System.out.println(url.toString());
		String urlString = url.toString();
		String stringToInsert = ":8181";
		int insertIndex = 19;
		if (insertIndex < 0 || insertIndex > urlString.length()) {
			throw new IndexOutOfBoundsException("Invalid index for insertion.");
		}

		// Create the new string with the insertion
		String newString = urlString.substring(0, insertIndex) + stringToInsert + urlString.substring(insertIndex);

		// Print the result
		System.out.println("Original String: " + urlString);
		System.out.println("New String: " + newString);
		String[] urlParts = newString.split("\\?");
		String baseUrl = urlParts[0]; // http://10.63.39.201:8181/RayMedi_HQ%2Frest/indentportal%2FgetOutlets
		String query = urlParts.length > 1 ? urlParts[1] : ""; // dcId=101
		System.out.println(StandardCharsets.UTF_8.name());
		// Decode the base URL and query parameters
		String decodedBaseUrl = URLDecoder.decode(baseUrl, StandardCharsets.UTF_8.name());
		String decodedQuery = URLDecoder.decode(query, StandardCharsets.UTF_8.name());

		// Print the decoded components
		System.out.println("Decoded Base URL: " + decodedBaseUrl);
		System.out.println("Decoded Query: " + decodedQuery);

		// Reconstruct the full URL
		String fullUrl = decodedBaseUrl;
		if (!decodedQuery.isEmpty()) { // false -> True
			fullUrl += "?" + decodedQuery;
		}

		// Print the full reconstructed URL
		System.out.println("Full Reconstructed URL: " + fullUrl);

		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			// Define the HTTP GET request
			HttpGet httpGet = new HttpGet(fullUrl);
			httpGet.addHeader("Cookie", getCookieID());

			// Execute the GET request
			try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
				// Print the response status
				System.out.println("Response Status: " + response.getStatusLine());

				// Print the response body
				String responseBody = EntityUtils.toString(response.getEntity());
				System.out.println("Response Body: " + responseBody);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	

}
