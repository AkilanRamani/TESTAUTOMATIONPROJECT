package playwright;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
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
import com.microsoft.playwright.options.RequestOptions;

import POJODESERIALIZATION.Product;
import io.restassured.path.json.JsonPath;


public class APIDisposeTest {

	Playwright playwright;
	APIRequest request;
	APIRequestContext requestContext;
	static APIResponse apiResponse;

	@BeforeTest
	public void setup() {
		playwright = Playwright.create();
		request = playwright.request();
		requestContext = request.newContext();
	}

	@Test
	public void postRequestHandling() throws IOException, PlaywrightException {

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

	/*	Product product = new Product("1", "S", "0", "", "", "0", "0", "", "", "", "", "3", "false", "false", "");

		// POST Call: create a user
		apiResponse = requestContext
				.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items",
						RequestOptions.create().setHeader("Content-Type", "application/json")
								.setHeader("Cookie", "JSESSIONID=782A94B229D926EFE1F588C19DB89820.jvm1;")
								.setData(product));

		String responsedata = apiResponse.text();
		 System.out.println(responsedata);

		ObjectMapper objectMapper1 = new ObjectMapper();
		Product proddetails = objectMapper1.readValue(responsedata, Product.class);
		System.out.println("actual user from the response---->"); */
		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
		ObjectMapper mapper = new ObjectMapper();
		Product prod = mapper.readValue(file, Product.class);
		System.out.println(prod);
		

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

}
