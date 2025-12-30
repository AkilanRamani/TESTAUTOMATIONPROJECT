package objectMapperJackson;

import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.config.SessionConfig;
import io.restassured.response.Response;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

public class RestAssuredTest {

	@Test
	public void testApiResponse() {
		// Define the request payload (you should set this according to your
		// requirements)

		// Sending the POST request with logging and validation
		Response response = RestAssured.given().when()

				.header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.get("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/assembly-auto-update-prop") // Make
																													// the
																													// POST
																													// request
				.then().log().ifValidationFails() // Log only if validation fails
				.statusCode(200).extract().response(); // Extract the response

		System.out.println(response.body().asString());
	}

	private String getAuthCookieID() {
		// TODO Auto-generated method stub
		return "JSESSIONID=046816F4F7C175F119C0093D248BE62E.jvm1;";
	}

	@Test
	public void test2() throws XPathExpressionException, ParserConfigurationException, SAXException, IOException {

		String xmlResponse = "<ChangeSellingData>" + "<status>success</status>"
				+ "<message>Change Selling Data Fetched successfully</message>" + "<data>"
				+ "<outlets>102,101</outlets>" + "<allowLessSp>false</allowLessSp>" + "<csListItem>" + "<csListItem>"
				+ "<itemCode>98</itemCode>" + "<itemName>APR16</itemName>" + "<oldMRP>345</oldMRP>"
				+ "<newMRP>345</newMRP>" + "<oldSP>343</oldSP>" + "<newSP>0.0</newSP>"
				+ "<purchasePrice>100</purchasePrice>" + "<batchNum>NA</batchNum>" + "<eanCode></eanCode>"
				+ "<newMinSP>0</newMinSP>" + "<newMinSPCC>0</newMinSPCC>" + "<additionalAmt></additionalAmt>"
				+ "<changeId>0</changeId>" + "<subValueMRP>0.0</subValueMRP>" + "<subValueSP>0.0</subValueSP>"
				+ "</csListItem>" + "</csListItem>" + "<parentItemList/>" + "</data>" + "</ChangeSellingData>";

		// Parse the XML response
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document document = builder.parse(new java.io.ByteArrayInputStream(xmlResponse.getBytes()));

		// Create XPath instance
		XPathFactory xPathFactory = XPathFactory.newInstance();
		XPath xpath = xPathFactory.newXPath();

		// Extract and assert values from XML
		assertEquals("success", (String) xpath.evaluate("/ChangeSellingData/status", document, XPathConstants.STRING));
		assertEquals("Change Selling Data Fetched successfully",
				(String) xpath.evaluate("/ChangeSellingData/message", document, XPathConstants.STRING));

		assertEquals("102,101",
				(String) xpath.evaluate("/ChangeSellingData/data/outlets", document, XPathConstants.STRING));
		assertEquals("false",
				(String) xpath.evaluate("/ChangeSellingData/data/allowLessSp", document, XPathConstants.STRING));

		assertEquals("98", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/itemCode", document,
				XPathConstants.STRING));
		assertEquals("APR16", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/itemName",
				document, XPathConstants.STRING));
		assertEquals("345", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/oldMRP", document,
				XPathConstants.STRING));
		assertEquals("345", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newMRP", document,
				XPathConstants.STRING));
		assertEquals("343", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/oldSP", document,
				XPathConstants.STRING));
		assertEquals("0.0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newSP", document,
				XPathConstants.STRING));

		assertEquals("100", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/purchasePrice",
				document, XPathConstants.STRING));
		assertEquals("NA", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/batchNum", document,
				XPathConstants.STRING));
		assertEquals("", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/eanCode", document,
				XPathConstants.STRING));

		assertEquals("0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newMinSP", document,
				XPathConstants.STRING));
		assertEquals("0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/newMinSPCC", document,
				XPathConstants.STRING));

		assertEquals("", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/additionalAmt",
				document, XPathConstants.STRING));
		assertEquals("0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/changeId", document,
				XPathConstants.STRING));

		assertEquals("0.0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/subValueMRP",
				document, XPathConstants.STRING));
		assertEquals("0.0", (String) xpath.evaluate("/ChangeSellingData/data/csListItem/csListItem/subValueSP",
				document, XPathConstants.STRING));

		System.out.println("All XML assertions passed successfully!");
	}

	@Test
	public void test21() {
		String xml = "<ChangeSellingData><status>success</status>"
				+ "<message>Change Selling Data Fetched successfully</message>"
				+ "<data><outlets>102,101</outlets><allowLessSp>false</allowLessSp>"
				+ "<csListItem><csListItem><itemCode>98</itemCode><itemName>APR16</itemName>"
				+ "<oldMRP>345</oldMRP><newMRP>345</newMRP><oldSP>343</oldSP>"
				+ "<newSP>0.0</newSP><compId></compId><purchasePrice>100</purchasePrice>"
				+ "<batchNum>NA</batchNum><eanCode></eanCode><newMinSP>0</newMinSP>"
				+ "<newMinSPCC>0</newMinSPCC><additionalAmt></additionalAmt>"
				+ "<changeId>0</changeId><subValueMRP>0.0</subValueMRP><subValueSP>0.0</subValueSP>"
				+ "</csListItem></csListItem><parentItemList/></data></ChangeSellingData>";

		// Extract and print the values of various tags from the XML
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
	}

	public static void extractAndPrint(String xml, String tagName) {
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
	public void jsonParser() {
		String jsonString = "{\"status\":\"success\",\"message\":\"Change Selling Data Fetched successfully\",\"data\":{\"outlets\":\"102,101\",\"csListItem\":[{\"itemCode\":\"98\",\"itemName\":\"APR16\",\"oldMRP\":\"345\",\"newMRP\":\"345\",\"oldSP\":\"343\",\"newSP\":\"0.0\",\"compId\":\"\",\"purchasePrice\":\"100\",\"batchNum\":\"NA\",\"eanCode\":\"\",\"newMinSP\":\"0\",\"newMinSPCC\":\"0\",\"additionalAmt\":\"\",\"changeId\":\"0\",\"subValueMRP\":0.0,\"subValueSP\":0.0}],\"parentItemList\":[],\"allowLessSp\":false}}";

		JsonFactory factory = new JsonFactory();

		try (JsonParser parser = factory.createParser(jsonString)) {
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
	public void test12() {

		// Step 2: Configure Rest Assured session management
		RestAssured.config = RestAssured.config().sessionConfig(new SessionConfig().sessionIdName("Cookie")); // Set
																												// custom
																												// session
																												// ID
																												// name

		// Step 3: Use the session ID in subsequent requests
		// Sending the POST request with logging and validation
		Response response = RestAssured.given().when()

				.header("Content-Type", "application/json").header("Cookie", getAuthCookieID())
				.get("http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/config") // Make the POST request
				.then().log().ifValidationFails() // Log only if validation fails
				.statusCode(200).extract().response(); // Extract the response

		System.out.println(response.body().asString());
	}

	@Test
	public void test123() throws UnsupportedEncodingException {
		String outletId = "akk"; // This does not need encoding, but it's good practice
		String distName = "ajhjj";

		System.out.println(URLEncoder.encode(outletId, StandardCharsets.UTF_8.toString()));
		System.out.println(URLEncoder.encode(distName, StandardCharsets.UTF_8.toString()));

	}

	
	
	
	@Test
	public void t1() throws Exception {
		 String json1 = "{\n" +
	                "  \"employees\": [\n" +
	                "    {\n" +
	                "      \"id\": 1,\n" +
	                "      \"name\": \"Alice\",\n" +
	                "      \"age\": 30,\n" +
	                "      \"skills\": [\"Java\", \"Spring\", \"Hibernate\"],\n" +
	                "      \"projects\": [\n" +
	                "        {\n" +
	                "          \"projectId\": 101,\n" +
	                "          \"projectName\": \"Project A\",\n" +
	                "          \"status\": \"Completed\"\n" +
	                "        },\n" +
	                "        {\n" +
	                "          \"projectId\": 102,\n" +
	                "          \"projectName\": \"Project B\",\n" +
	                "          \"status\": \"In Progress\"\n" +
	                "        }\n" +
	                "      ]\n" +
	                "    },\n" +
	                "    {\n" +
	                "      \"id\": 2,\n" +
	                "      \"name\": \"Bob\",\n" +
	                "      \"age\": 25,\n" +
	                "      \"skills\": [\"JavaScript\", \"React\"],\n" +
	                "      \"projects\": [\n" +
	                "        {\n" +
	                "          \"projectId\": 103,\n" +
	                "          \"projectName\": \"Project C\",\n" +
	                "          \"status\": \"Not Started\"\n" +
	                "        }\n" +
	                "      ]\n" +
	                "    }\n" +
	                "  ],\n" +
	                "  \"company\": {\n" +
	                "    \"name\": \"Tech Corp\",\n" +
	                "    \"location\": \"New York\",\n" +
	                "    \"established\": 2010\n" +
	                "  }\n" +
	                "}";

	        String json2 = "{\n" +
	                "  \"employees\": [\n" +
	                "    {\n" +
	                "      \"id\": 1,\n" +
	                "      \"name\": \"Alice\",\n" +
	                "      \"age\": 30,\n" +
	                "      \"skills\": [\"Java\", \"Spring\", \"Hibernate\"],\n" +
	                "      \"projects\": [\n" +
	                "        {\n" +
	                "          \"projectId\": 101,\n" +
	                "          \"projectName\": \"Project A\",\n" +
	                "          \"status\": \"Completed\"\n" +
	                "        },\n" +
	                "        {\n" +
	                "          \"projectId\": 102,\n" +
	                "          \"projectName\": \"Project B\",\n" +
	                "          \"status\": \"In Progress\"\n" +
	                "        }\n" +
	                "      ]\n" +
	                "    },\n" +
	                "    {\n" +
	                "      \"id\": 2,\n" +
	                "      \"name\": \"Bob\",\n" +
	                "      \"age\": 25,\n" +
	                "      \"skills\": [\"JavaScript\", \"React\"],\n" +
	                "      \"projects\": [\n" +
	                "        {\n" +
	                "          \"projectId\": 103,\n" +
	                "          \"projectName\": \"Project C\",\n" +
	                "          \"status\": \"In Progress\"\n" + // Changed status here
	                "        }\n" +
	                "      ]\n" +
	                "    }\n" +
	                "  ],\n" +
	                "  \"company\": {\n" +
	                "    \"name\": \"Tech Corp\",\n" +
	                "    \"location\": \"New York\",\n" +
	                "    \"established\": 2010\n" +
	                "  }\n" +
	                "}";
		
	        Map<String, Object> map1 = jsonToMapper(json1);
	        System.out.println(map1);
	        Map<String, Object> map2 = jsonToMapper(json2);
	        System.out.println(map2);
	        boolean areEqual = map1.equals(map2);
	        System.out.println("Are JSON objects equal? " + areEqual); // Output: false
	    }

	    public Map<String, Object> jsonToMapper(String json) throws Exception {
	        ObjectMapper objectMapper = new ObjectMapper();
	        return objectMapper.readValue(json, new TypeReference<Map<String, Object>>() {
	        });
	    }
		
		 
	public Map<String, Object> jsonToMap(String json) {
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
	public void test44() {
		
		  Instant start = Instant.now();
		  Instant end = Instant.now();
          Duration responseTime = Duration.between(start, end);
          System.out.println(responseTime);
          Map<String, Object> payload = new HashMap<>();
          payload.put("buttonCaption", "Save and Send");
          payload.put("targetOutletId", 101);
          payload.put("shipToOutletId", 101);
          payload.put("locationId", "1");
          payload.put("expiryDate", "2572-05-30");
          payload.put("poDate", "26/10/2024");
          payload.put("deliveryDate", "2298-08-11");
          payload.put("supplierId", "1N60000011");
          payload.put("poRemarks", "Testing-123");
          payload.put("poType", "All");
          payload.put("categoryId", 0);
          payload.put("freightCharge", 0);
          payload.put("cashDiscPerc", "0");
          payload.put("cashDiscAmount", 0);
          payload.put("cessAmount", 0);
          payload.put("cessPerc", 0);
          payload.put("edCessAmount", 0);
          payload.put("edCessPerc", 0);
          payload.put("addiEdCessAmount", 0);
          payload.put("addiEdCessPerc", 0);
          payload.put("exciseDutyAmount", 0);
          payload.put("exciseDutyPerc", 0);
          payload.put("packAmount", 0);
          payload.put("extraCessAmount", 0);
          payload.put("poNo", "");
          payload.put("poAmount", 2576);
          payload.put("itemDetails", 10);  // Assuming this is a count of items or a placeholder
          payload.put("storeAllocation", new ArrayList<>());  // Assuming storeAllocation is an empty list 
          
          System.out.println(payload);
   
	}
	
	@Test
	public void test90() {
		
		List<Map<String, Object>> l = 	test45();
		System.out.println(l);
		
	}
	
	@Test
	public List<Map<String, Object>> test45() {
		List<Map<String, Object>> items = new ArrayList<>();

        for (int i = 1; i <= 2; i++) {
            Map<String, Object> item = new HashMap<>();

            item.put("cp_id", 0);
            item.put("itemCode", i);
            item.put("costPrice", 230);
            item.put("uomQty", 10);
            item.put("uomType", "Unit");
            item.put("convFactor", 1);
            item.put("purchaseDiscPerc", 0);
            item.put("purchaseDiscAmount", 0);
            item.put("sellingPrice", 450);
            item.put("mrp", 990);
            item.put("freeQty", 0);
            item.put("tax", 12);
            item.put("taxAmount", 276);
            item.put("amount", 2300);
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
            item.put("saletaxPerc", 12);
            item.put("cpFreightCharge", 0);
            item.put("orderQty", 10);
            item.put("cashDiscAmount", 0);
            item.put("margin", 0);
            item.put("netOrderRate", 2576);
            item.put("gstTaxCode", 0);

            items.add(item);
        }

        return items;
		
}
	@Test
	public void test1() {
		
		
	int i = 10;
		String itemCode = String.format("ITEM-%d", i);
		System.out.println(itemCode);

		
		
	}
}
