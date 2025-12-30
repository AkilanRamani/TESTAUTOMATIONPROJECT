package PerformanceTestAutomation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;

import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Exchanger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Phaser;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import io.restassured.RestAssured;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import jakarta.json.Json;
import jakarta.json.JsonObject;

public class RestFulWebServicePerformanceTest2 {
	static int NUM_THREADS = 2; // Number of threads
	static int NUM_ITERATIONS = 4; // Number of iterations (GET requests) per thread
	static String API_URL;
	String requestBody = null; // GET

	private static final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	private static final AtomicInteger failedRequests = new AtomicInteger(0);

	@Test
	public void fileupload() throws JsonMappingException, JsonProcessingException, MalformedURLException {
		File csvFile = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\Price_Outlet_Batch_Wise_Export_31122024_065419.csv");

		// Define the base URL for the file upload endpoint
		String baseUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/import/outlet-batchwise";

		// Create a Rest Assured request specification
		RequestSpecification request = RestAssured.given();

		// Set Content-Type for multipart form-data upload
		request.header("Content-Type", "multipart/form-data");

		// Add the file to the request as a multipart form-data
		request.multiPart("file", csvFile);
		request.header("Cookie", "JSESSIONID=D32E3B3C8442FC3B9A448D1B50E6B53E.jvm1");

		// Send the POST request
		Response response = request.post(baseUrl);

		// Print the response status code and body
		System.out.println("Response Status Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.getBody().asString());

		// Write the response body to a file
		File outputFile = new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\batchwiseexporterrorvalresmsg.json");
		String fileContent = response.getBody().asString();
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
			writer.write(fileContent);
			System.out.println("Response written to file: " + outputFile.getAbsolutePath());
		} catch (IOException e) {
			System.err.println("Error writing to file: " + e.getMessage());
			return; // Exit if writing to the file fails
		}

		// Read the content from the created file
		try (BufferedReader reader = new BufferedReader(new FileReader(outputFile))) {
			StringBuffer stringBuffer = new StringBuffer(); // Initialize StringBuffer
			String line;
			System.out.println("Reading from the file:");
			while ((line = reader.readLine()) != null) {
				stringBuffer.append(line).append("\n"); // Append each line with a newline character
			}

			// Convert the StringBuffer into a String
			fileContent = stringBuffer.toString();

			// Print the complete file content as a String
			System.out.println("File Content as String:");
			System.out.println(fileContent);

		} catch (IOException e) {
			System.err.println("Error reading from file: " + e.getMessage());
			return; // Exit if reading the file fails
		}

		// Parse the JSON string into a JsonNode
		ObjectMapper objectMapper = new ObjectMapper();
		JsonNode rootNode;
		try {
			rootNode = objectMapper.readTree(fileContent);
		} catch (JsonProcessingException e) {
			System.err.println("Error parsing JSON from file content: " + e.getMessage());
			return; // Exit if JSON parsing fails
		}

		// Extract the "data" field from the JSON
		String dataField = rootNode.path("data").asText();
		if (dataField.isEmpty()) {
			System.err.println("No 'data' field found in the JSON response.");
			return; // Exit if the data field is missing
		}

		// Create a new request for the GET operation
		RequestSpecification request1 = RestAssured.given();
		request1.header("Cookie", "JSESSIONID=7E9E2FE4723948393DB29EB964FC5F4D.jvm1");
		URL urlPath = new URL(dataField);
		// Send the GET request to the extracted URL
		Response response1 = request1.get(urlPath);

		// Check the response status code
		if (response1.getStatusCode() == 200) {
			// Print the status code and response body
			System.out.println("GET Response Status Code: " + response1.getStatusCode());
			System.out.println("GET Response Body: ");
			System.out.println(response1.getBody().asString());
		} else {
			// Print the error status code and response body
			System.err.println("GET Error Status Code: " + response1.getStatusCode());
			System.err.println("GET Error Response Body: ");
			System.err.println(response1.getBody().asString());
		}
	}

	@Test
	public void csvreadTest() {
		String csvFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\change_selling1.csv"; // Replace
																																// with
																																// your
																																// CSV
																																// file
																																// path
		List<Map<String, String>> dataMapList = readCsvFile(csvFilePath);
		System.out.println(dataMapList);

		// Step 2: Extract item codes and SP values from the dataMapList
		List<String> itemCodes = new ArrayList<>();
		List<String> spValues = new ArrayList<>();

		for (Map<String, String> dataMap : dataMapList) {
			System.out.println(dataMap);

			String bulkCode = dataMap.get("bulkCode");
			String bulkSp = dataMap.get("bulkSp");

			// Append to lists if not empty
			if (bulkCode != null && !bulkCode.isEmpty()) {
				itemCodes.add(bulkCode);
			}
			if (bulkSp != null && !bulkSp.isEmpty()) {
				spValues.add(bulkSp);
			}
		}

		// Step 3: Join the values into comma-separated strings
		String bulkCode = String.join(",", itemCodes);
		String bulkSp = String.join(",", spValues);

		// Step 4: Create the JSON payload
		ObjectMapper objectMapper = new ObjectMapper();
		ObjectNode payload = objectMapper.createObjectNode();
		payload.put("productType", "1");
		payload.put("type", "B");
		payload.put("base", "0");
		payload.put("groupCode", "");
		payload.put("bulkType", "I");
		payload.put("bulkCode", bulkCode);
		payload.put("bulkSp", bulkSp);
		payload.put("spBasedOn", "0");
		payload.put("applyFor", "0");
		payload.put("refOutlet", "");
		payload.put("refArea", "");
		payload.put("catCode", "");
		payload.put("catValueCode", "");
		payload.put("itemCode", "");
		payload.put("isChildItems", "false");
		payload.put("hstock", "false");
		payload.put("catName", "");

		// Step 5: Output the JSON payload
		try {
			String jsonPayload = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
			System.out.println("Generated JSON Payload:");
			System.out.println(jsonPayload);
		} catch (IOException e) {
			// log.error("Error generating JSON payload: " + e.getMessage());
		}
	}

	// User-defined method to read CSV and return a list of maps
	public static List<Map<String, String>> readCsvFile(String filePath) {
		List<Map<String, String>> dataMapList = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			br.readLine(); // Skip header line
			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				if (values.length >= 2) {
					Map<String, String> dataMap = new HashMap<>();
					dataMap.put("bulkCode", values[0].trim());
					dataMap.put("bulkSp", values[1].trim());
					dataMapList.add(dataMap);
				}
			}

		} catch (IOException e) {

		}
		return dataMapList;
	}

	@Test
	public void test67() {
		JSONObject payload = new JSONObject();

		// Add simple key-value pairs
		payload.put("sender", "0");
		payload.put("type", "S");
		payload.put("base", "0");
		payload.put("hstock", "0");
		payload.put("catCode", "");
		payload.put("catName", "");
		payload.put("catValue", "");
		payload.put("selectedOutlet", "101#102");
		payload.put("selectedAreas", "");
		payload.put("sendOutlet", "0");
		payload.put("deliveryDate", "01/01/2025 1:03 PM");
		payload.put("basedOn", "0");
		payload.put("spgroupCode", "");
		payload.put("spgroup", "");
		payload.put("childItems", "0");
		payload.put("conform", "0");

		// Add empty array for parentItemList
		payload.put("parentItemList", new JSONArray());

		// Create the "changeSellingListItem" array
		JSONArray changeSellingListItem = new JSONArray();

		// Add first item
		JSONObject item1 = new JSONObject();
		item1.put("itemCode", "92");
		item1.put("itemName", "BASIC COST TESTING BULKINSERT");
		item1.put("oldMRP", "1234567890");
		item1.put("newMRP", "1234567890");
		item1.put("oldSP", "123456789");
		item1.put("newSP", 123456789);
		item1.put("compId", "");
		item1.put("purchasePrice", "123456789");
		item1.put("batchNum", "NA");
		item1.put("eanCode", "");
		item1.put("newMinSP", "0");
		item1.put("newMinSPCC", "0");
		item1.put("additionalAmt", "");
		item1.put("changeId", "0");
		item1.put("parentItemCodes", "");
		item1.put("subValueMRP", 0);
		item1.put("subValueSP", 0);

		// Add second item
		JSONObject item2 = new JSONObject();
		item2.put("itemCode", "91");
		item2.put("itemName", "BASIC COST TESTING UPDATEMODE");
		item2.put("oldMRP", "9999999999");
		item2.put("newMRP", "9999999999");
		item2.put("oldSP", "9999999999");
		item2.put("newSP", 9999999999L);
		item2.put("compId", "");
		item2.put("purchasePrice", "9999999999");
		item2.put("batchNum", "NA");
		item2.put("eanCode", "");
		item2.put("newMinSP", "0");
		item2.put("newMinSPCC", "0");
		item2.put("additionalAmt", "");
		item2.put("changeId", "0");
		item2.put("parentItemCodes", "");
		item2.put("subValueMRP", 0);
		item2.put("subValueSP", 0);

		// Add third item
		JSONObject item3 = new JSONObject();
		item3.put("itemCode", "51");
		item3.put("itemName", "CHOCOLATE ITEM 148");
		item3.put("oldMRP", "0");
		item3.put("newMRP", 178);
		item3.put("oldSP", "0");
		item3.put("newSP", 178);
		item3.put("compId", "");
		item3.put("purchasePrice", "0");
		item3.put("batchNum", "NA");
		item3.put("eanCode", "");
		item3.put("newMinSP", "0");
		item3.put("newMinSPCC", "0");
		item3.put("additionalAmt", "");
		item3.put("changeId", "0");
		item3.put("parentItemCodes", "");
		item3.put("subValueMRP", 0);
		item3.put("subValueSP", 0);

		// Add items to the array
		changeSellingListItem.put(item1);
		changeSellingListItem.put(item2);
		changeSellingListItem.put(item3);

		// Add the array to the main JSON object
		payload.put("changeSellingListItem", changeSellingListItem);

		// Print the constructed JSON payload
		String requestBody = payload.toString(4); // Pretty print with indentation
		Response response = RestAssured.given().header("Content-Type", "application/json")
				.header("Cookie", "JSESSIONID=D32E3B3C8442FC3B9A448D1B50E6B53E.jvm1") // Include
				// authentication
				// cookie
				.body(requestBody) // Attach dynamically generated JSON payload
				.log().all() // Log request details
				.post("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save");
		System.out.println(response.asPrettyString());

	}

	@Test
	public void fileRead() {
		StringBuffer stringBuffer = new StringBuffer();
		String filepath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TestAutomationFramework\\data\\categorybaseditemfetchsavecsa.json";

		try (DataInputStream dataInputStream = new DataInputStream(new FileInputStream(filepath))) {
			// Read file contents byte by byte and append to StringBuffer
			while (dataInputStream.available() > 0) {
				byte[] line = new byte[5024]; // buffer size of 1024 bytes
				int bytesRead = dataInputStream.read(line);
				if (bytesRead != -1) {// 10!=1
					String lineString = new String(line, 0, bytesRead); // Convert byte array to String
					stringBuffer.append(lineString); // Append the string to the StringBuffer
				}
			}
		} catch (IOException e) {
			System.err.println("An error occurred while reading the file: " + e.getMessage());
		}

		// Convert the StringBuffer content to a String and print
		String requestBody = stringBuffer.toString();
		System.out.println("File content:\n" + requestBody);

	}

	@Test
	public void gsonTest() throws MalformedURLException {
		try {
			// Create the root JSON object
			JSONObject requestData = new JSONObject();

			// Set the simple key-value pairs
			requestData.put("sender", "0");
			requestData.put("type", "S");
			requestData.put("base", "0");
			requestData.put("hstock", "0");
			requestData.put("catCode", "");
			requestData.put("catName", "");
			requestData.put("catValue", "");
			requestData.put("selectedOutlet", "101#102");
			requestData.put("selectedAreas", "");
			requestData.put("sendOutlet", "0");
			requestData.put("deliveryDate", "04/01/2025 12:15 PM");
			requestData.put("basedOn", "0");
			requestData.put("spgroupCode", "");
			requestData.put("spgroup", "");
			requestData.put("childItems", "0");
			requestData.put("conform", "0");

			// Create the "parentItemList" array
			requestData.put("parentItemList", new JSONArray());

			// Create the "changeSellingListItem" array
			JSONArray changeSellingListItemArray = new JSONArray();

			// Create an item for the "changeSellingListItem" array
			JSONObject item = new JSONObject();
			item.put("itemCode", "891179367");
			item.put("itemName", "CHILDITEM");
			item.put("oldMRP", "17");
			item.put("newMRP", "17");
			item.put("oldSP", "15");
			item.put("newSP", "QWERTYU"); // Invalid data to trigger negative scenario
			item.put("compId", "");
			item.put("purchasePrice", "12");
			item.put("batchNum", "NA");
			item.put("eanCode", "");
			item.put("newMinSP", "0");
			item.put("newMinSPCC", "0");
			item.put("additionalAmt", "");
			item.put("changeId", "0");
			item.put("parentItemCodes", "891179368");
			item.put("subValueMRP", 0);
			item.put("subValueSP", 0);

			// Add the item to the array
			changeSellingListItemArray.put(item);

			// Add the array to the root object
			requestData.put("changeSellingListItem", changeSellingListItemArray);

			// Serialize to JSON string
			String requestBody = requestData.toString(4); // Pretty print with indentation
			System.out.println("Request Body:\n" + requestBody);

			// Define the API URL
			String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save";
			URL urlpath = new URL(url);
			System.out.println("Constructed URL: " + urlpath);

			// Make the API call
			Response response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", "JSESSIONID=F21CD6A67E52DF3C06835710578F5D67.jvm1").body(requestBody).log().all()
					.post(url);

			// Log the response
			int statusCode = response.getStatusCode();
			System.out.println("Status Code: " + statusCode);

			// Check the status code
			if (statusCode == 400) {
				System.out.println(
						"The response is successful as a negative scenario test case because the newSP value is constructed and passed as a string instead of a numeric value, resulting in a bad request.");
			} else {
				System.out.println("Unexpected status code: " + statusCode);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void performanceTestWithGraph() {
	    int noofreq = 4;  // Now properly used to build the graph
	    int noofthread = 2;

	    // 1. Create a graph with parallel processing opportunities
	    final Map<String, List<String>> requestGraph = new ConcurrentHashMap<>();
	    String startNode = "Start";
	    
	    // Build graph using noofreq
	    List<String> allRequests = new ArrayList<>();
	    for (int i = 1; i <= noofreq; i++) {
	        allRequests.add("Request-" + i);
	    }
	    
	    // Create parallel processing paths
	    requestGraph.put(startNode, Arrays.asList(allRequests.get(0), allRequests.get(1))); // Start with 2 parallel paths
	    requestGraph.put(allRequests.get(0), Arrays.asList(allRequests.get(2))); // Request-1 → Request-3
	    requestGraph.put(allRequests.get(1), Arrays.asList(allRequests.get(2))); // Request-2 → Request-3
	    requestGraph.put(allRequests.get(2), Arrays.asList(allRequests.get(3))); // Request-3 → Request-4
	    requestGraph.put(allRequests.get(3), Collections.emptyList()); // Request-4 (terminal)

	    System.out.println("The Request map is: " + requestGraph);

	    // 2. Create thread pool
	    ExecutorService executorService = Executors.newFixedThreadPool(noofthread);

	    // 3. Shared work queue and tracking
	    BlockingQueue<String> workQueue = new LinkedBlockingQueue<>();
	    Set<String> visited = ConcurrentHashMap.newKeySet();
	    
	    // Prime the queue with initial nodes
	    workQueue.addAll(requestGraph.get(startNode));
	    System.out.println("The Request queue  is: " + workQueue);
        
	    // 4. Worker threads
	    List<Future<?>> futures = new ArrayList<>();
	    for (int i = 0; i < noofthread; i++) { //0<2=>0,1
	        futures.add(executorService.submit(() -> {
	            while (!Thread.currentThread().isInterrupted()) {
	                try {
	                    String currentNode = workQueue.poll(100, TimeUnit.MILLISECONDS);
	                    System.out.println("The test is :" + currentNode);
	                    if (currentNode == null) {
	                        if (visited.size() >= noofreq) {  // Termination check using noofreq
	                            break;
	                        }
	                        continue;
	                    }
	                    
	                    if (visited.add(currentNode)) {
	                        processRequestUsingGraph(currentNode);
	                        
	                        // Add neighbors
	                        for (String neighbor : requestGraph.getOrDefault(currentNode, Collections.emptyList())) {
	                            if (!visited.contains(neighbor)) { 
	                                workQueue.put(neighbor);
	                            }
	                        }
	                    }
	                } catch (InterruptedException e) {
	                    Thread.currentThread().interrupt();
	                    break;
	                }
	            }
	        }));
	    }

	    // 5. Monitor completion
	    try {
	        for (Future<?> future : futures) {
	            future.get();
	        }
	    } catch (Exception e) {
	        System.err.println("Error in processing: " + e.getMessage());
	    }

	    // 6. Cleanup
	    executorService.shutdown();
	    System.out.println("All " + noofreq + " requests processed!");
	    System.out.println("Visited nodes: " + visited);
	}
	private static void processRequestUsingGraph(String request) {
		try {
			// Create URL connection
			URL url = new URL("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items");
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", "JSESSIONID=3CD10401D5C207B76D72634414E049B7.jvm1");
			connection.setDoOutput(true);

			// Create JSON payload
			String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
					+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
					+ "    \"bulkCode\": \"\",\r\n" + "    \"bulkSp\": \"\",\r\n" + "    \"spBasedOn\": \"0\",\r\n"
					+ "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n" + "    \"refArea\": \"\",\r\n"
					+ "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
					+ "    \"itemCode\": \"891179372\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
					+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";

			// Write payload to output stream
			try (OutputStream os = connection.getOutputStream()) {
				os.write(jsonPayload.getBytes());
				os.flush();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

}