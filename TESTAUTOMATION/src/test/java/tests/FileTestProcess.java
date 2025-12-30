package tests;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;

import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.RequestOptions;


import jsondeserialization.ItemDetailsData;


public class FileTestProcess {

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
	static ObjectMapper objectMapper ;

	@BeforeTest
	public void setup() {
		playwright = Playwright.create();
		request = playwright.request();

		requestContext = request.newContext();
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
		 
		
		//JSONObject object = getJsonFromMap(data);

		//jsonrequestBody = object.toString();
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
	public void postRequestHandlingUsingJSON() throws IOException, PlaywrightException {

		String reqBody = "{\r\n"
				+ "    \"productType\": \"1\",\r\n"
				+ "    \"type\": \"S\",\r\n"
				+ "    \"base\": \"0\",\r\n"
				+ "    \"groupCode\": \"\",\r\n"
				+ "    \"bulkType\": \"\",\r\n"
				+ "    \"spBasedOn\": \"0\",\r\n"
				+ "    \"applyFor\": \"0\",\r\n"
				+ "    \"refOutlet\": \"\",\r\n"
				+ "    \"refArea\": \"\",\r\n"
				+ "    \"catCode\": \"\",\r\n"
				+ "    \"catValueCode\": \"\",\r\n"
				+ "    \"itemCode\": \"4\",\r\n"
				+ "    \"isChildItems\": \"false\",\r\n"
				+ "    \"hstock\": \"false\",\r\n"
				+ "    \"catName\": \"\"\r\n"
				+ "}";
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

	
	
	}
	

