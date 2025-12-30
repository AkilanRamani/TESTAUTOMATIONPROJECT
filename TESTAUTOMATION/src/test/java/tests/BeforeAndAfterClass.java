package tests;

import org.testng.annotations.Listeners;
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

import jsondeserialization.ItemDetailsData;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.testng.Assert;

@Listeners(tests.MyListeners.class)
public class BeforeAndAfterClass {

	Playwright playwright;
	APIRequest request;
	APIRequestContext requestContext;
	static boolean resval;
	static int statusCode;
	static String jsonPrettyResponse;
	static JsonNode postJsonResponse;
	static APIResponse apiResponse;
	static String jsonrequestBody;
	static String headerresponse;
	static HashMap<Object, Object> hashmap;

	/*@BeforeTest
	public void setup() {
		playwright = Playwright.create();
		request = playwright.request();

	requestContext = request.newContext();
}

	@Test

	public void getSpecificUserApiTest() throws IOException {
		playwright = Playwright.create();
		request = playwright.request();
		requestContext = request.newContext();
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=13F64DCB2D25CFDFD6FE49F2873DD230.jvm1; "));
		statusCode = apiResponse.status();

		System.out.println("response status code: " + statusCode);
		boolean statusrescode = validateStatusCode();

		Assert.assertEquals(statusrescode, true);
		resval = apiResponse.ok();
		// System.out.println(resval); Assert.assertEquals(apiResponse.ok(), true);

		String statusResText = apiResponse.statusText();
		System.out.println("The res is " + statusResText);

		System.out.println("----print api response with plain text----");
		System.out.println(apiResponse.text());

		System.out.println("----print api json response----");
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode jsonResponse = objectMapper.readTree(apiResponse.body());
		jsonPrettyResponse = jsonResponse.toPrettyString(); // System.out.println(jsonPrettyResponse);

		APITestPOJO api = new APITestPOJO(statusCode, jsonPrettyResponse, resval);
		String test = api.toString(); //
		System.out.println("The Object val is : " + test);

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

		apiResponse = requestContext.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
				RequestOptions.create().setHeader("Content-Type", "application/json")
						.setHeader("Cookie", "JSESSIONID=D15CA602E4C7628E4DAC08D98A809791.jvm1").setData(data));
		 System.out.println("The map is " + data);

		JSONObject object = getJsonFromMap(data);

		jsonrequestBody = object.toString();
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
	System.out.println(BeforeAndAfterClass.stringBuilder());

	}

	@Test
	public void getHeadersTest() {
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=B62F1726A1EB75236348C5FD3457E402.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		Assert.assertEquals(statusCode, 200);

		// using map:
		Map<String, String> headersMap = apiResponse.headers();

		System.out.println("the Response headers are :" + headersMap);
		headersMap.forEach((k, v) -> System.out.println(k + ":" + v));
		System.out.println("total response headers: " + headersMap.size());
		Assert.assertEquals(headersMap.get("content-type"), "application/json");

		Assert.assertEquals(headersMap.get("content-type"), "application/json");

		System.out.println("===============================");

		// using list:
		List<HttpHeader> headersList = apiResponse.headersArray();

		for (HttpHeader e : headersList) {

			System.out.println(e.name + " : " + e.value);
		}
		String resheaders = fetchResponseHeaders();
		System.out.println("The response headers data is :" + resheaders);
		String resheaderss = fetchResponseHeaders();
		System.out.println("The map response headers data is :" + resheaderss);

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
								.setHeader("Cookie", "JSESSIONID=CC396C574C223D1B22655C0689D60DB7.jvm1;")
								.setData(jsonredata));

		System.out.println(apiResponse.status());
		Assert.assertEquals(apiResponse.status(), 200);

		System.out.println(apiResponse.text());

		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode postJsonResponse = objectMapper.readTree(apiResponse.body());
		jsonPrettyResponse = postJsonResponse.toPrettyString();

		System.out.println(postJsonResponse.get("status").asText());

		try {
			PrintWriter output = new PrintWriter(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");

			output.print(jsonPrettyResponse);
			output.close();
		} catch (Exception e) {
			e.getStackTrace();
		}

	}  */
	
	
	
	public static String getObjectData() {

		return jsonPrettyResponse;
	}

	public static boolean validateStatusCode() {

		int statusCode = apiResponse.status();
		if (statusCode == 200 && statusCode != 400) {
			System.out.println("The Given EndPoint Returns a Successfulll Response Staus Code");
			return true;

		}
		return false;

	}

	public static String getResponseBody() {

		return jsonPrettyResponse;
	}

	public static int getSuccessStatusCode() {
		return statusCode;

	}

	public static boolean getOkMessage() {
		return resval;

	}

	public static String getRequestBody() {

		return jsonrequestBody;
	}

	@SuppressWarnings({ "unchecked", "unused" })
	private static JSONObject getJsonFromMap(Map<String, Object> map) throws JSONException {
		JSONObject jsonData = new JSONObject();
		for (String key : map.keySet()) {
			Object value = map.get(key);
			if (value instanceof Map<?, ?>) {
				value = getJsonFromMap((Map<String, Object>) value);
			}
			jsonData.put(key, value);
		}
		return jsonData;
	}

	@SuppressWarnings("rawtypes")
	public Object toJSON(Object object) throws JSONException {
		if (object instanceof HashMap) {
			JSONObject json = new JSONObject();
			HashMap map = (HashMap) object;
			for (Object key : map.keySet()) {
				json.put(key.toString(), toJSON(map.get(key)));
			}
			return json;
		} else if (object instanceof Iterable) {
			JSONArray json = new JSONArray();
			for (Object value : ((Iterable) object)) {
				json.put(toJSON(value));
			}
			return json;
		} else {
			return object;
		}
	}

	public static String fetchResponseHeaders() {
		// List<HttpHeader> headersList = apiResponse.headersArray();

		Map<String, String> o = apiResponse.headers();
		Set<Entry<String, String>> s = o.entrySet();
		for (@SuppressWarnings("rawtypes")
		Map.Entry m : o.entrySet()) {
			System.out.println("The key is :" + m.getKey() + " " + "The key is :" + m.getValue());

			System.out.println(o);
			System.out.println("The Set is :" + s);
			headerresponse = o.toString();

		}
		return headerresponse;
	}
	
	public static String stringBuilder() {
		
		String newLine = System.getProperty("line.separator");
		  
		return new StringBuilder()
	            .append("The request data is :" + jsonrequestBody)
	            .append(newLine)
	            .append("The response data is :" + jsonPrettyResponse)
	            .toString();
	}


}