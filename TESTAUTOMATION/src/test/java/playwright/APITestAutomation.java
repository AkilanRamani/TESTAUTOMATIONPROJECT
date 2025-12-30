package playwright;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.HttpHeader;
import com.microsoft.playwright.options.RequestOptions;

import io.restassured.path.json.JsonPath;
import jsondeserialization.ItemDetailsData;

public class APITestAutomation {

	Playwright playwright;
	APIRequest request;
	APIRequestContext requestContext;
	static Map<String, String> headersMap;
	static APIResponse apiResponse;
	static List<HttpHeader> headersList;
	static JsonNode postJsonResponse;
	static FileInputStream fi;
	static FileOutputStream fo;
	static XSSFWorkbook wb;
	static XSSFSheet ws;
	static XSSFRow row;
	static XSSFCell cell;
	static String jsonrequestBody;
	static String jsonPrettyResponse;
	static String authtoken = "JSESSIONID=D15CA602E4C7628E4DAC08D98A809791.jvm1;";
	ObjectMapper objectMapper ;

	@BeforeTest
	public void setup() {
		playwright = Playwright.create();
		request = playwright.request();
		requestContext = request.newContext();
	}

	@Test
	public void getSpecificUserApiTest() throws IOException {

		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", APITestAutomation.getAuthToken()));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		boolean statusrescode = validateStatusCode();

		Assert.assertEquals(statusrescode, true);

		Assert.assertEquals(apiResponse.ok(), true);

		String statusResText = apiResponse.statusText();
		System.out.println(statusResText);

		System.out.println("----print api response with plain text----");
		System.out.println(apiResponse.text());

		System.out.println("----print api json response----");
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();
		System.out.println(jsonPrettyRespose);

	}

	@Test
	public void getSpecificUserApiTest12() throws IOException {

		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info",
				RequestOptions.create().setQueryParam("spType", "S").setQueryParam("itemName", "")
						.setQueryParam("outlet", "").setQueryParam("area", null).setQueryParam("isItemCodeSearch", 1)
						.setHeader("Cookie", "JSESSIONID=5AFCC23503B25E34DD519ED50B059788.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		boolean statusrescode = validateStatusCode();

		Assert.assertEquals(statusrescode, true);

		Assert.assertEquals(apiResponse.ok(), true);

		String statusResText = apiResponse.statusText();
		System.out.println(statusResText);

		System.out.println("----print api response with plain text----");
		System.out.println(apiResponse.text());

		System.out.println("----print api json response----");
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();
		System.out.println(jsonPrettyRespose);

	}

	@Test
	public void getUsersApiTest() throws IOException {
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=5AFCC23503B25E34DD519ED50B059788.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		Assert.assertEquals(statusCode, 200);
		Assert.assertEquals(apiResponse.ok(), true);
		String statusResText = apiResponse.statusText();
		System.out.println(statusResText);

		System.out.println("----print api response with plain text----");
		System.out.println(apiResponse.text());

		System.out.println("----print api json response----");
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();
		System.out.println(jsonPrettyRespose);

		System.out.println("----print api url----");
		System.out.println(apiResponse.url());

		System.out.println("----print response headers----");
		headersMap = apiResponse.headers();
		System.out.println(headersMap);
		Assert.assertEquals(headersMap.get("content-type"), "application/json");
		boolean contentlengthvalidation = validateContentLength();

		Assert.assertEquals(contentlengthvalidation, true);
		System.out.println(contentlengthvalidation);
	}

	@Test
	public void getHeadersTest() {
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=52884AA190932DC4D8343A3781753503.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		Assert.assertEquals(statusCode, 200);

		// using map:
		Map<String, String> headersMap = apiResponse.headers();
		headersMap.forEach((k, v) -> System.out.println(k + ":" + v));
		System.out.println("total response headers: " + headersMap.size());
		Assert.assertEquals(headersMap.get("content-type"), "application/json");

		// Assert.assertEquals(headersMap.get("content-type"), "application/json");

		System.out.println("===============================");

		// using list:
		List<HttpHeader> headersList = apiResponse.headersArray();
		for (HttpHeader e : headersList) {
			System.out.println(e.name + " : " + e.value);
		}
	}

	@Test
	public void disposeResponseTest() throws PlaywrightException {

		// Request-1:
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=E770D115C32F1C625F39C7AE7C4A1660.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		Assert.assertEquals(statusCode, 200);
		Assert.assertEquals(apiResponse.ok(), true);
		String statusResText = apiResponse.statusText();
		System.out.println(statusResText);

		System.out.println("----print api response with plain text----");
		System.out.println(apiResponse.text());

		apiResponse.dispose();// will dispose only response body but status code, url, status text will remain
								// same
		System.out.println("----print api response after dispose with plain text----");

		try {
			System.out.println(apiResponse.text());
		} catch (PlaywrightException e) {
			System.out.println("api response body is disposed");
		}

		int statusCode1 = apiResponse.status();
		System.out.println("response status code after dispose: " + statusCode1);

		String statusResText1 = apiResponse.statusText();
		System.out.println(statusResText1);

		System.out.println("response url:" + apiResponse.url());

		// Request -2 :
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=52884AA190932DC4D8343A3781753503.jvm1;"));

		System.out.println("get response body for 2nd request:");
		System.out.println("status code:" + apiResponse.status());
		System.out.println("repose body:" + apiResponse.text());
		byte[] arr = apiResponse.body();

		String a = new String(arr);
		System.out.println("The Byte Response Conversion is : " + a);
		// request context dispose:
		requestContext.dispose();

		// System.out.println("response2 body:" + apiResponse.text());
		try {
			System.out.println(apiResponse.text());
		} catch (PlaywrightException e) {
			System.out.println("api response body is disposed");
		}

	}

	@Test
	public void postRequestHandling() throws IOException {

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

		// POST Call: create a user
		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=E770D115C32F1C625F39C7AE7C4A1660.jvm1;").setData(data));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		// Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

		ObjectMapper objectMapper = new ObjectMapper();
		byte[] byteresponse = apiResponse.body();
		postJsonResponse = objectMapper.readTree(byteresponse);
		String a = postJsonResponse.toPrettyString();
		System.out.println(a);

	}

	@Test
	public void writingdataOnToTheFile() throws IOException, FileNotFoundException {

		apiResponse = requestContext.get(
				"https://hqsupermarket.gofrugal.com/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=467309FF20904B5AB1C30D8C6B1A29EE.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		boolean statusrescode = validateStatusCode();

		Assert.assertEquals(statusrescode, true);

		Assert.assertEquals(apiResponse.ok(), true);

		String statusResText = apiResponse.statusText();
		System.out.println(statusResText);

		System.out.println("----print api response with plain text----");
		System.out.println(apiResponse.text());

		System.out.println("----print api json response----");
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();

		try {

			FileWriter fw = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\jsontext.txt");
			fw.write(jsonPrettyRespose);
			fw.close();
		} catch (Exception e) {
			System.out.println(e);
		}
		System.out.println("Success...");

		// System.out.println(jsonPrettyRespose);

	}

	@Test
	public void postRequestHandling1() throws IOException, PlaywrightException {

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

		// POST Call: create a user
		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=E770D115C32F1C625F39C7AE7C4A1660.jvm1;").setData(data));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		// Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

		byte[] byteresponse = apiResponse.body();
		String test = new String(byteresponse);
		System.out.println(test);

		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();
		System.out.println(jsonPrettyRespose);
		String responsedata = apiResponse.text();
		Assert.assertEquals(responsedata.contains("Change Selling Data Fetched successfully"), true);

		JsonPath jsonpath = new JsonPath(responsedata);
		System.out.println(jsonpath.getString("status"));
		System.out.println(jsonpath.getString("data.csListItem[0].itemName"));

		Assert.assertEquals(jsonpath.getString("status"), "success");
		Assert.assertEquals(jsonpath.getString("data.csListItem[0].itemName"), "CHOCOLATE ITEM 101");

	}

	@Test
	public void postRequestHandlingUsingJSON() throws IOException, PlaywrightException {

		String reqBody = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
				+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
				+ "    \"spBasedOn\": \"0\",\r\n" + "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n"
				+ "    \"refArea\": \"\",\r\n" + "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
				+ "    \"itemCode\": \"4\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
				+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";
		JSONObject obj = new JSONObject(reqBody);
		System.out.println("The req Body is : " + obj);
		// POST Call: create a user
		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=E3C2E76A39FB0A824E58428E3B09917C.jvm1;").setData(obj));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

	}

	@Test
	public void postRequestHandlingUsingFile() throws IOException, PlaywrightException {

		byte[] fileBytes = null;
		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\requestdata.json");
		fileBytes = Files.readAllBytes(file.toPath());

		// POST Call: create a user
		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=2C76ED6CA7B59CFA68E6426B1EC75AB1.jvm1;").setData(fileBytes));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		// Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

		byte[] byteresponse = apiResponse.body();
		String test = new String(byteresponse);
		System.out.println(test);

		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();
		System.out.println(jsonPrettyRespose);
		String responsedata = apiResponse.text();
		Assert.assertEquals(responsedata.contains("Change Selling Data Fetched successfully"), true);

		JsonPath jsonpath = new JsonPath(responsedata);
		System.out.println(jsonpath.getString("status"));
		System.out.println(jsonpath.getString("data.csListItem[0].itemName"));

		Assert.assertEquals(jsonpath.getString("status"), "success");
		Assert.assertEquals(jsonpath.getString("data.csListItem[0].itemName"), "CHOCOLATE ITEM 101");

	}

	@Test
	public void postRequestUsingStringHandling() throws IOException, PlaywrightException {

		String data = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
				+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
				+ "    \"spBasedOn\": \"0\",\r\n" + "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n"
				+ "    \"refArea\": \"\",\r\n" + "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
				+ "    \"itemCode\": \"4\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
				+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";
		// POST Call: create a user
		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=2C76ED6CA7B59CFA68E6426B1EC75AB1.jvm1;").setData(data));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		// Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

		byte[] byteresponse = apiResponse.body();
		String test = new String(byteresponse);
		System.out.println(test);

		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		String jsonPrettyRespose = jsonResponse.toPrettyString();
		System.out.println(jsonPrettyRespose);
		String responsedata = apiResponse.text();
		Assert.assertEquals(responsedata.contains("Change Selling Data Fetched successfully"), true);

		JsonPath jsonpath = new JsonPath(responsedata);
		System.out.println(jsonpath.getString("status"));
		System.out.println(jsonpath.getString("data.csListItem[0].itemName"));

		Assert.assertEquals(jsonpath.getString("status"), "success");
		Assert.assertEquals(jsonpath.getString("data.csListItem[0].itemName"), "CHOCOLATE ITEM 101");

	}

	@Test
	public void postRequestUsingPOJOHandling() throws IOException, PlaywrightException {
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

		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=D15CA602E4C7628E4DAC08D98A809791.jvm1").setData(data));
		System.out.println("The map is " + data);

		// JSONObject object = getJsonFromMap(data);

		// jsonrequestBody = object.toString();
		System.out.println("The Request Body is " + jsonrequestBody);

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);

		ObjectMapper objectMapper = new ObjectMapper();
		byte[] byteresponse = apiResponse.body();
		postJsonResponse = objectMapper.readTree(byteresponse);
		jsonPrettyResponse = postJsonResponse.toPrettyString();
		System.out.println(jsonPrettyResponse);

		try {

			FileWriter fw = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
			fw.write(jsonPrettyResponse);
			fw.close();
		} catch (Exception e) {
			System.out.println(e);
		}
		System.out.println("Success...");

		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
		ObjectMapper mapper = new ObjectMapper();
		ItemDetailsData pojo = mapper.readValue(file, ItemDetailsData.class);
		jsonPrettyResponse = pojo.toString();
		System.out.println("The String Representation of an Object is : " + jsonPrettyResponse);
	}

	@Test
	public void postRequestUsingPOJOHandling1() throws IOException, PlaywrightException {

		Gson gson = new Gson();

		// Create the main JSON object
		JsonObject data = new JsonObject();
		data.addProperty("productType", "1");
		data.addProperty("type", "S");
		data.addProperty("base", "0");
		data.addProperty("groupCode", "");
		data.addProperty("bulkType", "");
		data.addProperty("spBasedOn", "0");
		data.addProperty("applyFor", "0");
		data.addProperty("refOutlet", "");
		data.addProperty("refArea", "");
		data.addProperty("catCode", "");
		data.addProperty("catValueCode", "");
		data.addProperty("itemCode", "29");
		data.addProperty("isChildItems", "true");
		data.addProperty("hstock", "true");
		data.addProperty("catName", "");

		String jsonredata = gson.toJson(data);

		apiResponse = requestContext
				.post("https://hqsupermarket.gofrugal.com/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
						RequestOptions.create().setHeader("Content-Type", "application/json")
								.setHeader("Cookie", "JSESSIONID=467309FF20904B5AB1C30D8C6B1A29EE.jvm1;")
								.setData(jsonredata));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);

		System.out.println(apiResponse.text());

		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode postJsonResponse = objectMapper.readTree(apiResponse.body());
		String a = postJsonResponse.toPrettyString();

		System.out.println(postJsonResponse.get("status").asText());

		try {

			FileWriter fw = new FileWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
			fw.write(a);
			fw.close();
		} catch (Exception e) {
			System.out.println(e);
		}
		System.out.println("Success...");

		BufferedReader br = new BufferedReader(
				new FileReader("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.txt"));
		try {
			StringBuilder sb = new StringBuilder();
			String line = br.readLine();

			while (line != null) {
				sb.append(line);
				sb.append(System.lineSeparator());
				line = br.readLine();
			}
			String everything = sb.toString();
			System.out.println(everything);
		} finally {
			br.close();
		}
		String resdata = readFile(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.txt");
		System.out.println(resdata);
		Assert.assertEquals(a, resdata);

	}

	@Test(dataProvider = "pricedata")
	public void post_programs(String producttype, String type, String base, String groupcode, String bulktype,
			String bulkcode, String bulksp, String spbasedon, String applyfor, String refOut, String refArea,
			String catCode, String catValueCode, String itemCode, String isChildItems, String hsstock, String catName)
			throws IOException {

		// Creating Json object to send data along with post request
		JSONObject requestparams = new JSONObject();

// requestparams.put("online", "true");
		requestparams.put("productType", producttype);
		requestparams.put("type", type);
		requestparams.put("base", base);
		requestparams.put("groupCode", groupcode);
		requestparams.put("bulkType", bulktype);
		requestparams.put("bulkCode", bulkcode);
		requestparams.put("bulkSp", bulksp);
		requestparams.put("spBasedOn", spbasedon);
		requestparams.put("applyFor", applyfor);
		requestparams.put("refOutlet", refOut);
		requestparams.put("refArea", refArea);
		requestparams.put("catCode", catCode);
		requestparams.put("catValueCode", catValueCode);
		requestparams.put("itemCode", itemCode);
		requestparams.put("isChildItems", isChildItems);
		requestparams.put("hstock", hsstock);
		requestparams.put("catName", catName);

		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=E770D115C32F1C625F39C7AE7C4A1660.jvm1;")
						.setData(requestparams));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		// Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

		ObjectMapper objectMapper = new ObjectMapper();
		byte[] byteresponse = apiResponse.body();
		postJsonResponse = objectMapper.readTree(byteresponse);
		String a = postJsonResponse.toPrettyString();
		System.out.println(a);

	}

	@Test
	public  void postRequestHandlingUsingPOJO() throws IOException, PlaywrightException {

		ItemDetailsData data = new ItemDetailsData("1", "S", "0", "", "", "0", "0", "", "", "", "", "3", "false", "false", "");
		objectMapper = new ObjectMapper();
    // System.out.println( objectMapper.writeValueAsString(data));
      
		// POST Call: create a user
		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie" , "JSESSIONID=FF5BF7F1708C07B7D94D478CF50DD489.jvm1;").setData(data));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);
		// Assert.assertEquals(apiResponse.statusText(), "Created");

		System.out.println(apiResponse.text());

	}

	public static String readFile(String filename) throws IOException {
		String content = null;
		File file = new File(filename); // For example, foo.txt
		System.out.println((int) file.length());
		FileReader reader = null;
		try {
			reader = new FileReader(file);
			char[] chars = new char[(int) file.length()];

			int a = reader.read(chars); // read Method will read the data that is the character data stored in the char
										// Array and will return its length.
			System.out.println("The len is " + a);
			content = new String(chars);
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (reader != null) { // true
				reader.close();
			}
		}
		return content;
	}

	@AfterTest
	public void tearDown() {
		playwright.close();
	}

	public static boolean validateContentLength() {
		String length = headersMap.get("content-type");

		if (length != null) {
			System.out.println("The Response Content is not an Empty");
			return true;
		}

		return false;

	}

	public static boolean validateStatusCode() {

		int statusCode = apiResponse.status();
		if (statusCode == 200 && statusCode != 400) {
			System.out.println("The Given EndPoint Returns a Successfulll Response Staus Code");
			return true;

		}
		return false;

	}

	@DataProvider(name = "pricedata")
	String[][] get_prog_data() throws IOException {
		String path = System.getProperty("user.dir") + "/src/test/java/DataDrivenTesting/ProgData.xlsx";
		int rownum = getRowCount(path, "Sheet1");
		int colnum = getCellCount(path, "Sheet1", 1);
		String progdata[][] = new String[rownum][colnum];
		for (int i = 1; i <= rownum; i++) {
			for (int j = 0; j < colnum; j++) {
				progdata[i - 1][j] = getCellData(path, "Sheet1", i, j);
			}
		}
		return progdata;
	}

	public static int getRowCount(String xlFile, String xlSheet) throws IOException {
		fi = new FileInputStream(xlFile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		int rowCount = ws.getLastRowNum();
		wb.close();
		fi.close();
		return rowCount;
	}

	public static int getCellCount(String xlFile, String xlSheet, int rowNum) throws IOException {
		fi = new FileInputStream(xlFile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNum);
		int columnCount = row.getLastCellNum();
		wb.close();
		fi.close();
		return columnCount;
	}

	public static String getCellData(String xlFile, String xlSheet, int rowNum, int columnNum) throws IOException {
		fi = new FileInputStream(xlFile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNum);
		cell = row.getCell(columnNum);
		String data;
		try {
			DataFormatter formatter = new DataFormatter();
			data = formatter.formatCellValue(cell);
		} catch (Exception e) {
			data = "";
		}
		wb.close();
		fi.close();
		return data;
	}

	public static void setCellData(String xlFile, String xlSheet, int rowNum, int columnNum, String data)
			throws IOException {
		fi = new FileInputStream(xlFile);
		wb = new XSSFWorkbook(fi);
		ws = wb.getSheet(xlSheet);
		row = ws.getRow(rowNum);
		cell = row.createCell(columnNum);
		cell.setCellValue(data);
		fo = new FileOutputStream(xlFile);
		wb.write(fo);
		wb.close();
		fo.close();
		fi.close();
	}

	public static String getAuthToken() {
		return authtoken;

	}

}
