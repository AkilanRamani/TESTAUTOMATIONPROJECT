package PerformanceTestAutomation;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.Stack;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Phaser;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.apache.hc.core5.http.ContentType;

import org.apache.hc.client5.http.async.methods.SimpleHttpRequest;
import org.apache.hc.client5.http.async.methods.SimpleHttpResponse;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.async.CloseableHttpAsyncClient;
import org.apache.hc.client5.http.impl.async.HttpAsyncClients;
import org.apache.hc.core5.concurrent.FutureCallback;
import org.apache.hc.core5.http.Method;
import org.apache.http.HttpEntity;

import org.apache.http.client.methods.CloseableHttpResponse;

import org.apache.http.client.methods.HttpPost;

import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;

import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import groovyjarjarpicocli.CommandLine.ExecutionException;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;

import static org.testng.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;

public class RestFulWebServicePerformanceTest1 {

	// CsvPerformanceTest
	private Properties prop = null;
	private InputStream input = null;
	private String connectionUrl = null;
	private String user = null;
	private String password = null;

	private static final Object lock = new Object();
	private static int requestCount = 0;
	private static CountDownLatch latch;
	private int numRequestsPerConfig = 0;
	int CONCURRENCY_LEVEL = 0;
	private static String CSV_FILE_PATH = null;

	private static final int BULK_SIZE = 1000; // Number of requests to send

	private static final Random RANDOM = new Random();
	private static String API_URL = null;
	private static JsonNode basePayload;
	private static ObjectMapper mapper = null;
	private final AtomicInteger totalCompletedRequests = new AtomicInteger(0);
	private final AtomicInteger failedRequests = new AtomicInteger(0);
	private final AtomicInteger successCount = new AtomicInteger(0);

	private volatile boolean deadlockDetected = false;
	private ExecutorService executor;
	private static final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(30, TimeUnit.SECONDS) // Increase
																												// connection
																												// timeout
			.readTimeout(30, TimeUnit.SECONDS) // Increase read timeout
			.writeTimeout(30, TimeUnit.SECONDS) // Increase write timeout
			.build();

	// Metrics containers
	private static final ConcurrentMap<Integer, AtomicInteger> statusCodeCounts = new ConcurrentHashMap<>();
	private static final List<Long> responseTimes = Collections.synchronizedList(new ArrayList<>());
	private static final List<String> failedMessages = Collections.synchronizedList(new ArrayList<>());
	private static final List<String> successMessages = Collections.synchronizedList(new ArrayList<>());

	public Properties getPropertiesFromConfig() throws IOException {
		prop = new Properties();

		try {
			// Load the properties file
			input = new FileInputStream(
					"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\dbconfig.properties");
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
	public void loadDBCredentials() throws IOException {

		prop = getPropertiesFromConfig();
		connectionUrl = prop.getProperty("connectionUrl");
		user = prop.getProperty("username");
		password = prop.getProperty("password");

	}

	@Test
	public void testImportCsvPerformance() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/importcsv";
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\commoncp.csv";
		try {
			long responseTime = measureApiPerformance(CSV_FILE_PATH);
			System.out.println("Time taken to import data: " + responseTime + " ms");

			// Verify that response time is within an acceptable limit, e.g., less than 2000
			// ms
			assertTrue(responseTime < 2000, "API response time is too slow!");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public long measureApiPerformance(String csvFilePath) throws IOException {
		try (CloseableHttpClient client = HttpClients.createDefault()) {
			HttpPost post = new HttpPost(API_URL);
			File csvFile = new File(csvFilePath);

			HttpEntity entity = MultipartEntityBuilder.create().addBinaryBody("file", csvFile,
					org.apache.http.entity.ContentType.create("text/csv"), csvFile.getName()).build();
			post.addHeader("Cookie", getAuthCookie());
			post.setEntity(entity);

			// Measure the response time
			long startTime = System.currentTimeMillis();
			try (CloseableHttpResponse response = client.execute(post)) {
				long endTime = System.currentTimeMillis();
				long responseTime = endTime - startTime;

				System.out.println("Response Code: " + response.getStatusLine().getStatusCode());

				// Get the response body
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					String responseBody = EntityUtils.toString(responseEntity);
					System.out.println("Response Body: " + responseBody);
				}
				return responseTime;
			}
		}
	}

	@Test
	public void PerformanceTest() {
		try {
			// Generate payload with 1000 items
			Map<String, Object> payload = createPayloadWithItems(53);

			// Measure the performance metrics
			long responseTime = measureApiPerformance(payload);
			System.out.println("Time taken to save data: " + responseTime + " ms");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public long measureApiPerformance(Map<String, Object> payload) throws IOException {
		// Convert payload to JSON
		mapper = new ObjectMapper();
		String jsonPayload = mapper.writeValueAsString(payload);

		// Create HTTP client
		try (CloseableHttpClient client = HttpClients.createDefault()) {
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO";

			HttpPost post = new HttpPost(API_URL);
			post.setHeader("Content-Type", "application/json");
			post.setHeader("Cookie", getAuthCookie());
			post.setEntity(new StringEntity(jsonPayload, org.apache.http.entity.ContentType.APPLICATION_JSON));

			// Measure response time using Instant and Duration
			long startTime = System.currentTimeMillis();
			try (CloseableHttpResponse response = client.execute(post)) {

				long endTime = System.currentTimeMillis();
				long responseTime = endTime - startTime;

				// Print the response status
				System.out.println("Response Code: " + response.getStatusLine().getStatusCode());

				// Get the response body
				HttpEntity responseEntity = response.getEntity();
				if (responseEntity != null) {
					String responseContent = EntityUtils.toString(responseEntity);
					String prettyJson = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseContent);

					System.out.println("Response Body: " + prettyJson);

				}

				return responseTime;
			}
		}
	}

	// Method to generate payload with specified number of items
	private static Map<String, Object> createPayloadWithItems(int itemCount) {
		// Basic structure of the payload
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
		payload.put("itemDetails", generateItems(itemCount)); // Assuming this is a count of items or a placeholder
		payload.put("storeAllocation", new ArrayList<>()); // Assuming storeAllocation is an empty list

		return payload;
	}

	// Helper method to create a list of item details
	private static List<Map<String, Object>> generateItems(int itemCount) {
		List<Map<String, Object>> items = new ArrayList<>();
		for (int i = 51; i <= itemCount; i++) {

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
	public void FetchAndBatchInsertItems() {

		String mainDistCode = "1N60000011";
		List<String> hqItemCodes = new ArrayList<>();

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {
			// Step 1: Fetch the HQ_ITEM_CODE
			String selectQuery = "SELECT HQ_ITEM_CODE FROM HQ_ITEMMASTER hi WHERE MAIN_DIST_CODE = ?";
			try (PreparedStatement selectStmt = connection.prepareStatement(selectQuery)) {
				selectStmt.setString(1, mainDistCode);
				ResultSet resultSet = selectStmt.executeQuery();

				while (resultSet.next()) {
					hqItemCodes.add(resultSet.getString("HQ_ITEM_CODE"));
				}

				if (hqItemCodes.isEmpty()) {
					System.out.println("No item found for MAIN_DIST_CODE: " + mainDistCode);
					return; // Exit if no item codes are found
				} else {
					System.out.println("Fetched HQ_ITEM_CODES: " + hqItemCodes);
				}
			}

			// Step 2: Insert using the fetched HQ_ITEM_CODE in a batch
			String insertQuery = "INSERT INTO hq_cp_hdr (CP_DATE, HQ_DIST_CODE, HQ_ITEM_CODE, STATUS, PO_DATE, FREE_QTY, ORDER_RATE, TAX, PDISC, CP_TRAN_TYPE, ORDER_QTY, MRP, SELLP, CP_GST_CODE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			try (PreparedStatement insertStmt = connection.prepareStatement(insertQuery)) {
				connection.setAutoCommit(false); // Disable auto-commit for batch processing

				long startTime = System.currentTimeMillis();

				for (int i = 0; i < hqItemCodes.size(); i++) {
					// Check if there are enough HQ_ITEM_CODES to process

					String hqItemCode = hqItemCodes.get(i); // Get item code directly based on index

					// Set values for the prepared statement
					insertStmt.setTimestamp(1, java.sql.Timestamp.valueOf("2024-10-26 00:00:00"));
					insertStmt.setString(2, mainDistCode);
					insertStmt.setString(3, hqItemCode); // Use fetched HQ_ITEM_CODE
					insertStmt.setString(4, "PO");
					insertStmt.setTimestamp(5, java.sql.Timestamp.valueOf("2024-10-26 00:00:00"));
					insertStmt.setInt(6, 1); // Example free quantity
					insertStmt.setDouble(7, 200); // Example order rate
					insertStmt.setInt(8, 12); // Example tax
					insertStmt.setDouble(9, 12.78); // Example discount percentage
					insertStmt.setString(10, "CP");
					insertStmt.setInt(11, 12); // Example order quantity
					insertStmt.setDouble(12, 300); // Example MRP
					insertStmt.setDouble(13, 400); // Example selling price
					insertStmt.setInt(14, 5004); // Example GST code

					// Add to batch
					insertStmt.addBatch();

					// Execute the batch every 1000 inserts
					if (i % 1000 == 0) { // Execute batch after every 1000 inserts
						insertStmt.executeBatch();
						connection.commit(); // Commit the transaction
						System.out.println("Inserted 1000 records.");
					}
				}

				insertStmt.executeBatch();
				connection.commit(); // Final commit for remaining items, if any
				System.out.println("Inserted remaining records.");
				long endTime = System.currentTimeMillis();

				// Calculate and print the time taken
				long duration = endTime - startTime; // Duration in milliseconds
				System.out.println("Time taken for insertion: " + duration + " milliseconds");
				System.out.println("Fetching all records from hq_cp_hdr...");
				String fetchQuery = "SELECT * FROM hq_cp_hdr";
				try (Statement fetchStmt = connection.createStatement();
						ResultSet resultSet = fetchStmt.executeQuery(fetchQuery)) {

					ResultSetMetaData metaData = resultSet.getMetaData();
					int columnCount = metaData.getColumnCount();

					// Print column names
					for (int i = 1; i <= columnCount; i++) {
						System.out.print(metaData.getColumnName(i) + "\t");
					}
					System.out.println();

					// Print each row
					while (resultSet.next()) {
						for (int i = 1; i <= columnCount; i++) {
							System.out.print(resultSet.getObject(i) + "\t");
						}
						System.out.println();
					}
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void individualItemInsert() {

		String mainDistCode = "1N60000011";
		List<String> hqItemCodes = new ArrayList<>();

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password)) {
			// Step 1: Fetch the HQ_ITEM_CODE
			String selectQuery = "SELECT HQ_ITEM_CODE FROM HQ_ITEMMASTER hi WHERE MAIN_DIST_CODE = ?";
			try (PreparedStatement selectStmt = connection.prepareStatement(selectQuery)) {
				selectStmt.setString(1, mainDistCode);
				ResultSet resultSet = selectStmt.executeQuery();

				while (resultSet.next()) {
					hqItemCodes.add(resultSet.getString("HQ_ITEM_CODE"));
				}

				if (hqItemCodes.isEmpty()) {
					System.out.println("No item found for MAIN_DIST_CODE: " + mainDistCode);
					return; // Exit if no item codes are found
				} else {
					System.out.println("Fetched HQ_ITEM_CODES: " + hqItemCodes);
				}
			}

			// Step 2: Insert each record individually and calculate time metrics
			String insertQuery = "INSERT INTO hq_cp_hdr (CP_DATE, HQ_DIST_CODE, HQ_ITEM_CODE, STATUS, PO_DATE, FREE_QTY, ORDER_RATE, TAX, PDISC, CP_TRAN_TYPE, ORDER_QTY, MRP, SELLP, CP_GST_CODE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

			try (PreparedStatement insertStmt = connection.prepareStatement(insertQuery)) {
				connection.setAutoCommit(false);
				long totalStartTime = System.currentTimeMillis(); // Start time for all records

				for (String hqItemCode : hqItemCodes) {
					long startTime = System.currentTimeMillis(); // Start time for each insert

					// Set values for the prepared statement
					insertStmt.setTimestamp(1, java.sql.Timestamp.valueOf("2024-10-26 00:00:00"));
					insertStmt.setString(2, mainDistCode);
					insertStmt.setString(3, hqItemCode);
					insertStmt.setString(4, "PO");
					insertStmt.setTimestamp(5, java.sql.Timestamp.valueOf("2024-10-26 00:00:00"));
					insertStmt.setInt(6, 1);
					insertStmt.setDouble(7, 200);
					insertStmt.setInt(8, 12);
					insertStmt.setDouble(9, 12.78);
					insertStmt.setString(10, "CP");
					insertStmt.setInt(11, 12);
					insertStmt.setDouble(12, 300);
					insertStmt.setDouble(13, 400);
					insertStmt.setInt(14, 5004);

					insertStmt.executeUpdate(); // Insert one record at a time
					connection.commit(); // Commit after each insert if needed

					long endTime = System.currentTimeMillis(); // End time for each insert
					long duration = endTime - startTime; // Time taken for this insert
					System.out.println("Time taken for inserting item " + hqItemCode + ": " + duration + " ms");
				}

				long totalEndTime = System.currentTimeMillis();
				long totalDuration = totalEndTime - totalStartTime; // Total time for all inserts
				System.out.println("Total time taken for individual insertions: " + totalDuration + " ms");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void ApiPerformanceMetricsTest() {

		List<Long> responseTimes = new ArrayList<>();
		long totalStartTime = System.currentTimeMillis();

		for (int i = 0; i < BULK_SIZE; i++) {
			long startTime = System.currentTimeMillis();
			int responseCode = sendApiRequest();
			long endTime = System.currentTimeMillis();

			long duration = endTime - startTime;
			responseTimes.add(duration);
			System.out.println(
					"Request #" + (i + 1) + " - Response code: " + responseCode + ", Time taken: " + duration + " ms");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;

		// Calculate average using streams
		double averageTimeWithStream = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request (using stream): " + averageTimeWithStream + " ms");
	}

	private int sendApiRequest() {
		HttpURLConnection connection = null;

		try {
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/parent-offer?offerName=";
			URL url = new URL(API_URL);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.addRequestProperty("Cookie", getAuthCookie());
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);

			int responseCode = connection.getResponseCode();

			// Read and print the response content
			if (responseCode == HttpURLConnection.HTTP_OK) {
				BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
				String inputLine;
				StringBuilder content = new StringBuilder();
				while ((inputLine = in.readLine()) != null) {
					content.append(inputLine);
				}
				in.close();
				// System.out.println("Response: " + content.toString());
			}
			return responseCode;

		} catch (Exception e) {
			System.out.println("Error during API request: " + e.getMessage());
			return -1;
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	// need to continue.

	@Test
	public void DynamicPayloadLoadBalancerTest() throws IOException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/save";
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\data.json";
		List<Long> responseTimes = new ArrayList<>();
		String originalPayload = new String(Files.readAllBytes(Paths.get(CSV_FILE_PATH)), StandardCharsets.UTF_8);

		long totalStartTime = System.currentTimeMillis();

		// Iterate through requests and update offerName with a random string
		for (int i = 0; i < BULK_SIZE; i++) {
			String updatedPayload = updateOfferName(originalPayload); // Generate a random offerName

			long startTime = System.currentTimeMillis();
			int responseCode = sendPostRequest(API_URL, updatedPayload);
			long endTime = System.currentTimeMillis();

			long responseTime = endTime - startTime;
			if (responseCode == HttpURLConnection.HTTP_OK) {
				long duration = endTime - startTime;
				responseTimes.add(responseTime);
				System.out.println("Request #" + (i + 1) + " - Response code: " + responseCode + ", Time taken: "
						+ duration + " ms");
			} else {
				System.out.println("Request " + (i + 1) + " failed with response code: " + responseCode);
			}
		}
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		// Calculate average response time
		double averageTime = calculateAverageTime(responseTimes);

		System.out.println("Average response time per request: " + averageTime + " ms");
	}

	// Method to update the offerName in the JSON payload with a random string
	private String updateOfferName(String payload) {
		JSONObject jsonObject = new JSONObject(payload);
		String randomOfferName = generateRandomString(6); // Generate a random string of length 6
		jsonObject.getJSONObject("offerPromotionModel").put("offerName", randomOfferName);
		return jsonObject.toString();
	}

	// Method to generate a random alphanumeric string
	private String generateRandomString(int length) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"; // Define the characters to choose from
		StringBuilder result = new StringBuilder(length);

		for (int i = 0; i < length; i++) {
			int index = RANDOM.nextInt(characters.length()); // Get random index
			result.append(characters.charAt(index)); // Append character at the random index
		}

		return result.toString(); // Return the random string
	}

	// Method to send a POST request
	private int sendPostRequest(String targetUrl, String payload) throws IOException {

		URL url = new URL(targetUrl);
		HttpURLConnection connection = (HttpURLConnection) url.openConnection();
		connection.setRequestMethod("POST");
		connection.setRequestProperty("Content-Type", "application/json");
		connection.addRequestProperty("Cookie", getAuthCookie());
		connection.setDoOutput(true);

		try (OutputStream os = connection.getOutputStream()) {
			byte[] input = payload.getBytes(StandardCharsets.UTF_8);
			os.write(input, 0, input.length);
		}

		return connection.getResponseCode();
	}

	// Method to calculate the average response time
	private double calculateAverageTime(List<Long> responseTimes) {
		if (responseTimes.isEmpty()) {
			return 0.0;
		}

		long sum = responseTimes.stream().mapToLong(Long::longValue).sum();
		return (double) sum / responseTimes.size();
	}

	@Test
	public void testLoadPerformance() throws java.util.concurrent.ExecutionException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/api/listvalues?q=catID==2";

		executor = Executors.newFixedThreadPool(50); // Configure thread pool size based on system
														// capability
		List<Future<Long>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Submit tasks for each request
		for (int i = 0; i < BULK_SIZE; i++) {
			Future<Long> future = executor.submit(new ApiRequestTask(API_URL));
			futures.add(future);
		}

		// Collect response times
		List<Long> responseTimes = new ArrayList<>();
		/*
		 * for (Future<Long> future : futures) { try { responseTimes.add(future.get());
		 * // Retrieve and add the time taken for each request } catch
		 * (InterruptedException | ExecutionException e) {
		 * System.err.println("Error retrieving response time: " + e.getMessage()); } }
		 */
		for (int i = 0; i < futures.size(); i++) {
			try {
				Long duration = futures.get(i).get(); // Retrieve the time taken for each request
				responseTimes.add(duration);

				// Print response code and duration for each request
				System.out.println("Request #" + (i + 1) + " - Time taken: " + duration + " ms");

			} catch (InterruptedException | ExecutionException e) {
				System.err.println("Error retrieving response time: " + e.getMessage());
			}
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");

		executor.shutdown();

	}

	// Task for making a single API request
	public class ApiRequestTask implements Callable<Long> {
		private String url;

		public ApiRequestTask(String url) {
			this.url = url;
		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();
			try {
				HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
				connection.setRequestMethod("GET");
				connection.setConnectTimeout(5000);
				connection.setReadTimeout(5000);
				connection.addRequestProperty("Cookie", getAuthCookie());

				int responseCode = connection.getResponseCode();
				if (responseCode == HttpURLConnection.HTTP_OK) {
					BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
					String inputLine;
					StringBuilder content = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						content.append(inputLine);
					}
					in.close();
				}

				return System.currentTimeMillis() - startTime;
			} catch (Exception e) {
				System.err.println("Request error: " + e.getMessage());
				return 0L; // Return 0 for failed requests
			}
		}
	}

	// To contiue summary

	@Test
	public void LoadPerformanceTest() throws java.util.concurrent.ExecutionException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/hq/filter/flatoffer";
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\dataRead.json";

		executor = Executors.newFixedThreadPool(50); // Configure thread pool size based on system
														// capability
		List<Future<Long>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		StringBuilder content = new StringBuilder();

		try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
			String line;
			while ((line = br.readLine()) != null) {
				content.append(line).append(System.lineSeparator());
			}
			// System.out.println(content.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}

		// Submit tasks for each request
		for (int i = 0; i < BULK_SIZE; i++) {
			Future<Long> future = executor.submit(new ApiRequestTaskImp(API_URL, content.toString())); // Pass data
			; // for each
				// request
			futures.add(future);
		}

		// Collect response times
		List<Long> responseTimes = new ArrayList<>();
		// System.out.println( futures.size());
		for (int i = 0; i < futures.size(); i++) {

			try {
				Long duration = futures.get(i).get(); // Retrieve the time taken for each request
				responseTimes.add(duration);

				// Print response code and duration for each request
				System.out.println("Request #" + (i + 1) + " - Time taken: " + duration + " ms");

			} catch (InterruptedException | ExecutionException e) {
				System.err.println("Error retrieving response time: " + e.getMessage());
			}
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTimeWithStream = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request (using stream): " + averageTimeWithStream + " ms");

		executor.shutdown();
	}

	// Task for making a single API request
	public class ApiRequestTaskImp implements Callable<Long> {
		private final String url;
		private final String requestData; // Variable to hold data for the POST request

		public ApiRequestTaskImp(String url, String requestData) {
			this.url = url;
			this.requestData = requestData; // Initialize the request data
		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();
			int responseCode = 0; // Initialize responseCode

			try {
				// Create the connection
				HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
				connection.setRequestMethod("POST"); // Set request method to POST
				connection.setConnectTimeout(5000);
				connection.setReadTimeout(5000);
				connection.setDoOutput(true); // Enable writing to the connection

				// Set request headers if necessary
				connection.addRequestProperty("Content-Type", "application/json"); // Specify content type
				connection.addRequestProperty("Cookie", getAuthCookie());

				// Write request data to the output stream
				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = requestData.getBytes("utf-8");
					os.write(input, 0, input.length);
				}

				// Get the response code
				responseCode = connection.getResponseCode();

				// Read the response
				if (responseCode == HttpURLConnection.HTTP_OK) {
					BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
					String inputLine;
					StringBuilder content = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						content.append(inputLine);
					}
					in.close();
				}

				// Print response code
				// System.out.println("Response code: " + responseCode);

			} catch (Exception e) {
				System.err.println("Request error: " + e.getMessage());
				return 0L; // Return 0 for failed requests
			}

			long duration = System.currentTimeMillis() - startTime; // Calculate duration
			return duration; // Return the duration for this request
		}
	}

	@Test
	public void loadTest() throws InterruptedException, java.util.concurrent.ExecutionException {
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\commoncp.txt";
		List<String[]> csvData = readCSV(CSV_FILE_PATH);

		// Set up a thread pool for concurrent execution
		executor = Executors.newFixedThreadPool(50);
		List<Future<Long>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Submit tasks to the executor for each CSV row
		for (String[] row : csvData) {
			Callable<Long> task = new ApiRequestTaskTestImpl(createPayload(row));
			futures.add(executor.submit(task));
		}

		List<Long> responseTimes = new ArrayList<>();
		// Collect response times for each task
		for (int i = 0; i < futures.size(); i++) {
			Long responseTime = futures.get(i).get(); // Wait for each task to complete
			responseTimes.add(responseTime);
			System.out.println("Request #" + (i + 1) + " completed in " + responseTime + " ms");
		}
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + futures.size() + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");
		// Shut down the executor service
		executor.shutdown();
	}

	private static List<String[]> readCSV(String filePath) {
		List<String[]> data = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			br.readLine(); // Skip header
			String line;
			while ((line = br.readLine()) != null) {
				String[] values = line.split(","); // Adjust for comma-separated values
				for (int i = 0; i < values.length; i++) {
					values[i] = values[i].trim(); // Trim whitespace
				}
				data.add(values);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return data;
	}

	private static String createPayload(String[] csvRows) {
		mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		// Add static fields
		payload.put("buttonCaption", "Save and Send");
		payload.put("targetOutletId", 101);
		payload.put("shipToOutletId", 101);
		payload.put("locationId", "1");
		payload.put("expiryDate", "2572-05-31");
		payload.put("poDate", "27/10/2024");
		payload.put("deliveryDate", "2298-08-12");
		payload.put("supplierId", "1N60000011");
		payload.put("poRemarks", "Testing-123");
		payload.put("poType", "All");
		payload.put("categoryId", 0);
		payload.put("freightCharge", 0);
		payload.put("cashDiscPerc", 0);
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
		payload.put("poAmount", 2341.2749);

		ArrayNode itemDetailsArray = payload.withArray("itemDetails");

		// Create itemDetails from the CSV row
		ObjectNode itemDetails = mapper.createObjectNode();
		try {
			itemDetails.put("cp_id", 0);
			itemDetails.put("itemCode", Integer.parseInt(csvRows[0]));
			itemDetails.put("costPrice", Double.parseDouble(csvRows[4]));
			itemDetails.put("uomQty", Integer.parseInt(csvRows[2]));
			itemDetails.put("uomType", "Unit"); // Assuming static value, adjust as necessary
			itemDetails.put("convFactor", 1);
			itemDetails.put("purchaseDiscPerc", Double.parseDouble(csvRows[7]));
			itemDetails.put("purchaseDiscAmount",
					(Double.parseDouble(csvRows[4]) * Double.parseDouble(csvRows[7]) / 100)); // Calculate based on
																								// costPrice
			itemDetails.put("sellingPrice", Double.parseDouble(csvRows[5]));
			itemDetails.put("mrp", Double.parseDouble(csvRows[6]));
			itemDetails.put("freeQty", Integer.parseInt(csvRows[3]));
			itemDetails.put("tax", 12); // Assuming static value, adjust as necessary
			itemDetails.put("taxAmount", 250.8509); // Assuming static value, adjust as necessary
			itemDetails.put("amount", itemDetails.get("costPrice").asDouble() * itemDetails.get("uomQty").asDouble()); // Calculate
																														// total
																														// amount
			itemDetails.put("surchargePerc", 0);
			itemDetails.put("surchargeAmount", 0);
			itemDetails.put("additionalTaxPerc", 0);
			itemDetails.put("additionalTaxAmount", 0);
			itemDetails.put("cessPerc", 0);
			itemDetails.put("cessAmount", 0);
			itemDetails.put("edCessPerc", 0);
			itemDetails.put("edCessAmount", 0);
			itemDetails.put("addiEdCessPerc", 0);
			itemDetails.put("addiEdCessAmount", 0);
			itemDetails.put("extraCessAmount", 0);
			itemDetails.put("exciseDutyPerc", 0);
			itemDetails.put("exciseDutyAmount", 0);
			itemDetails.put("packAmount", 0);
			itemDetails.put("formulaId", 0);
			itemDetails.put("combinationId", "0");
			itemDetails.put("saletaxPerc", 0);
			itemDetails.put("cpFreightCharge", 0);
			itemDetails.put("orderQty", Integer.parseInt(csvRows[2])); // Assuming orderQty matches uomQty
			itemDetails.put("cashDiscAmount", 0); // Assuming cash discount is zero
			itemDetails.put("margin", 0);
			itemDetails.put("netOrderRate", 2341.2749); // Assuming static value, adjust as necessary
			itemDetails.put("gstTaxCode", 0); // Assuming static value, adjust as necessary
		} catch (NumberFormatException e) {
			System.err.println("Error parsing CSV row: " + e.getMessage());
		}

		// Add itemDetails to payload
		itemDetailsArray.add(itemDetails);

		// Add empty storeAllocation array
		payload.withArray("storeAllocation");

		return payload.toString();
	}

	class ApiRequestTaskTestImpl implements Callable<Long> {
		private final String requestPayload;

		public ApiRequestTaskTestImpl(String requestPayload) {
			this.requestPayload = requestPayload;

		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();

			try {
				API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO";
				URL url = new URL(API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				connection.addRequestProperty("Cookie", getAuthCookie());

				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestMethod("POST");
				connection.setDoOutput(true);

				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = requestPayload.getBytes("utf-8");
					os.write(input, 0, input.length);
				}

				int responseCode = connection.getResponseCode();
				if (responseCode == HttpURLConnection.HTTP_OK) {
					System.out.println("Success: " + responseCode);
					try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
						String inputLine;
						StringBuilder content = new StringBuilder();
						while ((inputLine = in.readLine()) != null) {
							content.append(inputLine);
						}
						// Do something with the response content if needed
						System.out.println("Response: " + content.toString());
					}
				} else {
					System.out.println("Error: " + responseCode);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			// Return the time taken for the request
			return System.currentTimeMillis() - startTime;
		}
	}

	@Test
	public void loadTestUsingCSV() throws InterruptedException, java.util.concurrent.ExecutionException {
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\file.csv";
		List<String[]> csvData = readCSVData(CSV_FILE_PATH);

		// Set up a thread pool for concurrent execution
		executor = Executors.newFixedThreadPool(50);
		List<Future<Long>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		Thread deadlockMonitor = new Thread(this::monitorForDeadlock);
		deadlockMonitor.start();
		// Check for deadlock condition before submitting tasks
		if (detectDeadlock()) {
			System.out.println("Deadlock condition detected before task submission!");
			shutdownExecutorService();
			return; // Exit the method
		}

		// Submit tasks to the executor for each CSV row
		for (String[] row : csvData) {
			if (deadlockDetected) {
				// If a deadlock is detected, break out of the loop to prevent further task
				// submissions
				System.err.println("Deadlock detected! No further tasks will be submitted.");
				shutdownExecutorService(); // Shut down the executor
				break;
			}
			Callable<Long> task = new ApiRequestTaskTestImplemnet(createPayloadReq(row));
			futures.add(executor.submit(task));
		}

		if (detectDeadlock()) {
			System.out.println("Deadlock condition detected after task submission!");
			shutdownExecutorService(); // Shut down the executor if deadlock is detected
			return; // Exit the method
		}
		List<Long> responseTimes = new ArrayList<>();
		// Collect response times for each task
		for (int i = 0; i < futures.size(); i++) {
			if (deadlockDetected) {
				System.err.println("Deadlock detected! Exiting early from task execution.");
				shutdownExecutorService(); // Shut down the executor
				break; // Exit if a deadlock was detected
			}
			Long responseTime = futures.get(i).get(); // Wait for each task to complete
			responseTimes.add(responseTime);
			System.out.println("Request #" + (i + 1) + " completed in " + responseTime + " ms");
		}
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + futures.size() + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");
		// Shut down the executor service
		executor.shutdown();

		deadlockMonitor.interrupt();
	}

	private void monitorForDeadlock() {
		while (!deadlockDetected) {
			if (detectDeadlock()) {
				System.out.println("Deadlock detected during execution!");
				deadlockDetected = true; // Set the flag to true
				// Notify and handle deadlock situation
				shutdownExecutorService();

			}
			try {
				Thread.sleep(1000); // Check every second
			} catch (InterruptedException e) {
				// Thread was interrupted; exit monitoring
				break;
			}
		}
	}

	private boolean detectDeadlock() {
		ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();

		// Check for deadlocked threads
		long[] deadlockedThreadIds = threadMXBean.findDeadlockedThreads();

		if (deadlockedThreadIds != null) {
			System.out.println("Deadlock detected! The following threads are deadlocked:");
			ThreadInfo[] threadInfos = threadMXBean.getThreadInfo(deadlockedThreadIds);
			for (ThreadInfo threadInfo : threadInfos) {
				System.out.println("Thread ID: " + threadInfo.getThreadId() + " Name: " + threadInfo.getThreadName());
				System.out.println("State: " + threadInfo.getThreadState());
				System.out.println("Blocked by: " + threadInfo.getLockName());
				System.out.println(
						"Locked: " + threadInfo.getLockOwnerName() + " (ID: " + threadInfo.getLockOwnerId() + ")");
				System.out.println();
			}
			return true; // Deadlock detected
		}
		return false; // No deadlock detected
	}

	private void shutdownExecutorService() {
		// Shutdown the executor service to prevent further task submission
		System.err.println("Shutting down the executor service.");

		// Initiate an orderly shutdown
		executor.shutdown(); // Initiates shutdown, previously submitted tasks will be executed, but no new
								// tasks will be accepted.

		// Optionally, you can force shutdown if necessary
		try {
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				executor.shutdownNow(); // Cancel currently executing tasks
				if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
					System.err.println("Executor service did not terminate.");
				}
			}
		} catch (InterruptedException ie) {
			executor.shutdownNow(); // (Re-)Cancel if current thread also interrupted
			Thread.currentThread().interrupt(); // Preserve interrupt status
		}
	}

	private static List<String[]> readCSVData(String filePath) {
		List<String[]> data = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			br.readLine(); // Skip header
			String line;
			while ((line = br.readLine()) != null) {
				// Adjust for tab-separated values if necessary
				String[] values = line.split("\t"); // Change to "\t" if the values are tab-separated

				// Trim whitespace from each value
				for (int i = 0; i < values.length; i++) {
					values[i] = values[i].trim();
				}

				// Log the values for debugging
				System.out.println("Parsed values: " + Arrays.toString(values));

				data.add(values);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return data;
	}

	private static String createPayloadReq(String[] csvRows) {
		mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		// Add static fields
		payload.put("buttonCaption", "Save and Send");
		payload.put("targetOutletId", 101);
		payload.put("shipToOutletId", 101);
		payload.put("locationId", "1");
		payload.put("expiryDate", "2572-05-31");
		payload.put("poDate", "27/10/2024");
		payload.put("deliveryDate", "2298-08-12");
		payload.put("supplierId", "1N60000011");
		payload.put("poRemarks", "Testing-123");
		payload.put("poType", "All");
		payload.put("categoryId", 0);
		payload.put("freightCharge", 0);
		payload.put("cashDiscPerc", 0);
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
		payload.put("poAmount", 2341.2749);

		ArrayNode itemDetailsArray = payload.withArray("itemDetails");

		// Create itemDetails from the CSV row
		ObjectNode itemDetails = mapper.createObjectNode();
		try {
			itemDetails.put("cp_id", 0);
			itemDetails.put("itemCode", Integer.parseInt(csvRows[0]));
			itemDetails.put("costPrice", Double.parseDouble(csvRows[4]));
			itemDetails.put("uomQty", Integer.parseInt(csvRows[2]));
			itemDetails.put("uomType", "Unit"); // Assuming static value, adjust as necessary
			itemDetails.put("convFactor", 1);
			itemDetails.put("purchaseDiscPerc", Double.parseDouble(csvRows[7]));
			itemDetails.put("purchaseDiscAmount",
					(Double.parseDouble(csvRows[4]) * Double.parseDouble(csvRows[7]) / 100)); // Calculate based on
																								// costPrice
			itemDetails.put("sellingPrice", Double.parseDouble(csvRows[5]));
			itemDetails.put("mrp", Double.parseDouble(csvRows[6]));
			itemDetails.put("freeQty", Integer.parseInt(csvRows[3]));
			itemDetails.put("tax", 12); // Assuming static value, adjust as necessary
			itemDetails.put("taxAmount", 250.8509); // Assuming static value, adjust as necessary
			itemDetails.put("amount", itemDetails.get("costPrice").asDouble() * itemDetails.get("uomQty").asDouble()); // Calculate
																														// total
																														// amount
			itemDetails.put("surchargePerc", 0);
			itemDetails.put("surchargeAmount", 0);
			itemDetails.put("additionalTaxPerc", 0);
			itemDetails.put("additionalTaxAmount", 0);
			itemDetails.put("cessPerc", 0);
			itemDetails.put("cessAmount", 0);
			itemDetails.put("edCessPerc", 0);
			itemDetails.put("edCessAmount", 0);
			itemDetails.put("addiEdCessPerc", 0);
			itemDetails.put("addiEdCessAmount", 0);
			itemDetails.put("extraCessAmount", 0);
			itemDetails.put("exciseDutyPerc", 0);
			itemDetails.put("exciseDutyAmount", 0);
			itemDetails.put("packAmount", 0);
			itemDetails.put("formulaId", 0);
			itemDetails.put("combinationId", "0");
			itemDetails.put("saletaxPerc", 0);
			itemDetails.put("cpFreightCharge", 0);
			itemDetails.put("orderQty", Integer.parseInt(csvRows[2])); // Assuming orderQty matches uomQty
			itemDetails.put("cashDiscAmount", 0); // Assuming cash discount is zero
			itemDetails.put("margin", 0);
			itemDetails.put("netOrderRate", 2341.2749); // Assuming static value, adjust as necessary
			itemDetails.put("gstTaxCode", 0); // Assuming static value, adjust as necessary
		} catch (NumberFormatException e) {
			System.err.println("Error parsing CSV row: " + e.getMessage());
		}

		// Add itemDetails to payload
		itemDetailsArray.add(itemDetails);

		// Add empty storeAllocation array
		payload.withArray("storeAllocation");

		return payload.toString();
	}

	class ApiRequestTaskTestImplemnet implements Callable<Long> {
		private final String requestPayload;

		public ApiRequestTaskTestImplemnet(String requestPayload) {
			this.requestPayload = requestPayload;

		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();

			try {
				API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO";
				URL url = new URL(API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				connection.addRequestProperty("Cookie", getAuthCookie());

				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestMethod("POST");
				connection.setDoOutput(true);

				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = requestPayload.getBytes("utf-8");
					os.write(input, 0, input.length);
				}

				int responseCode = connection.getResponseCode();
				if (responseCode == HttpURLConnection.HTTP_OK) {
					System.out.println("Success: " + responseCode);
					try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
						String inputLine;
						StringBuilder content = new StringBuilder();
						while ((inputLine = in.readLine()) != null) {
							content.append(inputLine);
						}
						// Do something with the response content if needed
						System.out.println("Response: " + content.toString());
					}
				} else {
					System.out.println("Error: " + responseCode);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			// Return the time taken for the request
			return System.currentTimeMillis() - startTime;
		}
	}

	@Test
	public void LoadTestWithoutExecutorService() throws InterruptedException {
		List<Long> responseTimes = new ArrayList<>();

		List<Thread> threads = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Create and start each thread
		for (int i = 0; i < 10; i++) {
			Thread thread = new Thread(() -> {
				long responseTime = sendApiRequestCall();
				synchronized (responseTimes) {
					responseTimes.add(responseTime);
					System.out.println(
							"Response time for request " + (responseTimes.size()) + ": " + responseTime + " ms");

				}
			});
			threads.add(thread);
			thread.start();
		}

		// Wait for all threads to complete
		for (Thread thread : threads) {
			thread.join();
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");
	}

	// Method to send an API request and return the response time
	private long sendApiRequestCall() {
		long startTime = System.currentTimeMillis();
		try {
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1";
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET"); // Set to "POST" if needed for your API
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", getAuthCookie());

			int responseCode = connection.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
				System.out.println("Request successful.");
				try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
					String inputLine;
					StringBuilder content = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						content.append(inputLine);
					}
					// Do something with the response content if needed
					// System.out.println("Response: " + content.toString());
				}

			} else {
				System.out.println("Request failed with response code: " + responseCode);
			}
		} catch (IOException e) {
			System.err.println("Request failed: " + e.getMessage());
		}
		return System.currentTimeMillis() - startTime; // Calculate response time
	}

	@Test
	public void LoadTestWithSynchronized() {
		List<Long> responseTimes = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Process each request sequentially
		for (int i = 0; i < 10; i++) {
			long responseTime = sendApiRequestGetCall();
			synchronized (responseTimes) {
				responseTimes.add(responseTime);
			}
			System.out.println("Response time for request " + (i + 1) + ": " + responseTime + " ms");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");
	}

	// Method to send an API request and return the response time
	private long sendApiRequestGetCall() {
		long startTime = System.currentTimeMillis();
		try {
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1";
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", getAuthCookie());

			int responseCode = connection.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
				System.out.println("Request successful.");
				try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
					String inputLine;
					StringBuilder content = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						content.append(inputLine);
					}
					// Optional: Print or process the response content if needed
				}
			} else {
				System.out.println("Request failed with response code: " + responseCode);
			}
		} catch (IOException e) {
			System.err.println("Request failed: " + e.getMessage());
		}
		return System.currentTimeMillis() - startTime; // Calculate and return response time
	}

	@Test
	public void LoadTestWithPost() {

		List<Long> responseTimes = new ArrayList<>();
		long totalStartTime = System.currentTimeMillis();

		// Process each request sequentially
		for (int i = 0; i < 3; i++) {
			long responseTime = sendApiPostRequest();
			synchronized (responseTimes) {
				responseTimes.add(responseTime);
			}
			System.out.println("Response time for request " + (i + 1) + ": " + responseTime + " ms");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + BULK_SIZE + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");
	}

	// Method to send a POST request and return the response time
	private long sendApiPostRequest() {
		long startTime = System.currentTimeMillis();
		try {
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/uomType";
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", getAuthCookie());
			connection.setRequestProperty("Content-Type", "application/json"); // Specify JSON content type
			connection.setDoOutput(true); // Enable output stream for request body

			CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postreq.json"; // Specify
																																						// the
																																						// path
																																						// to
																																						// your
																																						// file
			StringBuilder fileContent = new StringBuilder();

			try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
				String line;
				while ((line = br.readLine()) != null) {
					fileContent.append(line).append(System.lineSeparator()); // Append line and a newline character
				}
			} catch (IOException e) {
				e.printStackTrace(); // Handle exceptions
			}

			// Convert StringBuilder to String
			String contentAsString = fileContent.toString();
			// System.out.println(contentAsString); // Output the content

			// Send the request body
			try (DataOutputStream out = new DataOutputStream(connection.getOutputStream())) {
				out.writeBytes(contentAsString);
				out.flush();
			}

			int responseCode = connection.getResponseCode();
			if (responseCode == HttpURLConnection.HTTP_OK) {
				System.out.println("Request successful.");
				try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
					String inputLine;
					StringBuilder content = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						content.append(inputLine);
					}
					// Optional: Print or process the response content if needed
					System.out.println("Response: " + content.toString());
				}
			} else {
				System.out.println("Request failed with response code: " + responseCode);
			}
		} catch (IOException e) {
			System.err.println("Request failed: " + e.getMessage());
		}
		return System.currentTimeMillis() - startTime; // Calculate and return response time
	}

	// To continue For summary

	@Test
	public void testGetRequestPerformanceUnderLoad() {
		int numberOfThreads = 10; // Number of concurrent threads
		int requestsPerThread = 100; // Requests each thread will handle
		executor = Executors.newFixedThreadPool(numberOfThreads);

		long startTime = System.currentTimeMillis();
		long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		// Submitting tasks to the executor service
		for (int i = 0; i < numberOfThreads; i++) {
			executor.submit(() -> {
				for (int j = 0; j < requestsPerThread; j++) {
					try {
						API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/parent-offer?offerName=";
						URL url = new URL(API_URL);
						HttpURLConnection connection = (HttpURLConnection) url.openConnection();
						connection.setConnectTimeout(5000);
						connection.setReadTimeout(5000);
						connection.addRequestProperty("Cookie", getAuthCookie());
						connection.setRequestProperty("Content-Type", "application/json"); // Specify JSON content type
						connection.setDoOutput(true); // Enable output stream for request body

						int responseCode = connection.getResponseCode();
						if (responseCode == HttpURLConnection.HTTP_OK) { // Success response
							try (BufferedReader in = new BufferedReader(
									new InputStreamReader(connection.getInputStream()))) {
								StringBuilder content = new StringBuilder();
								String inputLine;
								while ((inputLine = in.readLine()) != null) {
									content.append(inputLine);
								}
								// Optionally process the content if needed
								// System.out.println("Response: " + content.toString());
								System.out.println("GET REQUEST IS SUCCESSFULL");

							}
						} else {
							System.out.println("GET request failed with response code: " + responseCode);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			});
		}

		// Shutting down the executor service
		executor.shutdown();
		try {
			boolean finished = executor.awaitTermination(1, TimeUnit.HOURS);
			assertTrue(finished, "Test did not finish in time"); // Ensure all tasks complete
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}

		long endTime = System.currentTimeMillis();
		long endMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		long totalTime = endTime - startTime;
		long memoryUsed = (endMemory - startMemory) / 1024;

		System.out.println("Total execution time: " + totalTime + " ms");
		System.out.println("Memory used: " + memoryUsed + " KB");

		// Add assertions for acceptable limits
		assertTrue(totalTime < 10000, "Performance test took too long"); // Adjust limit as needed
		assertTrue(memoryUsed < 20480, "Memory usage exceeded acceptable limit"); // Adjust limit as needed (e.g., 20
																					// MB)
	}

	@Test
	public void testPostRequestPerformanceUnderLoad() {
		int numberOfThreads = 10; // Number of concurrent threads
		int requestsPerThread = 100; // Requests each thread will handle
		executor = Executors.newFixedThreadPool(numberOfThreads);

		long startTime = System.currentTimeMillis();
		long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		// Submitting tasks to the executor service
		for (int i = 0; i < numberOfThreads; i++) {
			executor.submit(() -> {
				for (int j = 0; j < requestsPerThread; j++) {
					try {
						API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/uomType";
						URL url = new URL(API_URL);
						HttpURLConnection connection = (HttpURLConnection) url.openConnection();
						connection.setRequestMethod("POST");
						connection.setRequestProperty("Content-Type", "application/json");
						connection.addRequestProperty("Cookie", getAuthCookie());
						connection.setDoOutput(true);
						CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postreq.json"; // Specify
																																									// the
																																									// path
																																									// to
																																									// your
																																									// file
						StringBuilder fileContent = new StringBuilder();

						try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
							String line;
							while ((line = br.readLine()) != null) {
								fileContent.append(line).append(System.lineSeparator()); // Append line and a newline
																							// character
							}
						} catch (IOException e) {
							e.printStackTrace(); // Handle exceptions
						}

						// Convert StringBuilder to String
						String contentAsString = fileContent.toString();
						// System.out.println(contentAsString); // Output the content

						try (OutputStream os = connection.getOutputStream()) {
							os.write(contentAsString.getBytes());
							os.flush();
						}

						int responseCode = connection.getResponseCode();
						if (responseCode == HttpURLConnection.HTTP_OK
								|| responseCode == HttpURLConnection.HTTP_CREATED) {
							// Optionally, handle response content if needed
							System.out.println("POST request passed with response code: " + responseCode);
						} else {
							System.out.println("POST request failed with response code: " + responseCode);
						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			});
		}

		// Shutting down the executor service
		executor.shutdown();
		try {
			boolean finished = executor.awaitTermination(1, TimeUnit.HOURS);
			assertTrue(finished, "Test did not finish in time"); // Ensure all tasks complete
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			e.printStackTrace();
		}

		long endTime = System.currentTimeMillis();
		long endMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		long totalTime = endTime - startTime;
		long memoryUsed = (endMemory - startMemory) / 1024;

		System.out.println("Total execution time: " + totalTime + " ms");
		System.out.println("Memory used: " + memoryUsed + " KB");

		// Add assertions for acceptable limits
		assertTrue(totalTime < 15000, "Performance test took too long"); // Adjust limit as needed
		assertTrue(memoryUsed < 50000, "Memory usage exceeded acceptable limit"); // Adjust limit as needed (e.g., 20
																					// MB)
	}

	@Test
	public void executeGetLoadTest() {
		numRequestsPerConfig = 1000;

		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/detail/1/56";

		long startTime = System.currentTimeMillis(); // Start time for total execution

		// Loop to create and send multiple GET requests
		for (int i = 0; i < numRequestsPerConfig; i++) {
			final int requestId = i + 1;

			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time for each request

				// Create GET request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Cookie", getAuthCookie()).GET().build();

				// Send asynchronous request and handle response
				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.out.println("Request " + requestId + " - Response code: " + response.statusCode()
							+ ", Time taken for this request: " + requestDuration + " ms");
					System.out.println("Response code: " + response.statusCode());
					// System.out.println("Response body: " + response.body());
				})

						.exceptionally(ex -> {
							long requestEndTime = System.currentTimeMillis(); // End time for each request
							long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
							System.err.println("Request " + requestId + " - Request failed after " + requestDuration
									+ " ms: " + ex.getMessage());

							System.err.println("Request failed: " + ex.getMessage());
							return null;
						});
			});
			futures.add(future);

			try {
				Thread.sleep(10); // 10 milliseconds
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}

		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));

		// Join to wait for completion
		allOf.join();
		long endTime = System.currentTimeMillis(); // End time for total execution
		long totalDuration = endTime - startTime; // Total duration in milliseconds
		long totalDurationInSeconds = totalDuration / 1000; // Convert to seconds
		long millisecondsRemaining = totalDuration % 1000; // Remaining milliseconds

		System.out.println("All requests completed in: " + totalDurationInSeconds + " seconds and "
				+ millisecondsRemaining + " milliseconds");

		System.out.println("All requests completed in: " + totalDuration + " ms");
		System.out.println("All requests completed.");

	}

	// To Continue with summary

	@Test
	public void executePostLoadTest() throws IOException {
		numRequestsPerConfig = 1000;
		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/saveitemgrouping";

		long startTime = System.currentTimeMillis(); // Start time for total execution
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postdataReq.json";

		String jsonPayload = Files.readString(Path.of(CSV_FILE_PATH));
		AtomicInteger requestCounter = new AtomicInteger(1);
		// Loop to create and send multiple POST requests
		for (int i = 0; i < numRequestsPerConfig; i++) {

			long requestStartTime = System.currentTimeMillis(); // Start time for each request

			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				int requestNumber = requestCounter.getAndIncrement(); // Unique identifier for each request

				// Create JSON payload for the POST request
				try {
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.POST(HttpRequest.BodyPublishers.ofString(jsonPayload)).build();

					// Send asynchronous request and handle response
					client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
						long requestEndTime = System.currentTimeMillis(); // End time for each request
						long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
						System.out.println("Request " + requestNumber + " - Response code: " + response.statusCode()
								+ ", Time taken for this request: " + requestDuration + " ms");
					}).exceptionally(ex -> {
						System.err.println("Request " + requestNumber + " failed: " + ex.getMessage());

						return null;
					});
				} catch (Exception e) {
					System.err.println("Request " + requestNumber + " encountered an error: " + e.getMessage());
				}
			});
			futures.add(future);

			try {
				Thread.sleep(10); // 10 milliseconds
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Join to wait for completion

		long endTime = System.currentTimeMillis(); // End time for total execution
		long totalDurationInMillis = endTime - startTime; // Total duration in milliseconds
		long totalDurationInSeconds = totalDurationInMillis / 1000; // Convert to seconds
		long millisecondsRemaining = totalDurationInMillis % 1000; // Remaining milliseconds

		System.out.println("All requests completed in: " + totalDurationInSeconds + " seconds and "
				+ millisecondsRemaining + " milliseconds");

		System.out.println("All requests completed in: " + totalDurationInMillis + " ms");
		System.out.println("All requests completed.");
	}

	@Test
	public void testGetRequests() throws InterruptedException {
		numRequestsPerConfig = 1000;
		// Create a fixed thread pool with 100 threads for parallel execution
		executor = Executors.newFixedThreadPool(100);
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info";

		long startTime = System.currentTimeMillis();

		for (int i = 0; i < numRequestsPerConfig; i++) {
			final int requestNumber = i + 1;
			executor.submit(() -> {
				try {
					// Construct the full URL with query parameters
					HttpUrl url = HttpUrl.parse(API_URL).newBuilder().addQueryParameter("spType", "S")
							.addQueryParameter("itemName", "").addQueryParameter("outlet", "null")
							.addQueryParameter("area", "null").addQueryParameter("isItemCodeSearch", "1").build();

					// Build the GET request
					Request request = new Request.Builder().url(url).addHeader("Cookie", getAuthCookie()).get().build();

					// Execute the GET request
					try (Response response = client.newCall(request).execute()) {
						if (!response.isSuccessful()) {
							System.out.printf("Request %d (URL: %s) failed: %s%n", requestNumber, url, response);
						} else {
							String responseBody = response.body().string(); // Get the response body
							System.out.printf("Request %d (URL: %s) succeeded: %s%nResponse Body: %s%n", requestNumber,
									url, response, responseBody);
						}
					}
				} catch (IOException e) {
					System.out.println("Request " + requestNumber + " encountered an error: " + e.getMessage());
					e.printStackTrace();

				}
			});
		}

		// Shutdown executor service after all tasks are submitted
		executor.shutdown();
		executor.awaitTermination(1, TimeUnit.HOURS);

		long endTime = System.currentTimeMillis();

		// Calculate total time taken
		long totalTime = endTime - startTime;

		// Convert to seconds and milliseconds
		long seconds = TimeUnit.MILLISECONDS.toSeconds(totalTime);
		long milliseconds = totalTime % 1000;

		System.out.printf("All GET requests completed in %d seconds and %d milliseconds.%n", seconds, milliseconds);
		System.out.println("All GET requests completed.");
	}

	@Test
	public void testPerformanceOfPostRequests() throws IOException, InterruptedException {

		numRequestsPerConfig = 1000;
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\stockupdatepayload.json";

		// Read the payload from file once
		basePayload = mapper.readTree(new File(CSV_FILE_PATH));

		// Create a fixed thread pool with 100 threads for parallel execution
		executor = Executors.newFixedThreadPool(1000);
		long startTime = System.currentTimeMillis();

		for (int i = 0; i < numRequestsPerConfig; i++) {
			final int requestNumber = i + 1; // For printing request number
			executor.submit(() -> {
				try {
					// Generate a modified payload with a unique erpRefID
					JsonNode modifiedPayload = basePayload.deepCopy();
					String uniqueErpRefID = UUID.randomUUID().toString() + "-StockUpdate";
					((ObjectNode) modifiedPayload.get(0)).put("erpRefID", uniqueErpRefID);
					String jsonPayload = mapper.writeValueAsString(modifiedPayload);

					// Send the POST request
					RequestBody body = RequestBody.create(jsonPayload,
							MediaType.get("application/json; charset=utf-8"));
					API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/stockupdate";

					Request request = new Request.Builder().url(API_URL).post(body).addHeader("Cookie", getAuthCookie())
							.build();

					try (Response response = client.newCall(request).execute()) {
						if (!response.isSuccessful()) {
							System.out.printf("Request %d (URL: %s) failed: %s%n", requestNumber, API_URL, response);
						} else {
							String responseBody = response.body().string(); // Get the response body
							System.out.printf("Request %d (URL: %s) succeeded: %s%nResponse Body: %s%n", requestNumber,
									API_URL, response, responseBody);

						}
					}
				} catch (IOException e) {
					e.printStackTrace();
				}
			});
		}

		// Shutdown executor service after all tasks are submitted
		executor.shutdown();
		executor.awaitTermination(1, TimeUnit.HOURS);

		long endTime = System.currentTimeMillis();

		// Calculate total time taken
		long totalTime = endTime - startTime;

		// Convert to seconds and milliseconds
		long seconds = TimeUnit.MILLISECONDS.toSeconds(totalTime);
		long milliseconds = totalTime % 1000;

		System.out.printf("All POST requests completed in %d seconds and %d milliseconds.%n", seconds, milliseconds);
		System.out.println("All POST requests completed.");

		String query = "SELECT * FROM (" + "    SELECT * FROM HQ_STOCK_ADJ_DTL " + "    ORDER BY HSAD_REF_DOCID DESC"
				+ ") " + "WHERE ROWNUM <= 1000";

		try (Connection connection = DriverManager.getConnection(connectionUrl, user, password);
				PreparedStatement preparedStatement = connection.prepareStatement(query);
				ResultSet resultSet = preparedStatement.executeQuery()) {

			// Get the ResultSetMetaData to retrieve column information
			ResultSetMetaData metaData = resultSet.getMetaData();
			int columnCount = metaData.getColumnCount();

			// Print column names
			for (int i = 1; i <= columnCount; i++) {
				System.out.print(metaData.getColumnName(i) + "\t");
			}
			System.out.println(); // New line for better readability

			// Iterate through the ResultSet and print all values dynamically
			while (resultSet.next()) {
				for (int i = 1; i <= columnCount; i++) {
					// Retrieve value as a string (you can also retrieve it as the appropriate type)
					String value = resultSet.getString(i);
					System.out.print(value + "\t");
				}
				System.out.println(); // New line after each row for better readability
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testPerformanceOfHttpRequests() {

		// Array of URLs and methods, each entry containing URL and method separated by
		// a comma
		String[] urlMethods = {
				"http://10.63.39.201:8181/RayMedi_HQ/commonAjaxJsonServlet.view?ajaxid=categoryfilter,GET",
				"http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info,GET",
				"http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier,GET" };

		numRequestsPerConfig = 1000; // Number of requests to send for each URL
		executor = Executors.newFixedThreadPool(10); // Adjust thread pool size as needed

		long startTime = System.currentTimeMillis();

		// Iterate over each URL and method, submitting requests
		for (String urlMethod : urlMethods) {
			String[] parts = urlMethod.split(",");
			String url = parts[0];
			String method = parts[1];

			for (int i = 0; i < numRequestsPerConfig; i++) {
				executor.submit(() -> {
					try {
						// Create a URL object
						URL urlObj = new URL(url);
						HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
						connection.setRequestMethod(method);
						connection.addRequestProperty("Cookie", getAuthCookie());

						// Send request and get the response code
						int responseCode = connection.getResponseCode();
						StringBuilder responseContent = new StringBuilder();
						if (responseCode == HttpURLConnection.HTTP_OK) {
							try (BufferedReader reader = new BufferedReader(
									new InputStreamReader(connection.getInputStream()))) {
								String line;
								while ((line = reader.readLine()) != null) {
									responseContent.append(line);
								}
							}
						}

						// Synchronize the request count
						synchronized (lock) {
							requestCount++;
							System.out.printf("Request %d for URL: %s - Response code: %d%n", requestCount, url,
									responseCode);
							if (responseCode == HttpURLConnection.HTTP_OK) {
								System.out.printf("Response content: %s%n", responseContent.toString());
							} else {
								System.out.printf("Failed to retrieve content for request %d. Response code: %d%n",
										requestCount, responseCode);
							}
						}

						connection.disconnect(); // Disconnect after request
					} catch (IOException e) {
						System.err.println("Error sending request to " + url + ": " + e.getMessage());
					}
				});
			}
		}

		executor.shutdown(); // Initiate an orderly shutdown

		try {
			// Wait for all threads to finish, checking periodically
			if (!executor.awaitTermination(5, TimeUnit.MINUTES)) {
				System.out.println("Forcing shutdown as tasks did not finish in time...");
				executor.shutdownNow(); // Force shutdown
			} else {
				System.out.println("All requests have been processed.");
			}
		} catch (InterruptedException e) {
			System.err.println("Execution was interrupted: " + e.getMessage());
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupted status
		}
		long endTime = System.currentTimeMillis(); // End time measurement

		// Calculate total time taken
		long totalTime = endTime - startTime;

		// Convert to seconds and milliseconds
		long seconds = TimeUnit.MILLISECONDS.toSeconds(totalTime);
		long milliseconds = totalTime % 1000;

		System.out.printf("All POST requests completed in %d seconds and %d milliseconds.%n", seconds, milliseconds);
	}

	@Test
	public void executePostPerformanceTest() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save"; // Replace with your target URL
		numRequestsPerConfig = 1000; // Number of requests to send

		executor = Executors.newFixedThreadPool(10); // Adjust thread pool size as needed

		long startTime = System.currentTimeMillis(); // Start time measurement

		// Submit POST requests multiple times
		for (int i = 0; i < numRequestsPerConfig; i++) {
			executor.submit(() -> {
				try {
					// Create a URL object
					HttpURLConnection connection = (HttpURLConnection) new URL(API_URL).openConnection();
					connection.setRequestMethod("POST");
					connection.setDoOutput(true); // Indicates that we will send a request body
					connection.setRequestProperty("Content-Type", "application/json"); // Set content type
					connection.addRequestProperty("Cookie", getAuthCookie());
					CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\changesellingPostBody.json";

					String jsonInputString = new String(Files.readAllBytes(Paths.get(CSV_FILE_PATH)));

					// Write the JSON payload to the output stream
					try (OutputStream os = connection.getOutputStream()) {
						byte[] input = jsonInputString.getBytes("utf-8");
						os.write(input, 0, input.length); // Send the request body
					}

					// Send POST request and get the response code
					int responseCode = connection.getResponseCode();

					// Synchronize the request count
					synchronized (lock) {
						requestCount++;
						System.out.println("Request " + requestCount + " for URL: " + API_URL + " - Response code: "
								+ responseCode);

						if (responseCode == HttpURLConnection.HTTP_OK) {
							try (BufferedReader in = new BufferedReader(
									new InputStreamReader(connection.getInputStream()))) {
								StringBuilder response = new StringBuilder();
								String inputLine;
								while ((inputLine = in.readLine()) != null) {
									response.append(inputLine);
								}
								System.out.println("Response for request " + requestCount + ": " + response.toString());
							}
						} else {
							System.out
									.println("Request " + requestCount + " failed with response code: " + responseCode);
						}

					}
					connection.disconnect(); // Disconnect after request
				} catch (IOException e) {
					System.err.println("Error sending POST request to " + API_URL + ": " + e.getMessage());
				}
			});
		}

		executor.shutdown(); // Initiate an orderly shutdown

		try {
			// Wait for all threads to finish, checking periodically
			if (!executor.awaitTermination(5, TimeUnit.MINUTES)) {
				System.out.println("Forcing shutdown as tasks did not finish in time...");
				executor.shutdownNow(); // Force shutdown
			} else {
				System.out.println("All requests have been processed.");
			}
		} catch (InterruptedException e) {
			System.err.println("Execution was interrupted: " + e.getMessage());
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupted status
		}

		long endTime = System.currentTimeMillis(); // End time measurement

		// Calculate total time taken
		long totalTime = endTime - startTime;

		// Convert to seconds and milliseconds
		long seconds = TimeUnit.MILLISECONDS.toSeconds(totalTime);
		long milliseconds = totalTime % 1000;

		System.out.printf("All POST requests completed in %d seconds and %d milliseconds.%n", seconds, milliseconds);
	}

	@Test
	public void executeDataDrivenLoadTest() throws IOException {
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\change_selling.txt"; // Path
																																						// to
																																						// CSV
																																						// file
		numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Read CSV and generate JSON payloads
		List<Map<String, String>> dataMapList = readCsvFile(CSV_FILE_PATH);
		latch = new CountDownLatch(100 * dataMapList.size()); // Initialize the latch

		if (dataMapList.isEmpty()) {
			System.err.println("No data available for testing.");
			return;
		}

		// System.out.println("Data read from CSV: " + dataMapList);

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Specify your URL here

		// Send multiple requests per configuration
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			for (Map<String, String> dataMap : dataMapList) {
				int requestNumber = i; // Make a final variable for async logging
				String jsonPayload = generateJsonPayload(dataMap);

				if (jsonPayload == null) {
					System.err.println("Error generating JSON payload for request " + requestNumber);
					continue;
				}

				CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
					long requestStartTime = System.currentTimeMillis();

					// Create POST request
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.POST(HttpRequest.BodyPublishers.ofString(jsonPayload)).build();

					// Send async request and handle response
					client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
						long requestEndTime = System.currentTimeMillis();
						long duration = requestEndTime - requestStartTime;
						String responseBody = response.body(); // Get the response body
						System.out.println("Request " + requestNumber + " - Response code: " + response.statusCode()
								+ ", Time taken: " + duration + " ms, Response: " + responseBody);
						latch.countDown();
					}).exceptionally(ex -> {
						System.err.println("Request " + requestNumber + " failed: " + ex.getMessage());
						latch.countDown();
						return null;
					});
				});
				futures.add(future);
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Join to wait for completion of all requests

		try {
			latch.await(); // Ensure latch reaches zero
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	// Method to read CSV and store ITEMCODE and SP as key-value pairs
	public static List<Map<String, String>> readCsvFile(String filePath) {
		List<Map<String, String>> dataMapList = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			br.readLine(); // Skip header line
			while ((line = br.readLine()) != null) {
				String[] values = line.split(","); // assuming comma-separated values
				if (values.length >= 2) {
					Map<String, String> dataMap = new HashMap<>();
					dataMap.put("bulkCode", values[0].trim());
					dataMap.put("bulkSp", values[1].trim());
					dataMapList.add(dataMap);
				}
			}
		} catch (IOException e) {
			System.err.println("Error reading CSV file: " + e.getMessage());
		}
		return dataMapList;
	}

	// Method to generate JSON payload with the CSV data
	public static String generateJsonPayload(Map<String, String> dataMap) {
		mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		payload.put("productType", "1");
		payload.put("type", "B");
		payload.put("base", "0");
		payload.put("groupCode", "");
		payload.put("bulkType", "I");
		payload.put("bulkCode", dataMap.get("bulkCode"));
		payload.put("bulkSp", dataMap.get("bulkSp"));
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

		try {
			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (IOException e) {
			System.err.println("Error generating JSON payload: " + e.getMessage());
			return null;
		}
	}

	// To Continue with the summary

	@Test
	public void performanceLoadTest() {
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\change_selling.csv";
		numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		long totalStartTime = System.currentTimeMillis();

		// Read CSV and generate JSON payload
		List<Map<String, String>> dataMapList = readCsvFileReq(CSV_FILE_PATH);

		if (dataMapList == null || dataMapList.isEmpty()) {
			System.err.println("No data available for testing.");
			return;
		}

		System.out.println("CSV Data Map: " + dataMapList);

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		// Send multiple requests per configuration
		for (Map<String, String> dataMap : dataMapList) {
			System.out.println(dataMap);
			String jsonPayload = generateJsonPayloadData(dataMap);
			if (jsonPayload == null) {
				System.err.println("Error generating JSON payload.");
				continue; // Skip to the next iteration if payload generation fails

			}

			// Process each row 100 times
			for (int i = 1; i <= numRequestsPerConfig; i++) {
				int requestNumber = i; // Use final variable for logging

				// Create POST request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.POST(HttpRequest.BodyPublishers.ofString(jsonPayload)).build();

				// Replace async code with synchronous code for debugging
				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					// Print the response output instead of the payload
					System.out.println("Request " + requestNumber + " - Response code: " + response.statusCode()
							+ ", Response body: " + response.body());
				} catch (IOException | InterruptedException e) {
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
			}
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	// Method to read CSV and store ITEMCODE and SP as key-value pairs
	public static List<Map<String, String>> readCsvFileReq(String filePath) {
		List<Map<String, String>> dataMapList = new ArrayList<>();
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line;
			// Skip header line
			br.readLine();
			while ((line = br.readLine()) != null) {
				String[] values = line.split(","); // Assuming comma-separated values
				if (values.length >= 2) {
					Map<String, String> dataMap = new HashMap<>();
					dataMap.put("bulkCode", values[0].trim());
					dataMap.put("bulkSp", values[1].trim());
					dataMapList.add(dataMap);
				}
			}
		} catch (IOException e) {
			System.err.println("Error reading CSV file: " + e.getMessage());
			return null;
		}
		return dataMapList;
	}

	// Method to generate JSON payload with the CSV data
	public static String generateJsonPayloadData(Map<String, String> dataMap) {
		mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		payload.put("productType", "1");
		payload.put("type", "B");
		payload.put("base", "0");
		payload.put("groupCode", "");
		payload.put("bulkType", "I");
		payload.put("bulkCode", dataMap.get("bulkCode")); // Use the itemCode from the map
		payload.put("bulkSp", dataMap.get("bulkSp")); // Use the SP from the map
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

		try {
			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (IOException e) {
			System.err.println("Error generating JSON payload: " + e.getMessage());
			return null;
		}

	}

	@Test
	public void executeDataDrivenLoadTestPerformance() throws IOException {
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\GetRequestDataDriven.csv"; // Path
																																								// to
																																								// CSV
																																								// file
		numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Load configurations from the CSV file
		try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
			String line;
			reader.readLine(); // Skip header line

			while ((line = reader.readLine()) != null) {
				String[] data = line.split(","); // Split based on comma
				String url = data[0]; // URL is the first column
				String requestType = data[1]; // Request Type is the second column

				// Handle GET request only
				if ("GET".equalsIgnoreCase(requestType)) {
					for (int i = 1; i <= numRequestsPerConfig; i++) {
						int requestNumber = i; // Make a final variable for async logging

						CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
							long requestStartTime = System.currentTimeMillis();

							// Create GET request
							HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
									.setHeader("Cookie", getAuthCookie()).GET().build();

							// Send async request and handle response
							client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
								long requestEndTime = System.currentTimeMillis();
								long duration = requestEndTime - requestStartTime;

								// Print response details
								System.out.println("Request " + requestNumber + " to " + url + " - Response code: "
										+ response.statusCode() + ", Time taken: " + duration + " ms"
										+ ", Response body: " + response.body());
							}).exceptionally(ex -> {
								System.err.println(
										"Request " + requestNumber + " to " + url + " failed: " + ex.getMessage());
								return null;
							});
						});
						futures.add(future);
					}
				}
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Join to wait for completion of all requests

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;

		// Move the summary print to after all requests complete
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void executeDataDrivenLoadGETTestPerformance() throws IOException {
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\GetRequestDataDriven.csv"; // Path

		numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Load configurations from the CSV file
		try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
			String line;
			reader.readLine(); // Skip header line

			// Create a CountDownLatch for synchronization
			latch = new CountDownLatch(numRequestsPerConfig * 2); // Assuming you want to wait for all
																	// requests

			while ((line = reader.readLine()) != null) {
				String[] data = line.split(","); // Split based on comma
				String url = data[0]; // URL is the first column
				String requestType = data[1]; // Request Type is the second column

				// Handle GET request only
				if ("GET".equalsIgnoreCase(requestType)) {
					for (int i = 1; i <= numRequestsPerConfig; i++) {
						int requestNumber = i; // Make a final variable for async logging

						CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
							long requestStartTime = System.currentTimeMillis();

							// Create GET request
							HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
									.setHeader("Cookie", getAuthCookie()).GET().build();

							// Send async request and handle response
							client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
								long requestEndTime = System.currentTimeMillis();
								long duration = requestEndTime - requestStartTime;

								// Print response details
								System.out.println("Request " + requestNumber + " to " + url + " - Response code: "
										+ response.statusCode() + ", Time taken: " + duration + " ms"
										+ ", Response body: " + response.body());

								// Count down the latch after processing the response
								latch.countDown();
							}).exceptionally(ex -> {
								System.err.println(
										"Request " + requestNumber + " to " + url + " failed: " + ex.getMessage());

								// Count down the latch even if there's an error
								latch.countDown();
								return null;
							});
						});
						futures.add(future);
					}
				}
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Join to wait for completion of all requests

		try {
			latch.await(); // Wait until all requests are done
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - totalStartTime;

		// Now, print the summary after all requests are done
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	public String getAuthCookie() {
		return "JSESSIONID=502AAE0126BC5EE5ABA0EB620E03D37C.jvm1; ";

	}

	@Test
	public void ApiLoadTester() throws InterruptedException {
		CONCURRENCY_LEVEL = 100;
		numRequestsPerConfig = 1000;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/getPriceLevel";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		latch = new CountDownLatch(numRequestsPerConfig); // Initialize the latch with total requests count
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		AtomicInteger requestCounter = new AtomicInteger(1); // To keep track of request number
		AtomicInteger successCount = new AtomicInteger(0); // To count successful requests
		AtomicInteger failureCount = new AtomicInteger(0); // To count failed requests
		long startTime = System.currentTimeMillis(); // Start time to measure total duration

		// Start a loop from 1 to NUM_REQUESTS (inclusive)
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				int currentRequestNumber = requestCounter.getAndIncrement(); // Get and increment request number
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).GET() // Use POST if you are sending data
						.build();

				long requestStartTime = System.currentTimeMillis();

				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis();
					long duration = requestEndTime - requestStartTime;
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + currentRequestNumber + " Success - Time: " + duration + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + currentRequestNumber + " Failed - Status: "
								+ response.statusCode() + ", Time: " + duration + " ms");
						System.err.println("Response Body: " + response.body());
					}
					latch.countDown(); // Decrement latch count when request is done
				}).exceptionally(ex -> {
					failureCount.incrementAndGet();
					System.err.println("Request " + currentRequestNumber + " failed: " + ex.getMessage());
					latch.countDown(); // Decrement latch count if there is an exception
					return null;
				});
			});
			futures.add(future); // Add future to list

			// Control concurrency with batch processing
			if (i > 0 && i % CONCURRENCY_LEVEL == 0) {
				latch.await(10, TimeUnit.SECONDS); // Wait for the batch of requests to complete
			}
		}

		// Wait for all requests to complete
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		latch.await(); // Ensure all requests have completed

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());
	}

	@Test
	public void postAPILoadTester() throws InterruptedException, IOException {

		CONCURRENCY_LEVEL = 100;
		numRequestsPerConfig = 1000;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/loadPriceLevelData";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		latch = new CountDownLatch(numRequestsPerConfig); // Initialize the latch with total requests count
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		AtomicInteger requestCounter = new AtomicInteger(1); // To keep track of request number
		AtomicInteger successCount = new AtomicInteger(0); // To count successful requests
		AtomicInteger failureCount = new AtomicInteger(0); // To count failed requests
		long startTime = System.currentTimeMillis(); // Start time to measure total duration

		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postloadapi.json"; // Provide
																																						// the
																																						// correct
																																						// file
																																						// path
		String content = Files.readString(Paths.get(CSV_FILE_PATH));
		// Start a loop from 1 to NUM_REQUESTS (inclusive)
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				int currentRequestNumber = requestCounter.getAndIncrement(); // Get and increment request number
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10))
						.POST(HttpRequest.BodyPublishers.ofString(content, StandardCharsets.UTF_8)) // Set POST request
																									// with JSON body
						.build();

				long requestStartTime = System.currentTimeMillis();

				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis();
					long duration = requestEndTime - requestStartTime;
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + currentRequestNumber + " Success - Time: " + duration + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + currentRequestNumber + " Failed - Status: "
								+ response.statusCode() + ", Time: " + duration + " ms");
						System.err.println("Response Body: " + response.body());
					}
					latch.countDown(); // Decrement latch count when request is done
				}).exceptionally(ex -> {
					failureCount.incrementAndGet();
					System.err.println("Request " + currentRequestNumber + " failed: " + ex.getMessage());
					latch.countDown(); // Decrement latch count if there is an exception
					return null;
				});
			});
			futures.add(future); // Add future to list

			// Control concurrency with batch processing
			if (i > 0 && i % CONCURRENCY_LEVEL == 0) {
				latch.await(10, TimeUnit.SECONDS); // Wait for the batch of requests to complete
			}
		}

		// Wait for all requests to complete
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		latch.await(); // Ensure all requests have completed

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());
	}

	@Test
	public void cyclicbarrierLoadTest()
			throws BrokenBarrierException, IOException, java.util.concurrent.ExecutionException {
		int maxRetries = 3;
		CONCURRENCY_LEVEL = 2;
		numRequestsPerConfig = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save";
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\savecsdata.json";
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(30)).build();
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		long startTime = System.currentTimeMillis();
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL); // Use thread pool to manage concurrency
		CyclicBarrier barrier = new CyclicBarrier(CONCURRENCY_LEVEL, () -> {
			// Called when one batch is completed, to print the batch status
			System.out.println("Batch of " + CONCURRENCY_LEVEL + " requests completed.");
		});

		// Load content from the CSV file
		String content = Files.readString(Paths.get(CSV_FILE_PATH));

		// Start submitting requests
		List<Future<?>> futures = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			futures.add(executor.submit(() -> {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)) // Timeout for the HTTP request
						.POST(HttpRequest.BodyPublishers.ofString(content)).build();

				int attempt = 0;
				boolean success = false;
				while (attempt < maxRetries && !success) {
					try {
						attempt++;
						// Log the request attempt
						System.out
								.println("Request " + requestNumber + " - Attempt " + attempt + " is being processed.");
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
						long requestEndTime = System.currentTimeMillis();

						if (response.statusCode() == 200) {
							successCount.incrementAndGet();
							success = true;
							System.out
									.println("Request " + requestNumber + " Success - Time: " + requestEndTime + " ms");
							System.out.println("Response Body: " + response.body());
						} else {
							System.err.println("Request " + requestNumber + " Attempt " + attempt + " Failed - Status: "
									+ response.statusCode() + ", Time: " + requestEndTime + " ms");
							System.err.println("Response Body: " + response.body());
							failureCount.incrementAndGet();
						}
					} catch (Exception e) {
						System.err.println(
								"Request " + requestNumber + " Attempt " + attempt + " failed: " + e.getMessage());
						failureCount.incrementAndGet();
					}
				}

				try {
					Thread.sleep(1000);
					// Log that the thread (not the request) is reaching the barrier
					System.out.println("Thread for request " + requestNumber + " reaching the barrier.");
					System.out.println("Thread " + Thread.currentThread().getName() + " is waiting at barrier...");
					barrier.await(30, TimeUnit.SECONDS); // Wait at the barrier until all threads reach this point
					System.out.println("Thread " + Thread.currentThread().getName() + " passed the barrier.");
					Thread.sleep(1000); // Sleep for 1 second after barrier
				} catch (InterruptedException e) {
					long threadId = Thread.currentThread().getId();
					System.err.println("Thread with ID " + threadId + " was interrupted while waiting at the barrier.");
					Thread.currentThread().interrupt(); // Restore interrupted status
				} catch (BrokenBarrierException e) {
					System.err.println("BrokenBarrierException: Barrier was broken unexpectedly.");
					System.err.println(
							"Thread " + Thread.currentThread().getName() + " failed at barrier: " + e.getMessage());

				} catch (TimeoutException e) {
					System.err.println("Thread " + Thread.currentThread().getName() + " timed out at barrier.");
					e.printStackTrace();
				}
			}));

			if (requestNumber > 0 && requestNumber % CONCURRENCY_LEVEL == 0) {
				try {
					System.out.println("Waiting for batch to complete...");
					barrier.await(60, TimeUnit.SECONDS); // Increased timeout to 30 seconds
				} catch (TimeoutException e) {
					System.err.println("TimeoutException: Waiting for barrier timed out.");
				} catch (InterruptedException e) {
					System.err.println("InterruptedException: Thread interrupted while waiting at barrier.");
					Thread.currentThread().interrupt();
					System.err.println("Error at barrier: " + e.getMessage());
					e.printStackTrace();

				}
			}
		}

		// Wait for all futures to complete
		for (Future<?> future : futures) {
			try {
				future.get();
			} catch (ExecutionException e) {
				System.err.println("ExecutionException while waiting for future: " + e.getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Thread interrupted while waiting for future.");
			}
		}
		// Shut down the executor service
		executor.shutdown();
		System.out.println("Executor shutdown initiated.");
		try {
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				executor.shutdownNow(); // Forcefully shut down if tasks aren't finished
				System.err.println("Executor did not terminate in the specified time.");
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Final summary - force a delay to ensure everything has completed
		try {
			Thread.sleep(3000); // Add 1 second delay to ensure tasks finish
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Attempting to print final summary.");
		// Print final summary
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());
	}
//AKILAN
	// To Contiue

	@Test
	public void cyclicBarrierGetCallTest()
			throws BrokenBarrierException, java.util.concurrent.ExecutionException, IOException {
		int maxRetries = 3;
		CONCURRENCY_LEVEL = 2;
		numRequestsPerConfig = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(30)).build();
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		long startTime = System.currentTimeMillis();
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL * 2); // Increased the thread pool size to handle more
																		// tasks
		CyclicBarrier barrier = new CyclicBarrier(CONCURRENCY_LEVEL, () -> {
			// Called when all threads in the batch reach the barrier
			System.out.println("Batch of " + CONCURRENCY_LEVEL + " requests completed.");
		});

		// Start submitting requests
		List<Future<?>> futures = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			futures.add(executor.submit(() -> {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)) // Timeout for the HTTP request
						.GET() // Change from POST to GET
						.build();

				int attempt = 0;
				boolean success = false;
				while (attempt < maxRetries && !success) {
					try {
						attempt++;
						// Log the request attempt
						System.out
								.println("Request " + requestNumber + " - Attempt " + attempt + " is being processed.");
						long startRequestTime = System.currentTimeMillis();
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
						long endRequestTime = System.currentTimeMillis();

						if (response.statusCode() == 200) {
							successCount.incrementAndGet();
							success = true;
							System.out.println("Request " + requestNumber + " Success - Time: "
									+ (endRequestTime - startRequestTime) + " ms");
							System.out.println("Response Body: " + response.body());
						} else {
							System.err.println("Request " + requestNumber + " Attempt " + attempt + " Failed - Status: "
									+ response.statusCode() + ", Time: " + (endRequestTime - startRequestTime) + " ms");
							System.err.println("Response Body: " + response.body());
							failureCount.incrementAndGet();
						}
					} catch (Exception e) {
						System.err.println(
								"Request " + requestNumber + " Attempt " + attempt + " failed: " + e.getMessage());
						failureCount.incrementAndGet();
					}
				}

				try {
					// Log the thread reaching the barrier
					System.out.println("Thread for request " + requestNumber + " reaching the barrier.");
					barrier.await(130, TimeUnit.SECONDS); // Increased timeout to 60 seconds
					System.out.println("Thread " + Thread.currentThread().getName() + " passed the barrier.");
					Thread.sleep(1000); // Sleep for 1 second after barrier
				} catch (InterruptedException e) {
					System.err.println("Thread " + Thread.currentThread().getName()
							+ " was interrupted while waiting at the barrier.");
					Thread.currentThread().interrupt(); // Restore interrupted status
				} catch (BrokenBarrierException e) {
					System.err.println("BrokenBarrierException: Barrier was broken unexpectedly.");
				} catch (TimeoutException e) {
					System.err.println("Thread " + Thread.currentThread().getName() + " timed out at barrier.");
					e.printStackTrace();
				}
			}));

			// Wait for the batch to complete before continuing
			if (requestNumber > 0 && requestNumber % CONCURRENCY_LEVEL == 0) {
				try {
					System.out.println("Waiting for batch to complete...");
					barrier.await(130, TimeUnit.SECONDS); // Increased timeout to 60 seconds
				} catch (TimeoutException e) {
					System.err.println("TimeoutException: Waiting for barrier timed out.");
				} catch (InterruptedException e) {
					System.err.println("InterruptedException: Thread interrupted while waiting at barrier.");
					Thread.currentThread().interrupt();
				}
			}
		}

		// Wait for all futures to complete
		for (Future<?> future : futures) {
			try {
				future.get();
			} catch (ExecutionException e) {
				System.err.println("ExecutionException while waiting for future: " + e.getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Thread interrupted while waiting for future.");
			}
		}

		// Shut down the executor service
		executor.shutdown();
		System.out.println("Executor shutdown initiated.");
		try {
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				executor.shutdownNow(); // Forcefully shut down if tasks aren't finished
				System.err.println("Executor did not terminate in the specified time.");
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Final summary - force a delay to ensure everything has completed
		try {
			Thread.sleep(3000); // Add 3-second delay to ensure tasks finish
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Attempting to print final summary.");
		// Print final summary
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());

	}

	@Test
	public void forkedJoinThreadPoolLoadTest()
			throws InterruptedException, java.util.concurrent.ExecutionException, TimeoutException {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info"; // Replace with your API
																								// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CONCURRENCY_LEVEL = 50; // Number of concurrent requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Use ForkJoinPool for parallel execution with a defined concurrency level
		ForkJoinPool forkJoinPool = new ForkJoinPool(CONCURRENCY_LEVEL);

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).GET() // Use GET method
						.build();
				long startRequestTime = System.currentTimeMillis();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long endRequestTime = System.currentTimeMillis();
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());

					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());

						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null;
			});
		}

		// Execute tasks in parallel within the ForkJoinPool
		List<Future<Void>> futures = forkJoinPool.invokeAll(tasks);

		// Track incomplete tasks
		List<Callable<Void>> incompleteTasks = new ArrayList<>();

		// Wait for all tasks to complete or handle timeouts
		for (Future<Void> future : futures) {
			try {
				// Set a timeout for waiting for each task to complete (e.g., 30 seconds)
				future.get(30, TimeUnit.SECONDS);
			} catch (TimeoutException e) {
				System.err.println("Task timed out");
				incompleteTasks.add(tasks.get(futures.indexOf(future))); // Track the incomplete task
			} catch (ExecutionException e) {
				System.err.println("Execution exception: " + e.getCause().getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt(); // Preserve interrupt status
				System.err.println("Task was interrupted");
			}
		}

		// Optionally retry incomplete tasks
		if (!incompleteTasks.isEmpty()) {
			System.out.println("Retrying incomplete tasks...");
			List<Future<Void>> retryFutures = forkJoinPool.invokeAll(incompleteTasks);
			for (Future<Void> retryFuture : retryFutures) {
				retryFuture.get(30, TimeUnit.SECONDS); // Retry with timeout handling
			}
		}

		// Print total duration and summary of results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	@Test
	public void parallelStreamTaskExecutor() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier"; // Replace with your API
																								// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CONCURRENCY_LEVEL = 50; // Number of concurrent requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Use ForkJoinPool for parallel execution with a defined concurrency level
		ForkJoinPool forkJoinPool = new ForkJoinPool(CONCURRENCY_LEVEL);

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).GET() // Use GET method
						.build();
				long startRequestTime = System.currentTimeMillis();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long endRequestTime = System.currentTimeMillis();
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null;
			});
		}

		// Execute tasks in parallel within the ForkJoinPool
		forkJoinPool.submit(() -> tasks.parallelStream().forEach(task -> {
			try {
				task.call();
			} catch (Exception e) {
				e.printStackTrace();
			}
		})).join();

		// Print total duration and summary of results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	// To Continue

	@Test
	public void parallelStreamTaskExecutorLoad() throws IOException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Replace with your API
																								// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CONCURRENCY_LEVEL = 50; // Number of concurrent requests
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\csitemsdata.json";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Use ForkJoinPool for parallel execution with a defined concurrency level
		ForkJoinPool forkJoinPool = new ForkJoinPool(CONCURRENCY_LEVEL);

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		Path filePath = Path.of(CSV_FILE_PATH);

		// Read the content of the file as a String
		String content = Files.readString(filePath);

		// Print the content
		System.out.println(content);
		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				// Prepare the POST request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Assuming
																										// getAuthCookie()
																										// is defined
																										// elsewhere
						.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(content)) // Replace
																											// with your
																											// POST body
																											// content
						.build();

				long startRequestTime = System.currentTimeMillis();

				try {
					// Send the request
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long endRequestTime = System.currentTimeMillis();
					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null; // Return null for Callable
			});

			// Execute tasks in parallel within the ForkJoinPool
			forkJoinPool.submit(() -> tasks.parallelStream().forEach(task -> {
				try {
					task.call();
				} catch (Exception e) {
					e.printStackTrace();
				}
			})).join();

			// Print total duration and summary of results
			long totalEndTime = System.currentTimeMillis();
			long totalDuration = totalEndTime - startTime;
			System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
					+ (totalDuration % 1000) + " milliseconds");
			System.out.println("Success count: " + successCount.get());
			System.out.println("Failure count: " + failureCount.get());

		}

	}

	@Test
	public void taskTimerScheduleExecute() {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/assembly-auto-update-prop"; // Replace
																												// with
																												// your
																												// API
																												// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CONCURRENCY_LEVEL = 50; // Number of concurrent requests
		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
		Timer timer = new Timer();
		long startTime = System.currentTimeMillis();

		// Schedule the requests
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			timer.schedule(new TimerTask() {
				@Override
				public void run() {
					// Request time calculation starts here
					long startRequestTime = System.currentTimeMillis();

					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.timeout(Duration.ofSeconds(10)).GET().build();

					try {
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
						long endRequestTime = System.currentTimeMillis();

						if (response.statusCode() == 200) {
							successCount.incrementAndGet();
							System.out.println("Request " + requestNumber + " Success");
							System.out.println("Request " + requestNumber + " Success - Time: "
									+ (endRequestTime - startRequestTime) + " ms");
							System.out.println("Response Body: " + response.body());
						} else {
							failureCount.incrementAndGet();
							System.err
									.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
							System.out.println("Request " + requestNumber + " failed - Time: "
									+ (endRequestTime - startRequestTime) + " ms");
							System.out.println("Response Body: " + response.body());
						}
					} catch (Exception e) {
						failureCount.incrementAndGet();
						long endRequestTime = System.currentTimeMillis();
						System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
					}
				}
			}, i * 100); // Delay each request by 100ms
		}

		// Wait for all tasks to complete and then print the final summary
		try {
			Thread.sleep(numRequestsPerConfig * 100 + 1000); // Wait for all requests to complete (extra time for delay)
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Print total duration and summary of results after all requests are completed
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());
	}

	@Test
	public void timeTaskSchedularRequestForPost() throws IOException {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Replace with your API
																								// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CONCURRENCY_LEVEL = 50; // Number of concurrent requests
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\csitemsdata.json";

		// Counters for successful and failed requests
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);
		AtomicInteger requestsCompleted = new AtomicInteger(0);

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		Timer timer = new Timer();
		long startTime = System.currentTimeMillis();

		Path filePath = Path.of(CSV_FILE_PATH);

		// Read the content of the file as a String
		String content = Files.readString(filePath);

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			timer.schedule(new TimerTask() {
				@Override
				public void run() {
					// Request time calculation starts here
					long startRequestTime = System.currentTimeMillis();

					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Assuming
																											// getAuthCookie()
																											// is
																											// defined
																											// elsewhere
							.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(content)) // Example
																												// payload
							.build();

					try {
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
						long endRequestTime = System.currentTimeMillis();

						if (response.statusCode() == 200) {
							successCount.incrementAndGet();
							System.out.println("Request " + requestNumber + " Success");
							System.out.println("Request " + requestNumber + " Success - Time: "
									+ (endRequestTime - startRequestTime) + " ms");
							System.out.println("Response Body: " + response.body());
						} else {
							failureCount.incrementAndGet();
							System.err
									.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
							System.out.println("Request " + requestNumber + " failed - Time: "
									+ (endRequestTime - startRequestTime) + " ms");
							System.out.println("Response Body: " + response.body());
						}
					} catch (Exception e) {
						failureCount.incrementAndGet();
						long endRequestTime = System.currentTimeMillis();
						System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
						System.out.println("Request " + requestNumber + " failed - Time: "
								+ (endRequestTime - startRequestTime) + " ms");
					} finally {
						// Increment the request completion count
						requestsCompleted.incrementAndGet();
					}
				}
			}, i * 100); // Delay each request by 100ms
		}

		// Print summary results after all requests are scheduled
		// Adding a delay before the summary to ensure all requests are completed
		while (requestsCompleted.get() < numRequestsPerConfig) {
			try {
				Thread.sleep(50); // Wait for 50ms before checking again
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		long totalEndTime = System.currentTimeMillis();

		// Print summary results
		System.out.println("\nSummary Results:");
		System.out.println("Total requests: " + numRequestsPerConfig);

		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Successful requests: " + successCount.get());
		System.out.println("Failed requests: " + failureCount.get());

	}

	@Test
	public void ScheduledExecutorService() throws InterruptedException {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/defaultApplicableOnline"; // Replace
																											// with your
																											// API
																											// endpoint
		numRequestsPerConfig = 100; // Total number of requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
		long startTime = System.currentTimeMillis();

		// Create a ScheduledExecutorService for periodic task execution
		java.util.concurrent.ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;

			// Schedule tasks to execute at fixed intervals
			scheduler.schedule(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time of the request
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				// Create the GET request directly inside this method
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Add auth cookie
						.timeout(Duration.ofSeconds(10)).GET() // Use GET method
						.build();

				try {
					// Send the request and handle the response
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis(); // End time of the request

					// Calculate request duration
					long requestDuration = requestEndTime - requestStartTime;

					if (response.statusCode() == 200) {
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						System.out.println("Request " + requestNumber + " Failed");
						System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
						System.out.println("Response Body: " + response.body());
					}

				} catch (Exception e) {
					long requestEndTime = System.currentTimeMillis(); // End time of the request (in case of failure)
					long requestDuration = requestEndTime - requestStartTime;
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
				}
			}, i, TimeUnit.MILLISECONDS); // Schedule each request with a delay of `i` milliseconds
		}

		// Sleep for the total duration to ensure all requests finish
		Thread.sleep(2000); // Adjust this based on your request volume

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		scheduler.shutdown(); // Shutdown the scheduler
	}

	@Test
	public void testScheduledExecutorService() throws InterruptedException {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/conversionTypes"; // Replace with your
																									// API endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\uomdataPost.json";
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Create a ScheduledExecutorService for periodic task execution
		java.util.concurrent.ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;

			// Schedule tasks to execute at fixed intervals
			scheduler.schedule(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time of the request
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				String originalPayload = null;
				try {
					originalPayload = new String(Files.readAllBytes(Paths.get(CSV_FILE_PATH)), StandardCharsets.UTF_8);
				} catch (IOException e) {

					e.printStackTrace();
				}

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Add auth cookie
						.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(originalPayload)) // Use
																													// POST
																													// method
																													// with
																													// JSON
																													// body
						.build();

				try {
					// Send the request and handle the response
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis(); // End time of the request

					// Calculate request duration
					long requestDuration = requestEndTime - requestStartTime;

					if (response.statusCode() == 200) {
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						System.out.println("Request " + requestNumber + " Failed");
						System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
						System.out.println("Response Body: " + response.body());
					}

				} catch (Exception e) {
					long requestEndTime = System.currentTimeMillis(); // End time of the request (in case of failure)
					long requestDuration = requestEndTime - requestStartTime;
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
				}
			}, i, TimeUnit.MILLISECONDS); // Schedule each request with a delay of `i` milliseconds
		}

		// Sleep for the total duration to ensure all requests finish
		Thread.sleep(2000); // Adjust this based on your request volume

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		scheduler.shutdown(); // Shutdown the scheduler
	}

	// To continue

	@Test
	public void parallelStreamLoadTest() {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/save-hq?selectAll=0"; // Replace with
																										// your API
																										// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\saveuomdata.json";
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Generate a list of request numbers from 1 to NUM_REQUESTS (inclusive)
		List<Integer> requestNumbers = IntStream.range(1, numRequestsPerConfig + 1).boxed()
				.collect(Collectors.toList());

		// Use parallel stream to send requests concurrently
		requestNumbers.parallelStream().forEach(requestNumber -> {
			// Define your JSON request body here
			StringBuilder contentBuilder = new StringBuilder();
			try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
				String line;
				while ((line = reader.readLine()) != null) {
					contentBuilder.append(line).append(System.lineSeparator());
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			String content = contentBuilder.toString();

			long requestStartTime = System.currentTimeMillis(); // Start time of the request
			System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
					.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
					.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(content)) // POST method
																										// with body
					.build();

			try {
				HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
				long requestEndTime = System.currentTimeMillis(); // End time of the request

				long requestDuration = requestEndTime - requestStartTime; // Duration of the request

				// Log the results
				if (response.statusCode() == 200) {
					System.out.println("Request " + requestNumber + " Success");
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
					System.out.println("Response Body: " + response.body());
				} else {
					System.out.println("Request " + requestNumber + " Failed");
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
					System.out.println("Response Body: " + response.body());
				}
			} catch (Exception e) {
				long requestEndTime = System.currentTimeMillis(); // End time of the request (in case of failure)
				long requestDuration = requestEndTime - requestStartTime; // Duration of the request

				System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
			}
		});

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void parallelStreamLoadTestForGetReq() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1"; // Replace
																																				// with
																																				// your
																																				// API
																																				// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Generate a list of request numbers from 1 to numRequestsPerConfig (inclusive)
		List<Integer> requestNumbers = IntStream.rangeClosed(1, numRequestsPerConfig).boxed()
				.collect(Collectors.toList());

		// Use parallel stream to send requests concurrently
		requestNumbers.parallelStream().forEach(requestNumber -> {
			long requestStartTime = System.currentTimeMillis(); // Start time of the request
			System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

			// Build the GET request
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
					.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Ensure
																									// getAuthCookie()
																									// provides valid
																									// cookies
					.timeout(Duration.ofSeconds(10)).GET() // Use GET method
					.build();

			try {
				// Send the GET request
				HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
				long requestEndTime = System.currentTimeMillis(); // End time of the request
				long requestDuration = requestEndTime - requestStartTime; // Duration of the request

				// Log the results
				if (response.statusCode() == 200) {
					System.out.println("Request " + requestNumber + " Success");
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
					System.out.println("Response Body: " + response.body());
				} else {
					System.out.println("Request " + requestNumber + " Failed");
					System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
					System.out.println("Response Body: " + response.body());
				}
			} catch (Exception e) {
				long requestEndTime = System.currentTimeMillis(); // End time of the request (in case of failure)
				long requestDuration = requestEndTime - requestStartTime; // Duration of the request

				System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				System.out.println("Request " + requestNumber + " Duration: " + requestDuration + " ms");
			}
		});

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void aysncSupplyReqLoadTest() throws java.util.concurrent.ExecutionException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/save-hq?selectAll=0"; // Replace with
																										// your API
																										// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\saveuomdata.json";
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Load JSON data from file
		StringBuilder contentBuilder = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
			String line;
			while ((line = reader.readLine()) != null) {
				contentBuilder.append(line).append(System.lineSeparator());
			}
		} catch (IOException e) {
			System.out.println("Failed to load JSON data. Aborting test.");
			e.printStackTrace();
			return;
		}
		String jsonBody = contentBuilder.toString();

		// Create a list to hold CompletableFuture instances
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		// Schedule requests asynchronously
		IntStream.rangeClosed(1, numRequestsPerConfig).forEach(requestNumber -> {
			CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
						.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(jsonBody)).build();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request " + requestNumber + " End - Time: " + requestEndTime);
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");

					// Log the results
					if (response.statusCode() == 200) {
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Response Body: " + response.body());
					} else {
						System.out.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Response Body: " + response.body());
					}
				} catch (IOException | InterruptedException e) {
					long requestEndTime = System.currentTimeMillis();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");
				}
				return null;
			});
			futures.add(future);
		});

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		try {
			allOf.get(); // Waits for all futures to complete
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void asyncSupplyReqLoadTest() throws java.util.concurrent.ExecutionException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1"; // Replace
																																				// with
																																				// your
																																				// API
																																				// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Load JSON data from file (if required for GET request, but not used in GET
		// directly)

		// Create a list to hold CompletableFuture instances
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		// Schedule requests asynchronously
		IntStream.rangeClosed(1, numRequestsPerConfig).forEach(requestNumber -> {
			CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				// Create a GET request (no body)
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Assuming a
																										// method to get
																										// the auth
																										// cookie
						.timeout(Duration.ofSeconds(10)).GET() // Change to GET method
						.build();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request " + requestNumber + " End - Time: " + requestEndTime);
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");

					// Log the results
					if (response.statusCode() == 200) {
						System.out.println("Request " + requestNumber + " Success");
						System.out.println("Response Body: " + response.body());
					} else {
						System.out.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Response Body: " + response.body());
					}
				} catch (IOException | InterruptedException e) {
					long requestEndTime = System.currentTimeMillis();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");
				}
				return null;
			});
			futures.add(future);
		});

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		try {
			allOf.get(); // Waits for all futures to complete
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
	}

	@Test
	public void runAsynchronousReqGetCall() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";
		numRequestsPerConfig = 100;
		long startTime = System.currentTimeMillis();

		// Step 1: Create a custom ForkJoinPool with 50 threads
		ForkJoinPool customPool = new ForkJoinPool(50);

		// Step 2: Create a list of CompletableFutures for asynchronous tasks
		List<CompletableFuture<Void>> requests = IntStream.rangeClosed(1, numRequestsPerConfig)
				.mapToObj(requestId -> CompletableFuture.runAsync(() -> {
					long requestStartTime = System.currentTimeMillis(); // Start time for each request
					System.out.println("Sending GET request #" + (requestId + 1) + " Start Time: " + requestStartTime);

					// Setup HTTP client and request
					HttpClient client = HttpClient.newHttpClient();
					HttpRequest request = HttpRequest.newBuilder().header("Content-type", "application/json")
							.header("Cookie", getAuthCookie()).uri(URI.create(API_URL)) // Sample API endpoint
							.build();

					// Asynchronous HTTP GET request
					client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
						long requestEndTime = System.currentTimeMillis();
						long requestDuration = requestEndTime - requestStartTime; // Duration for this request

						// Log response status and body
						System.out.println("Request #" + (requestId + 1) + " completed with status code: "
								+ response.statusCode());
						System.out.println("Request #" + (requestId + 1) + " Response Body: " + response.body());
						System.out.println("Request #" + (requestId + 1) + " Duration: " + requestDuration + " ms");
					}).exceptionally(ex -> {
						long requestEndTime = System.currentTimeMillis();
						long requestDuration = requestEndTime - requestStartTime;
						System.out
								.println("Request #" + (requestId + 1) + " failed with exception: " + ex.getMessage());
						System.out.println("Request #" + (requestId + 1) + " Duration: " + requestDuration + " ms");
						return null;
					}).join();
				}, customPool)).collect(Collectors.toList());

		// requests.forEach(CompletableFuture::join);
		CompletableFuture.allOf(requests.toArray(new CompletableFuture[0])).join();

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		customPool.shutdown();
	}
	// To continue

	@Test
	public void runAsynchronousReqPostCall() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/loadPriceLevelData";
		numRequestsPerConfig = 5;
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\loadPriceLeveldata.json";

		long startTime = System.currentTimeMillis();

		// Step 1: Create a custom ForkJoinPool with 50 threads
		ForkJoinPool customPool = new ForkJoinPool(3);

		// Step 2: Create a list of CompletableFutures for asynchronous tasks
		List<CompletableFuture<Void>> requests = IntStream.rangeClosed(1, numRequestsPerConfig)
				.mapToObj(requestId -> CompletableFuture.runAsync(() -> {
					long requestStartTime = System.currentTimeMillis();
					System.out.println("Sending POST request #" + (requestId + 1) + " Start Time: " + requestStartTime);

					// Setup HTTP client and request
					HttpClient client = HttpClient.newHttpClient();

					StringBuilder contentBuilder = new StringBuilder();
					try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE_PATH))) {
						String line;
						while ((line = reader.readLine()) != null) {
							contentBuilder.append(line).append(System.lineSeparator());
						}
					} catch (IOException e) {
						System.out.println("Failed to load JSON data. Aborting test.");
						e.printStackTrace();
						return;
					}
					String jsonBody = contentBuilder.toString();

					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Add your
																											// authentication
																											// cookie if
																											// required
							.POST(HttpRequest.BodyPublishers.ofString(jsonBody)).build();

					// Asynchronous HTTP POST request
					client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
						long requestEndTime = System.currentTimeMillis();
						long requestDuration = requestEndTime - requestStartTime;

						// Log response status and body
						System.out.println("Request #" + (requestId + 1) + " completed with status code: "
								+ response.statusCode());
						System.out.println("Request #" + (requestId + 1) + " Response Body: " + response.body());
						System.out.println("Request #" + (requestId + 1) + " Duration: " + requestDuration + " ms");
					}).exceptionally(ex -> {
						long requestEndTime = System.currentTimeMillis();
						long requestDuration = requestEndTime - requestStartTime;
						System.out
								.println("Request #" + (requestId + 1) + " failed with exception: " + ex.getMessage());
						System.out.println("Request #" + (requestId + 1) + " Duration: " + requestDuration + " ms");
						return null;
					}).join();
				}, customPool)).collect(Collectors.toList());

		// Wait for all requests to complete
		CompletableFuture.allOf(requests.toArray(new CompletableFuture[0])).join();

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		customPool.shutdown();
	}

	@Test
	public void closeableHTTPClientasyncRequest() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info";

		numRequestsPerConfig = 100;

		// Correct RequestConfig setup for HttpClient 5
		RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(5000, TimeUnit.MILLISECONDS)
				.setResponseTimeout(5000, TimeUnit.MILLISECONDS).build();

		// Create and start the async HTTP client using HttpAsyncClients (client5)
		CloseableHttpAsyncClient asyncClient = HttpAsyncClients.custom().setDefaultRequestConfig(requestConfig).build();

		asyncClient.start();

		long startTime = System.currentTimeMillis();

		// Create a latch to wait for all requests to complete
		CountDownLatch latch = new CountDownLatch(numRequestsPerConfig);

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			long requestStartTime = System.currentTimeMillis();
			System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

			// Create a SimpleHttpRequest
			SimpleHttpRequest request = SimpleHttpRequest.create(Method.GET, URI.create(API_URL));

			request.addHeader("Content-Type", "application/json");
			request.addHeader("Cookie", getAuthCookie());
			asyncClient.execute(request, new FutureCallback<SimpleHttpResponse>() {
				@Override
				public void completed(SimpleHttpResponse response) {
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request completed at: " + requestEndTime);
					System.out.println("Request duration: " + (requestEndTime - requestStartTime) + " ms");
					if (response != null) {
						String responseBody = response.getBodyText();
						System.out.println("Request completed with status code: " + response.getCode());
						System.out.println("Response Body: " + responseBody);
					}
					latch.countDown();
				}

				@Override
				public void failed(Exception ex) {
					System.out.println("Request failed with exception: " + ex.getMessage());
					latch.countDown();
				}

				@Override
				public void cancelled() {
					System.out.println("Request was cancelled.");
					latch.countDown();
				}
			});
		}

		// Wait for all requests to finish
		try {
			latch.await();
		} catch (InterruptedException e) {
			System.out.println("Waiting for requests to finish was interrupted.");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		// Close the client after all requests are processed
		try {
			asyncClient.close();
		} catch (IOException e) {
			System.out.println("Failed to close HTTP client: " + e.getMessage());
		}
	}

	// async code For Performance data.
	@Test
	public void closeableHTTPClientasyncPostRequest() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/markupDown/loadPriceLevelData";
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\saveReqData.json";

		numRequestsPerConfig = 100;

		// Correct RequestConfig setup for HttpClient 5
		RequestConfig requestConfig = RequestConfig.custom().setConnectionRequestTimeout(5000, TimeUnit.MILLISECONDS)
				.setResponseTimeout(5000, TimeUnit.MILLISECONDS).build();

		// Create and start the async HTTP client using HttpAsyncClients (client5)
		CloseableHttpAsyncClient asyncClient = HttpAsyncClients.custom().setDefaultRequestConfig(requestConfig).build();

		asyncClient.start();

		long startTime = System.currentTimeMillis();

		// Create a latch to wait for all requests to complete
		CountDownLatch latch = new CountDownLatch(numRequestsPerConfig);

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			long requestStartTime = System.currentTimeMillis();
			System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

			// Create a SimpleHttpRequest for POST
			SimpleHttpRequest request = SimpleHttpRequest.create(Method.POST, URI.create(API_URL));

			// Add headers for POST request
			request.addHeader("Content-Type", "application/json");
			request.addHeader("Cookie", getAuthCookie());
			String content = null;
			try (FileInputStream fis = new FileInputStream(CSV_FILE_PATH);
					ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

				byte[] buffer = new byte[1024];
				int length;
				while ((length = fis.read(buffer)) != -1) {
					baos.write(buffer, 0, length);
				}

				content = baos.toString("UTF-8");
				System.out.println(content);
			} catch (IOException e) {
				e.printStackTrace();
			}

			request.setBody(content, ContentType.APPLICATION_JSON);

			// Execute the request asynchronously
			asyncClient.execute(request, new FutureCallback<SimpleHttpResponse>() {
				@Override
				public void completed(SimpleHttpResponse response) {
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request " + requestNumber + " completed at: " + requestEndTime);
					System.out.println(
							"Request " + requestNumber + " duration: " + (requestEndTime - requestStartTime) + " ms");
					if (response != null) {
						String responseBody = response.getBodyText();
						System.out.println(
								"Request " + requestNumber + " completed with status code: " + response.getCode());
						System.out.println("Request " + requestNumber + " Response Body: " + responseBody);
					}
					latch.countDown();
				}

				@Override
				public void failed(Exception ex) {
					System.out.println("Request " + requestNumber + " failed with exception: " + ex.getMessage());
					latch.countDown();
				}

				@Override
				public void cancelled() {
					System.out.println("Request " + requestNumber + " was cancelled.");
					latch.countDown();
				}
			});
		}

		// Wait for all requests to finish
		try {
			latch.await();
		} catch (InterruptedException e) {
			System.out.println("Waiting for requests to finish was interrupted.");
		}

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

		// Close the client after all requests are processed
		try {
			asyncClient.close();
		} catch (IOException e) {
			System.out.println("Failed to close HTTP client: " + e.getMessage());
		}
	}

	@Test
	public void SystemResourceMonitor() {

		SystemInfo systemInfo = new SystemInfo();

		// Get CPU and memory information
		CentralProcessor processor = systemInfo.getHardware().getProcessor();
		GlobalMemory memory = systemInfo.getHardware().getMemory();

		// Get system CPU load (OSHI provides per-core and overall load averages)
		double systemCpuLoad = processor.getSystemCpuLoad(0) * 100; // No argument needed
		System.out.printf("System CPU Load: %.2f%%%n", systemCpuLoad);

		// Get total and available physical memory
		long totalMemory = memory.getTotal();
		long availableMemory = memory.getAvailable();
		long usedMemory = totalMemory - availableMemory;

		System.out.printf("Total Physical Memory: %.2f MB%n", totalMemory / (1024.0 * 1024.0));
		System.out.printf("Used Physical Memory: %.2f MB%n", usedMemory / (1024.0 * 1024.0));
		System.out.printf("Free Physical Memory: %.2f MB%n", availableMemory / (1024.0 * 1024.0));

	}

	@Test
	public void testApiPerformance() throws InterruptedException {
		// Number of concurrent users to simulate
		CONCURRENCY_LEVEL = 10;

		// Number of requests each user will make
		numRequestsPerConfig = 100;

		//
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/supplier-price-master/save";

		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\supplierpricemasterreqbody.json";

		String jsonBody;
		try {
			jsonBody = loadJsonFromFile(CSV_FILE_PATH);
		} catch (IOException e) {
			System.out.println("Failed to load JSON data. Aborting test.");
			e.printStackTrace();
			return;
		}

		totalCompletedRequests.set(0);
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		;

		CountDownLatch startLatch = new CountDownLatch(1); // To release all threads at once
		CountDownLatch finishLatch = new CountDownLatch(CONCURRENCY_LEVEL * numRequestsPerConfig); //

		long startTime = System.currentTimeMillis();

		// Submit tasks to the thread pool
		for (int i = 0; i < CONCURRENCY_LEVEL; i++) {
			final int userId = i;
			executor.submit(() -> {
				try {
					startLatch.await(); // Wait for the start signal
					for (int j = 1; j <= numRequestsPerConfig; j++) {
						simulatePostRequest(userId, j, API_URL, totalCompletedRequests, jsonBody);
						Thread.sleep(5000);
					}
				} catch (InterruptedException e) {
					e.printStackTrace();
				} finally {
					finishLatch.countDown(); // Signal task completion
				}
			});
		}

		// Start all threads at the same time
		startLatch.countDown();

		// Wait for all threads to finish
		finishLatch.await();

		long endTime = System.currentTimeMillis();

		// Shutdown the thread pool
		executor.shutdown();

		// Calculate and print performance metrics
		long totalTime = endTime - startTime;
		System.out.println("Total time taken: " + totalTime + " ms");
		System.out.println("Total completed requests: " + totalCompletedRequests.get());
		System.out.println("Throughput: " + (totalCompletedRequests.get() / (totalTime / 1000.0)) + " requests/second");
	}

	private void simulatePostRequest(int userId, int requestId, String apiUrl, AtomicInteger counter, String jsonBody) {
		try {
			// Create the URL object
			URL url = new URL(apiUrl);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();

			// Set the request method to POST
			connection.setRequestMethod("POST");
			connection.setConnectTimeout(5000); // 5 seconds
			connection.setReadTimeout(30000); // 30 seconds
			connection.setRequestProperty("Content-Type", "application/json;");
			connection.setRequestProperty("Accept", "application/json");
			connection.addRequestProperty("Cookie", getAuthCookie());

			connection.setDoOutput(true);

			// Write the payload to the request body
			try (OutputStream os = connection.getOutputStream()) {
				byte[] input = jsonBody.getBytes("utf-8");
				os.write(input, 0, input.length);
			}

			// Send the request and get the response code
			int responseCode = connection.getResponseCode();
			System.out.println("The status code is :" + responseCode);

			InputStream responseStream = (responseCode >= 200 && responseCode < 400) ? connection.getInputStream()
					: connection.getErrorStream();

			StringBuilder responseBody = new StringBuilder();
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(responseStream))) {
				String line;
				while ((line = reader.readLine()) != null) {
					responseBody.append(line);
				}
			}

			System.out.printf("User %d - Request %d - Status: %d%nResponse:\n%s%n\n", userId, requestId, responseCode,
					responseBody);

			totalCompletedRequests.incrementAndGet();

			// Close the connection
			connection.disconnect();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String loadJsonFromFile(String filePath) throws IOException {
		StringBuilder contentBuilder = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			while ((line = reader.readLine()) != null) {
				contentBuilder.append(line).append(System.lineSeparator());
			}
		}
		return contentBuilder.toString().trim();
	}

	@Test
	public void runPerformanceTest() throws InterruptedException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\csitemsloaddata.json";
		totalCompletedRequests.set(0);
		failedRequests.set(0);
		CONCURRENCY_LEVEL = 2;
		numRequestsPerConfig = 10;

		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(CONCURRENCY_LEVEL * numRequestsPerConfig);

		String jsonBody;
		try {
			jsonBody = loadJsonFromFile(CSV_FILE_PATH);
		} catch (IOException e) {
			System.out.println("Failed to load JSON data. Aborting test.");
			e.printStackTrace();
			return;
		}

		System.out.println("Starting performance test...");
		System.out.println("Threads: " + CONCURRENCY_LEVEL);
		System.out.println("Requests per thread: " + numRequestsPerConfig);
		System.out.println("Expected total: " + (CONCURRENCY_LEVEL * numRequestsPerConfig));
		System.out.println("----------------------------------------");

		long startTime = System.currentTimeMillis();

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			final int userId = i;
			executor.submit(() -> {
				for (int j = 1; j <= numRequestsPerConfig; j++) {
					simulatePostRequest(userId, j, jsonBody);
					latch.countDown();
				}
			});
		}

		latch.await();
		executor.shutdown();

		long totalTime = System.currentTimeMillis() - startTime;
		double throughput = (totalCompletedRequests.get() / (totalTime / 1000.0));

		System.out.println("\n---------- Performance Summary ----------");
		System.out.println("Total time: " + totalTime + " ms");
		System.out.println("Completed requests: " + totalCompletedRequests.get());
		System.out.println("Failed requests: " + failedRequests.get());
		System.out.printf("Throughput: %.2f requests/second%n", throughput);
		System.out.println("-----------------------------------------");
	}

	private void simulatePostRequest(int userId, int requestId, String json) {
		HttpURLConnection connection = null;
		try {
			URL url = new URL(API_URL);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Accept", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
			connection.setDoOutput(true);
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);

			try (DataOutputStream os = new DataOutputStream(connection.getOutputStream())) {
				os.writeBytes(json);
				os.flush();
			}

			int statusCode = connection.getResponseCode();
			StringBuilder responseBody = new StringBuilder();
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				while ((line = reader.readLine()) != null) {
					responseBody.append(line);
				}
			}

			System.out.printf("User %d - Request %d - Status: %d%nResponse:\n%s%n\n", userId, requestId, statusCode,
					responseBody);

			totalCompletedRequests.incrementAndGet();

		} catch (Exception e) {
			failedRequests.incrementAndGet();
			System.err.printf("User %d - Request %d - Failed: %s%n", userId, requestId, e.getMessage());
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	@Test
	public void executeGetLoadTestForPrallel() {
		numRequestsPerConfig = 1000;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/detail/1/56";

		// Create a fixed thread pool with a specific number of threads
		CONCURRENCY_LEVEL = 10; // Set the number of threads in the pool
		ExecutorService executorService = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();
		long startTime = System.currentTimeMillis(); // Start time for total execution

		// Loop to create and send multiple GET requests
		for (int i = 0; i < numRequestsPerConfig; i++) {
			final int requestId = i + 1;

			// Asynchronous task that runs when the loop executes
			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time for each request

				// Create GET request
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Cookie", getAuthCookie()).GET().build();

				// Send asynchronous request and handle response
				client.sendAsync(request, HttpResponse.BodyHandlers.ofString()).thenAccept(response -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.out.println("Request " + requestId + " - Response code: " + response.statusCode()
							+ ", Time taken for this request: " + requestDuration + " ms");
				}).exceptionally(ex -> {
					long requestEndTime = System.currentTimeMillis(); // End time for each request
					long requestDuration = requestEndTime - requestStartTime; // Duration in milliseconds
					System.err.println("Request " + requestId + " - Request failed after " + requestDuration + " ms: "
							+ ex.getMessage());
					return null; // Return null to indicate the exception handling is complete
				});
			}, executorService); // Pass the ExecutorService to runAsync

			futures.add(future);

			try {
				Thread.sleep(10); // Optional: 10 milliseconds delay to throttle requests
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		// Wait for all requests to complete
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.join(); // Wait for all tasks to complete

		long endTime = System.currentTimeMillis(); // End time for total execution
		long totalDuration = endTime - startTime; // Total duration in milliseconds
		long totalDurationInSeconds = totalDuration / 1000; // Convert to seconds
		long millisecondsRemaining = totalDuration % 1000; // Remaining milliseconds

		System.out.println("All requests completed in: " + totalDurationInSeconds + " seconds and "
				+ millisecondsRemaining + " milliseconds");
		System.out.println("All requests completed in: " + totalDuration + " ms");
		System.out.println("All requests completed.");

		// Shutdown the executor service to release resources
		executorService.shutdown();

	}

	@Test
	public void forkedJoinThreadPoolLoadTest1()
			throws InterruptedException, ExecutionException, TimeoutException, java.util.concurrent.ExecutionException {
		numRequestsPerConfig = 100;
		CONCURRENCY_LEVEL = 50;
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Create ExecutorService with a fixed thread pool (instead of ForkJoinPool)
		ExecutorService executorService = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Atomic counters for success and failure counts
		AtomicInteger successCount = new AtomicInteger(0);
		AtomicInteger failureCount = new AtomicInteger(0);

		// Create a list of tasks for each request
		List<Callable<Void>> tasks = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;
			tasks.add(() -> {
				HttpRequest request = HttpRequest.newBuilder()
						.uri(URI.create("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/csa-info"))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Replace with
																										// actual auth
																										// logic
						.timeout(Duration.ofSeconds(10)).GET().build();

				long requestStartTime = System.currentTimeMillis();

				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();

					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.println("Request " + requestNumber + " Success - Time: "
								+ (requestEndTime - requestStartTime) + " ms");
						System.out.println("Response Body: " + response.body());
					} else {
						failureCount.incrementAndGet();
						System.err.println("Request " + requestNumber + " Failed - Status: " + response.statusCode());
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					failureCount.incrementAndGet();
					System.err.println("Request " + requestNumber + " failed: " + e.getMessage());
				}
				return null;
			});
		}

		// Execute tasks in parallel using ExecutorService
		List<Future<Void>> futures = executorService.invokeAll(tasks);

		// Handle task results and timeouts
		List<Callable<Void>> incompleteTasks = new ArrayList<>();
		for (int i = 0; i < futures.size(); i++) {
			try {
				// Set a timeout for task completion
				futures.get(i).get(30, TimeUnit.SECONDS);
			} catch (TimeoutException e) {
				System.err.println("Task " + (i + 1) + " timed out");
				incompleteTasks.add(tasks.get(i)); // Track incomplete tasks
			} catch (ExecutionException e) {
				System.err.println("Execution exception for Task " + (i + 1) + ": " + e.getCause().getMessage());
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Task " + (i + 1) + " was interrupted");
			}
		}

		// Retry incomplete tasks, if any
		if (!incompleteTasks.isEmpty()) {
			System.out.println("Retrying incomplete tasks...");
			List<Future<Void>> retryFutures = executorService.invokeAll(incompleteTasks);
			for (Future<Void> retryFuture : retryFutures) {
				retryFuture.get(30, TimeUnit.SECONDS); // Retry with timeout handling
			}
		}

		// Calculate total execution time and print results
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;

		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failureCount.get());

		// Shutdown executor service
		executorService.shutdown();
	}

	@Test
	public void ScheduledExecutorServiceTest() throws InterruptedException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/defaultApplicableOnline"; // Replace
																											// with
																											// your
																											// API
																											// endpoint
		numRequestsPerConfig = 100; // Total number of requests
		CONCURRENCY_LEVEL = 10; // Number of threads in the thread pool

		// Create the HTTP client
		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		// Track the start time
		long startTime = System.currentTimeMillis();

		// Create a ScheduledExecutorService for periodic task execution
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(CONCURRENCY_LEVEL);

		// Atomic counters for completed and failed requests

		// Schedule tasks to execute at fixed intervals
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNumber = i;

			scheduler.schedule(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.printf("Request %d Start - Time: %d ms%n", requestNumber, requestStartTime);

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Add
																										// authentication
																										// cookie
						.timeout(Duration.ofSeconds(10)).GET().build();

				try {
					// Send the request and handle the response
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					long requestDuration = requestEndTime - requestStartTime;

					if (response.statusCode() == 200) {
						successCount.incrementAndGet();
						System.out.printf("Request %d Success - Duration: %d ms%n", requestNumber, requestDuration);
						System.out.println("Response Body: " + response.body());
					} else {
						failedRequests.incrementAndGet();
						System.err.printf("Request %d Failed - Status: %d - Duration: %d ms%n", requestNumber,
								response.statusCode(), requestDuration);
						System.out.println("Response Body: " + response.body());
					}
				} catch (Exception e) {
					long requestEndTime = System.currentTimeMillis();
					long requestDuration = requestEndTime - requestStartTime;
					failedRequests.incrementAndGet();
					System.err.printf("Request %d failed: %s - Duration: %d ms%n", requestNumber, e.getMessage(),
							requestDuration);
				}
			}, i * 10, TimeUnit.MILLISECONDS); // Stagger requests by 10 milliseconds each
		}

		// Await termination and shutdown scheduler
		scheduler.shutdown();
		if (!scheduler.awaitTermination(1, TimeUnit.MINUTES)) { // Adjust timeout based on your request volume
			System.err.println("Scheduler did not terminate within the specified time.");
		}

		// Calculate and print the total duration
		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.printf("All requests completed in: %d seconds and %d milliseconds%n", totalDuration / 1000,
				totalDuration % 1000);
		System.out.println("Success count: " + successCount.get());
		System.out.println("Failure count: " + failedRequests.get());
	}

	@Test
	public void asyncSupplyReqLoadTest1() throws java.util.concurrent.ExecutionException, InterruptedException {

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Replace
																								// with your
																								// API
																								// endpoint
		numRequestsPerConfig = 3; // Total number of requests

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();

		long startTime = System.currentTimeMillis();

		// Create a list to hold CompletableFuture instances and task details
		List<CompletableFuture<String>> futures = new ArrayList<>();

		// Schedule requests asynchronously
		IntStream.rangeClosed(1, numRequestsPerConfig).forEach(requestNumber -> {
			CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
				long requestStartTime = System.currentTimeMillis();
				System.out.println("Request " + requestNumber + " Start - Time: " + requestStartTime);

				// Construct the request payload
				JSONObject requestPayload = new JSONObject();
				requestPayload.put("productType", "1");
				requestPayload.put("type", "S");
				requestPayload.put("base", "0");
				requestPayload.put("groupCode", "");
				requestPayload.put("bulkType", "");
				requestPayload.put("bulkCode", "");
				requestPayload.put("bulkSp", "");
				requestPayload.put("spBasedOn", "1");
				requestPayload.put("applyFor", "2");
				requestPayload.put("refOutlet", "");
				requestPayload.put("refArea", "13");
				requestPayload.put("catCode", "");
				requestPayload.put("catValueCode", "");
				requestPayload.put("itemCode", "991803");
				requestPayload.put("isChildItems", "false");
				requestPayload.put("hstock", "false");
				requestPayload.put("catName", "");

				// Print the request payload
				System.out.println("Generated JSON Request for Request " + requestNumber + ":");
				System.out.println(requestPayload.toString(4));

				// Convert the constructed JSON object to a string
				String requestBody = requestPayload.toString(4); // Pretty print

				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Content-Type", "application/json").header("Cookie", getAuthCookie()) // Replace with
																										// actual cookie
																										// or
																										// authentication
																										// logic
						.timeout(Duration.ofSeconds(10)).POST(HttpRequest.BodyPublishers.ofString(requestBody)).build();

				String taskDetails = "";
				try {
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long requestEndTime = System.currentTimeMillis();
					System.out.println("Request " + requestNumber + " End - Time: " + requestEndTime);
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");

					// Log the results
					if (response.statusCode() == 200) {
						taskDetails = "Request " + requestNumber + " Success - Response Body: " + response.body();
					} else {
						taskDetails = "Request " + requestNumber + " Failed - Status: " + response.statusCode()
								+ " - Response Body: " + response.body();
					}
				} catch (IOException | InterruptedException e) {
					long requestEndTime = System.currentTimeMillis();
					taskDetails = "Request " + requestNumber + " failed: " + e.getMessage();
					System.out.println(
							"Request " + requestNumber + " Duration: " + (requestEndTime - requestStartTime) + " ms");
				}
				return taskDetails;
			});
			futures.add(future);
		});

		// Wait for all requests to complete and gather results
		CompletableFuture<Void> allOf = CompletableFuture.allOf(futures.toArray(new CompletableFuture[0]));
		allOf.get(); // Waits for all futures to complete

		// After all requests complete, print the task details
		futures.forEach(future -> {
			try {
				String taskDetail = future.get(); // Get the result of each request
				System.out.println(taskDetail); // Print the task details (success/failure information)
			} catch (InterruptedException | ExecutionException e) {
				e.printStackTrace();
			} catch (java.util.concurrent.ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});

		long totalEndTime = System.currentTimeMillis();
		long totalDuration = totalEndTime - startTime;
		System.out.println("All requests completed in: " + (totalDuration / 1000) + " seconds and "
				+ (totalDuration % 1000) + " milliseconds");

	}

	@Test
	public void loadTestUsingGeneratedPayload()

			throws InterruptedException, ExecutionException, java.util.concurrent.ExecutionException {

		numRequestsPerConfig = 9;
		String payload = generatePayload();
		CONCURRENCY_LEVEL = 5;
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		List<Future<Long>> futures = new ArrayList<>();
		Thread deadlockMonitor = new Thread(this::monitorForDeadlock);
		deadlockMonitor.start();

		synchronized (lock) {
			if (deadlockDetected) {
				System.out.println("Deadlock condition detected before task submission!");
				shutdownExecutorService();
				return;
			}
		}

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			synchronized (lock) {
				if (deadlockDetected) {
					System.err.println("Deadlock detected! No further tasks will be submitted.");
					break;
				}
			}
			Callable<Long> task = new ApiRequestTaskTestImplement(payload);
			futures.add(executor.submit(task));
		}

		synchronized (lock) {
			if (deadlockDetected) {
				System.out.println("Deadlock condition detected after task submission!");
				shutdownExecutorService();
				return;
			}
		}

		List<Long> responseTimes = new ArrayList<>();
		for (int i = 0; i < futures.size(); i++) {
			synchronized (lock) {
				if (deadlockDetected) {
					System.err.println("Deadlock detected! Exiting early from task execution.");
					break;
				}
			}
			Long responseTime = futures.get(i).get();
			responseTimes.add(responseTime);
			System.out.println("Request #" + (i + 1) + " completed in " + responseTime + " ms");
		}

		long totalDuration = responseTimes.stream().mapToLong(Long::longValue).sum();
		double averageTime = responseTimes.stream().mapToLong(Long::longValue).average().orElse(0.0);

		System.out.println("\nTotal time for " + futures.size() + " requests: " + totalDuration + " ms");
		System.out.println("Average response time per request: " + averageTime + " ms");

		shutdownExecutorService();
		deadlockMonitor.interrupt();
	}

	private String generatePayload() {

		ObjectMapper mapper = new ObjectMapper();
		ObjectNode payload = mapper.createObjectNode();

		// Add static fields
		payload.put("buttonCaption", "Save and Send");
		payload.put("targetOutletId", 101);
		payload.put("shipToOutletId", 101);
		payload.put("locationId", "1");
		payload.put("expiryDate", "2573-02-21");
		payload.put("poDate", "23/07/2025");
		payload.put("deliveryDate", "2299-05-08");
		payload.put("supplierId", "1N60000011");
		payload.put("poRemarks", "Testing-123");
		payload.put("poType", "All");
		payload.put("categoryId", 0);
		payload.put("freightCharge", 0);
		payload.put("cashDiscPerc", 0);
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
		payload.put("poAmount", 120);

		// Add itemDetails array with one item (you can add more if needed)
		ArrayNode itemDetailsArray = payload.putArray("itemDetails");

		ObjectNode item = mapper.createObjectNode();
		item.put("cp_id", 0);
		item.put("itemCode", 51);
		item.put("costPrice", 10);
		item.put("uomQty", 12);
		item.put("uomType", "Unit");
		item.put("convFactor", 1);
		item.put("purchaseDiscPerc", 0);
		item.put("purchaseDiscAmount", 0);
		item.put("sellingPrice", 198);
		item.put("mrp", 200);
		item.put("freeQty", 0);
		item.put("tax", 0);
		item.put("taxAmount", 0);
		item.put("amount", 120);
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
		item.put("orderQty", 12);
		item.put("cashDiscAmount", 0);
		item.put("margin", 0);
		item.put("netOrderRate", 120);
		item.put("gstTaxCode", 0);
		itemDetailsArray.add(item);

		payload.putArray("storeAllocation");

		try {
			return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (JsonProcessingException e) {
			throw new RuntimeException("Error generating payload", e);
		}

	}

	class ApiRequestTaskTestImplement implements Callable<Long> {
		private final String requestPayload;

		public ApiRequestTaskTestImplement(String requestPayload) {
			this.requestPayload = requestPayload;
		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();
			try {
				API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO";
				URL url = new URL(API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				connection.addRequestProperty("Cookie", getAuthCookie());
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestMethod("POST");
				connection.setDoOutput(true);

				try (OutputStream os = connection.getOutputStream()) {
					byte[] input = requestPayload.getBytes("utf-8");
					os.write(input, 0, input.length);
				}

				int responseCode = connection.getResponseCode();
				InputStream stream = responseCode >= 200 && responseCode < 400 ? connection.getInputStream()
						: connection.getErrorStream();

				StringBuilder response = new StringBuilder();
				try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
					String line;
					while ((line = reader.readLine()) != null) {
						response.append(line);
					}
				}

				System.out.println("Response Code: " + responseCode);
				System.out.println("Response: " + response.toString());

			} catch (Exception e) {
				e.printStackTrace();
			}

			return System.currentTimeMillis() - startTime;
		}
	}

	@Test
	public void phaserTestExec() {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;

		// Create a Phaser with NUM_THREADS participants for synchronization after each
		// GET request
		Phaser phaser = new Phaser(CONCURRENCY_LEVEL);

		// Create a CountDownLatch for synchronizing the main thread with the worker
		// threads
		CountDownLatch latch = new CountDownLatch(CONCURRENCY_LEVEL);

		// Record the start time
		long startTime = System.currentTimeMillis();

		// Start NUM_THREADS threads
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			new Thread(new Worker(phaser, latch)).start();
		}

		try {
			// Main thread waits until all worker threads finish their tasks
			latch.await();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Main thread interrupted: " + e.getMessage());

		}

		// Record the end time after all threads are done
		long endTime = System.currentTimeMillis();

		// Calculate and print the total execution time
		long duration = endTime - startTime;
		System.out.println("Total execution time for " + CONCURRENCY_LEVEL + " threads and " + numRequestsPerConfig
				+ " iterations: " + duration + " ms");
	}

	class Worker implements Runnable {
		private final Phaser phaser;
		private final CountDownLatch latch;
		private final HttpClient client;

		public Worker(Phaser phaser, CountDownLatch latch) {
			this.phaser = phaser;
			this.latch = latch;
			this.client = HttpClient.newHttpClient(); // Initialize HttpClient
		}

		@Override
		public void run() {
			// Perform NUM_ITERATIONS iterations (GET requests)
			for (int i = 1; i <= numRequestsPerConfig; i++) {
				// Perform a GET request
				makeGetRequest();

				// After each iteration, synchronize all threads with Phaser
				phaser.arriveAndAwaitAdvance();

			}

			phaser.arriveAndDeregister();
			latch.countDown();

			// Decrement the latch to signal that this thread is done
			// latch.countDown();
		}

		private void makeGetRequest() {
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/outlet-specific?offerId=0&process=outletspecific";
			try {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
						.header("Cookie", getAuthCookie()).GET().build();

				// Send GET request and get the response
				HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

				// Print status code and response length (for monitoring)
				System.out.println("Response Code: " + response.statusCode() + ", Response Length: "
						+ response.body().length() + ", Response content: " + response.body());
			} catch (Exception e) {
				System.err.println("Error during GET request: " + e.getMessage());
			}
		}
	}

	@Test
	public void testPerformanceWithPostRequest() throws InterruptedException {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		// Create a Phaser for synchronization after each POST request
		Phaser phaser = new Phaser(CONCURRENCY_LEVEL);

		// Create a CountDownLatch for the main thread to wait until all worker threads
		// finish
		CountDownLatch latch = new CountDownLatch(CONCURRENCY_LEVEL);

		// Record the start time
		long startTime = System.currentTimeMillis();

		// Start NUM_THREADS threads
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			new Thread(new Worker(phaser, latch)).start();
		}

		// Main thread waits until all worker threads are done
		latch.await();

		// Record the end time after all threads are done
		long endTime = System.currentTimeMillis();

		// Calculate and print the total execution time
		long duration = endTime - startTime;
		System.out.println("Total execution time for " + CONCURRENCY_LEVEL + " threads and " + numRequestsPerConfig
				+ " iterations: " + duration + " ms");
	}

	class Worker1 implements Runnable {
		private final Phaser phaser;
		private final CountDownLatch latch;
		private final HttpClient client;
		private final ObjectMapper objectMapper;

		public Worker1(Phaser phaser, CountDownLatch latch) {
			this.phaser = phaser;
			this.latch = latch;
			this.client = HttpClient.newHttpClient();
			this.objectMapper = new ObjectMapper(); // Jackson ObjectMapper for JSON serialization
		}

		@Override
		public void run() {
			// Perform NUM_ITERATIONS iterations (POST requests)
			for (int i = 1; i <= numRequestsPerConfig; i++) {
				try {
					// Construct the request body using ConcurrentHashMap
					ConcurrentHashMap<String, String> bodyMap = new ConcurrentHashMap<>();
					bodyMap.put("productType", "1");
					bodyMap.put("type", "S");
					bodyMap.put("base", "0");
					bodyMap.put("groupCode", "");
					bodyMap.put("bulkType", "");
					bodyMap.put("spBasedOn", "0");
					bodyMap.put("applyFor", "0");
					bodyMap.put("refOutlet", "");
					bodyMap.put("refArea", "");
					bodyMap.put("catCode", "");
					bodyMap.put("catValueCode", "");
					bodyMap.put("itemCode", "991803");
					bodyMap.put("isChildItems", "true");
					bodyMap.put("hstock", "true");
					bodyMap.put("catName", "");

					// Convert the map to a JSON string
					String requestBody = objectMapper.writeValueAsString(bodyMap);

					// Perform the POST request
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json") // Set Content-Type to application/json
							.header("Cookie", getAuthCookie()).POST(HttpRequest.BodyPublishers.ofString(requestBody)) // Send
																														// the
																														// request
																														// body
							.build();

					// Send the POST request and get the response
					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

					// Print status code and response length (for monitoring)
					System.out.println("Response Code: " + response.statusCode() + ", Response Length: "
							+ response.body().length());
				} catch (Exception e) {
					System.err.println("Error during POST request: " + e.getMessage());
				}

				// After each iteration, synchronize all threads
				phaser.arriveAndAwaitAdvance();
			}

			// Notify the Phaser that this worker is done
			phaser.arriveAndDeregister();

			// Decrement the latch to signal that this thread is done
			latch.countDown();
		}
	}

	@Test
	public void testPerformanceWithPostRequest1() throws InterruptedException {
		CONCURRENCY_LEVEL = 2;
		numRequestsPerConfig = 10;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		Phaser phaser = new Phaser(CONCURRENCY_LEVEL);

		CountDownLatch latch = new CountDownLatch(CONCURRENCY_LEVEL);

		ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

		for (int i = 1; i <= CONCURRENCY_LEVEL * numRequestsPerConfig; i++) { // 20req For Example.
			try {

				ConcurrentHashMap<String, String> bodyMap = new ConcurrentHashMap<>();
				bodyMap.put("productType", "1");
				bodyMap.put("type", "S");
				bodyMap.put("base", "0");
				bodyMap.put("groupCode", "");
				bodyMap.put("bulkType", "");
				bodyMap.put("spBasedOn", "0");
				bodyMap.put("applyFor", "0");
				bodyMap.put("refOutlet", "");
				bodyMap.put("refArea", "");
				bodyMap.put("catCode", "");
				bodyMap.put("catValueCode", "");
				bodyMap.put("itemCode", "991803");
				bodyMap.put("isChildItems", "true");
				bodyMap.put("hstock", "true");
				bodyMap.put("catName", "");

				// Convert the map to a JSON string and add it to the queue
				String requestBody = new ObjectMapper().writeValueAsString(bodyMap);
				requestQueue.offer(requestBody);
			} catch (Exception e) {
				System.err.println("Error constructing request body: " + e.getMessage());
			}
		}

		// Record the start time
		long startTime = System.currentTimeMillis();

		// Start NUM_THREADS threads
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			new Thread(new Worker2(phaser, latch, requestQueue)).start();
		}

		// Main thread waits until all worker threads are done
		latch.await();

		// Record the end time after all threads are done
		long endTime = System.currentTimeMillis();

		// Calculate and print the total execution time
		long duration = endTime - startTime;
		System.out.println("Total execution time for " + CONCURRENCY_LEVEL + " threads and " + numRequestsPerConfig
				+ " iterations: " + duration + " ms");
	}

	class Worker2 implements Runnable {
		private final Phaser phaser;
		private final CountDownLatch latch;
		private final HttpClient client;
		private final ConcurrentLinkedQueue<String> requestQueue;

		public Worker2(Phaser phaser, CountDownLatch latch, ConcurrentLinkedQueue<String> requestQueue) {
			this.phaser = phaser;
			this.latch = latch;
			this.client = HttpClient.newHttpClient();
			this.requestQueue = requestQueue;
		}

		@Override
		public void run() {
			// Perform NUM_ITERATIONS iterations (POST requests)
			for (int i = 1; i <= numRequestsPerConfig; i++) {
				try {
					// Get the request body from the queue
					String requestBody = requestQueue.poll(); // Retrieve and remove the head of the queue

					if (requestBody != null) {
						// Perform the POST request
						HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
								.header("Content-Type", "application/json") // Set Content-Type to application/json
								.header("Cookie", getAuthCookie())
								.POST(HttpRequest.BodyPublishers.ofString(requestBody)) // Send the request body
								.build();

						// Send the POST request and get the response
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

						// Print status code and response length (for monitoring)
						System.out.println("Response Code: " + response.statusCode() + ", Response Length: "
								+ response.body().length() + ", Response content: " + response.body());
					} else {
						System.err.println("No request body available in the queue.");
					}
				} catch (Exception e) {
					System.err.println("Error during POST request: " + e.getMessage());
				}

				// After each iteration, synchronize all threads
				phaser.arriveAndAwaitAdvance();
			}

			// Notify the Phaser that this worker is done
			phaser.arriveAndDeregister();

			// Decrement the latch to signal that this thread is done
			latch.countDown();
		}

	}

	@Test
	public void testPerformanceWithPostRequest3() throws InterruptedException {

		CONCURRENCY_LEVEL = 10;
		numRequestsPerConfig = 2000;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		// Create a Phaser for synchronization after each POST request
		Phaser phaser = new Phaser(CONCURRENCY_LEVEL);

		// Create a CountDownLatch for the main thread to wait until all worker threads
		// finish
		CountDownLatch latch = new CountDownLatch(CONCURRENCY_LEVEL);

		// Create a ConcurrentLinkedDeque to store the request bodies
		ConcurrentLinkedDeque<String> requestDeque = new ConcurrentLinkedDeque<>();

		// Prepare the request data (add NUM_ITERATIONS number of requests to the deque)
		for (int i = 1; i <= CONCURRENCY_LEVEL * numRequestsPerConfig; i++) {
			try {
				// Construct the request body using ConcurrentHashMap
				ConcurrentHashMap<String, String> bodyMap = new ConcurrentHashMap<>();
				bodyMap.put("productType", "1");
				bodyMap.put("type", "S");
				bodyMap.put("base", "0");
				bodyMap.put("groupCode", "");
				bodyMap.put("bulkType", "");
				bodyMap.put("spBasedOn", "0");
				bodyMap.put("applyFor", "0");
				bodyMap.put("refOutlet", "");
				bodyMap.put("refArea", "");
				bodyMap.put("catCode", "");
				bodyMap.put("catValueCode", "");
				bodyMap.put("itemCode", "991803");
				bodyMap.put("isChildItems", "true");
				bodyMap.put("hstock", "true");
				bodyMap.put("catName", "");

				// Convert the map to a JSON string and add it to the deque
				String requestBody = new ObjectMapper().writeValueAsString(bodyMap);
				requestDeque.offer(requestBody); // Offer adds the item to the tail of the deque
			} catch (Exception e) {
				System.err.println("Error constructing request body: " + e.getMessage());
			}
		}

		// Record the start time
		long startTime = System.currentTimeMillis();

		// Start NUM_THREADS threads
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			new Thread(new Worker3(phaser, latch, requestDeque)).start();
		}

		// Main thread waits until all worker threads are done
		latch.await();

		// Record the end time after all threads are done
		long endTime = System.currentTimeMillis();

		// Calculate and print the total execution time
		long duration = endTime - startTime;
		System.out.println("Total execution time for " + CONCURRENCY_LEVEL + " threads and " + numRequestsPerConfig
				+ " iterations: " + duration + " ms");
	}

	class Worker3 implements Runnable {
		private final Phaser phaser;
		private final CountDownLatch latch;
		private final HttpClient client;
		private final ConcurrentLinkedDeque<String> requestDeque;

		public Worker3(Phaser phaser, CountDownLatch latch, ConcurrentLinkedDeque<String> requestDeque) {
			this.phaser = phaser;
			this.latch = latch;
			this.client = HttpClient.newHttpClient();
			this.requestDeque = requestDeque;
		}

		@Override
		public void run() {
			// Perform NUM_ITERATIONS iterations (POST requests)
			for (int i = 1; i <= numRequestsPerConfig; i++) {
				try {
					// Get the request body from the deque (poll from the front of the deque)
					String requestBody = requestDeque.pollFirst(); // Retrieves and removes the head of the deque
					// Retrieves and removes the head of the queue represented by this deque
					if (requestBody != null) {
						// Perform the POST request
						HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
								.header("Content-Type", "application/json") // Set Content-Type to application/json
								.header("Cookie", getAuthCookie())
								.POST(HttpRequest.BodyPublishers.ofString(requestBody)) // Send the request body
								.build();

						// Send the POST request and get the response
						HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

						System.out.println("Response Code: " + response.statusCode() + ", Response Length: "
								+ response.body().length() + ", Response content: " + response.body());

					} else {
						System.err.println("No request body available in the deque.");
					}
				} catch (Exception e) {
					System.err.println("Error during POST request: " + e.getMessage());
				}

				// After each iteration, synchronize all threads
				phaser.arriveAndAwaitAdvance();
			}

			// Notify the Phaser that this worker is done
			phaser.arriveAndDeregister();

			// Decrement the latch to signal that this thread is done
			latch.countDown();
		}
	}

	@Test
	public void testPerformanceWithPostRequestUsingCopyOnWriteArrayList() throws InterruptedException {
		CONCURRENCY_LEVEL = 2;
		numRequestsPerConfig = 10;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		// Create a Phaser for synchronization
		Phaser phaser = new Phaser(CONCURRENCY_LEVEL);

		// Create a CountDownLatch for thread completion
		CountDownLatch latch = new CountDownLatch(CONCURRENCY_LEVEL);

		// Create a CopyOnWriteArrayList to store request bodies
		CopyOnWriteArrayList<String> requestList = new CopyOnWriteArrayList<>();

		// Prepare request data
		for (int i = 1; i <= CONCURRENCY_LEVEL * numRequestsPerConfig; i++) {
			try {
				// Create request body with HashMap for greater flexibility
				Map<String, String> bodyMap = new HashMap<>();
				bodyMap.put("productType", "1");
				bodyMap.put("type", "S");
				bodyMap.put("base", "0");
				bodyMap.put("groupCode", "");
				bodyMap.put("bulkType", "");
				bodyMap.put("spBasedOn", "0");
				bodyMap.put("applyFor", "0");
				bodyMap.put("refOutlet", "");
				bodyMap.put("refArea", "");
				bodyMap.put("catCode", "");
				bodyMap.put("catValueCode", "");
				bodyMap.put("itemCode", "991803");
				bodyMap.put("isChildItems", "true");
				bodyMap.put("hstock", "true");
				bodyMap.put("catName", "");
				String requestBody = new ObjectMapper().writeValueAsString(bodyMap);
				requestList.add(requestBody);
			} catch (Exception e) {
				System.err.println("Error constructing request body: " + e.getMessage());
			}
		}

		// Record the start time
		long startTime = System.currentTimeMillis();

		// Start threads
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			new Thread(new WorkerWithCopyOnWriteArrayList(phaser, latch, requestList)).start();
		}

		// Wait for threads to complete
		latch.await();

		// Record end time
		long endTime = System.currentTimeMillis();
		// Calculate and print the total execution time
		long duration = endTime - startTime;
		System.out.println("Total execution time for " + CONCURRENCY_LEVEL + " threads and " + numRequestsPerConfig
				+ " iterations: " + duration + " ms");
	}

	// Worker class
	class WorkerWithCopyOnWriteArrayList implements Runnable {
		private final Phaser phaser;
		private final CountDownLatch latch;
		private final HttpClient client;
		private final CopyOnWriteArrayList<String> requestList;

		public WorkerWithCopyOnWriteArrayList(Phaser phaser, CountDownLatch latch,
				CopyOnWriteArrayList<String> requestList) {
			this.phaser = phaser;
			this.latch = latch;
			this.client = HttpClient.newHttpClient();
			this.requestList = requestList;
		}

		@Override
		public void run() {
			for (int i = 0; i < numRequestsPerConfig; i++) {
				try {
					// Get and remove the first request body
					if (!requestList.isEmpty()) {
						String requestBody = requestList.remove(0); // Remove by index
						if (requestBody != null) {
							HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
									.header("Content-Type", "application/json") // Set Content-Type to application/json
									.header("Cookie", getAuthCookie())
									.POST(HttpRequest.BodyPublishers.ofString(requestBody)) // Send the request body
									.build();
							HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
							System.out.println("Response Code: " + response.statusCode() + ", Response Length: "
									+ response.body().length() + ", Response content: " + response.body());
							if (response.statusCode() == 500 || response.statusCode() == 400
									|| response.statusCode() == 404) {
								System.out.println("Response Body: " + response.body()); // Print response body if 500
																							// error
							}
						}
					} else {
						System.err.println("No request body available.");
					}
				} catch (Exception e) {
					System.err.println("Error: " + e.getMessage());
				}
				phaser.arriveAndAwaitAdvance();
			}
			phaser.arriveAndDeregister();
			latch.countDown();
		}
	}

	@Test
	public void runPerformanceTest1() throws InterruptedException {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		CONCURRENCY_LEVEL = 2;
		numRequestsPerConfig = 10;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		totalCompletedRequests.set(0);
		failedRequests.set(0);

		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		CountDownLatch latch = new CountDownLatch(CONCURRENCY_LEVEL * numRequestsPerConfig);

		System.out.println("Starting performance test...");
		System.out.println("Threads: " + CONCURRENCY_LEVEL);
		System.out.println("Requests per thread: " + numRequestsPerConfig);
		System.out.println("Expected total: " + (CONCURRENCY_LEVEL * numRequestsPerConfig));
		System.out.println("----------------------------------------");

		long startTime = System.currentTimeMillis();

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			final int userId = i;
			executor.submit(() -> {
				for (int j = 1; j <= numRequestsPerConfig; j++) {
					simulatePostRequest(userId, j);
					latch.countDown();
				}
			});
		}

		latch.await();
		executor.shutdown();

		long totalTime = System.currentTimeMillis() - startTime;
		double throughput = (totalCompletedRequests.get() / (totalTime / 1000.0));

		System.out.println("\n---------- Performance Summary ----------");
		System.out.println("Total time: " + totalTime + " ms");
		System.out.println("Completed requests: " + totalCompletedRequests.get());
		System.out.println("Failed requests: " + failedRequests.get());
		System.out.printf("Throughput: %.2f requests/second%n", throughput);
		System.out.println("-----------------------------------------");
	}

	private void simulatePostRequest(int userId, int requestId) {
		HttpURLConnection connection = null;
		try {
			URL url = new URL(API_URL);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Accept", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
			connection.setDoOutput(true);
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);

			String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
					+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
					+ "    \"spBasedOn\": \"0\",\r\n" + "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n"
					+ "    \"refArea\": \"\",\r\n" + "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
					+ "    \"itemCode\": \"991816\",\r\n" + "    \"isChildItems\": \"true\",\r\n"
					+ "    \"hstock\": \"true\",\r\n" + "    \"catName\": \"\"\r\n" + "}";

			try (DataOutputStream os = new DataOutputStream(connection.getOutputStream())) {
				os.writeBytes(jsonPayload);
				os.flush();
			}

			int statusCode = connection.getResponseCode();
			StringBuilder responseBody = new StringBuilder();
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				while ((line = reader.readLine()) != null) {
					responseBody.append(line);
				}
			}

			System.out.printf("User %d - Request %d - Status: %d%nResponse:\n%s%n\n", userId, requestId, statusCode,
					responseBody);

			totalCompletedRequests.incrementAndGet();

		} catch (Exception e) {
			failedRequests.incrementAndGet();
			System.err.printf("User %d - Request %d - Failed: %s%n", userId, requestId, e.getMessage());
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}
	}

	@Test
	public void syncexecutionTest() {
		CONCURRENCY_LEVEL = 10;
		numRequestsPerConfig = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/outletmaster/outlets"; // Replace with the actual
																					// URL

		HttpClient client = HttpClient.newHttpClient();

		// Record the start time for the entire test
		long testStartTime = System.currentTimeMillis();

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			new Thread(() -> {
				synchronized (lock) { // Exclusive locking for all iterations of this thread
					for (int j = 1; j <= numRequestsPerConfig; j++) { // Each thread performs multiple GET requests
						try {
							// Record start time for each request
							long requestStartTime = System.currentTimeMillis();

							// Build and send the GET request
							HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
									.header("Accept", "application/json").header("Cookie", getAuthCookie()).GET()
									.build();

							HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

							// Calculate elapsed time for this request
							long requestEndTime = System.currentTimeMillis();
							long elapsedTime = requestEndTime - requestStartTime;

							// Print the response and timing
							if (response.statusCode() == 200) {
								System.out.println(Thread.currentThread().getName() + " Request " + (j + 1)
										+ " completed in " + elapsedTime + " ms. Response: Success\n"
										+ "Response Body: " + response.body());
							} else {
								System.out.println(Thread.currentThread().getName() + " Request " + (j + 1)
										+ " completed in " + elapsedTime + " ms. Response: Failed with status "
										+ response.statusCode() + "\n" + "Response Body: " + response.body());
							}
						} catch (Exception e) {
							System.err.println(
									Thread.currentThread().getName() + " Error during request: " + e.getMessage());
						}
					} // end of an inner Loop
				} // end of lock
			}, "Thread-" + i).start();
		}

		// Ensure main thread waits until all threads are done (simplified; no proper
		// join used here for brevity)
		try {
			Thread.sleep(5000); // Adjust sleep time based on expected duration
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.err.println("Main thread interrupted: " + e.getMessage());
		}

		// Calculate and print overall timing metrics
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void StressTestWithLock() {
		CONCURRENCY_LEVEL = 3;
		numRequestsPerConfig = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier"; // Replace with the
		long testStartTime = System.currentTimeMillis();
		// actual

		final HttpClient client = HttpClient.newHttpClient(); // Shared HttpClient

		// Array to hold thread references
		Thread[] threads = new Thread[CONCURRENCY_LEVEL];

		// Create all threads first and store them in the array
		for (int i = 0; i < CONCURRENCY_LEVEL; i++) {
			int threadIndex = i + 1;
			threads[i] = new Thread(new Runnable() {
				@Override
				public void run() {
					synchronized (lock) { // Exclusive locking for all iterations of this thread
						for (int j = 1; j <= numRequestsPerConfig; j++) { // Each thread performs multiple GET
																			// requests
							try {
								// Record start time for each request
								long requestStartTime = System.currentTimeMillis();

								// Build and send the GET request
								HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
										.header("Accept", "application/json").header("Cookie", getAuthCookie()).GET()
										.build();

								HttpResponse<String> response = client.send(request,
										HttpResponse.BodyHandlers.ofString());

								// Calculate elapsed time for this request
								long requestEndTime = System.currentTimeMillis();
								long elapsedTime = requestEndTime - requestStartTime;

								// Print the response and timing
								if (response.statusCode() == 200) {
									System.out.println(Thread.currentThread().getName() + " Request " + (j + 1)
											+ " completed in " + elapsedTime + " ms. Response: Success\n"
											+ "Response Body: " + response.body());
								} else {
									System.out.println(Thread.currentThread().getName() + " Request " + (j + 1)
											+ " completed in " + elapsedTime + " ms. Response: Failed with status "
											+ response.statusCode() + "\n" + "Response Body: " + response.body());
								}
							} catch (Exception e) {
								System.err.println(
										Thread.currentThread().getName() + " Error during request: " + e.getMessage());
							}
						} // End of inner loop
					} // End of lock
				}
			}, "Thread-" + threadIndex); // Naming each thread
		}

		// Start all threads outside of the loop
		for (Thread thread : threads) {
			thread.start();
		}

		// Optionally, wait for all threads to finish before proceeding (if needed)
		for (Thread thread : threads) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}

		}

		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void t1() {
		CONCURRENCY_LEVEL = 3;
		numRequestsPerConfig = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier"; // Replace with the
																								// actual

		final HttpClient client = HttpClient.newHttpClient(); // Shared HttpClient

		// Array to hold thread references
		// Array to hold thread references
		Thread[] threads = new Thread[CONCURRENCY_LEVEL];
		long testStartTime = System.currentTimeMillis();

		// Create all threads first and store them in the array
		for (int i = 0; i < CONCURRENCY_LEVEL; i++) {
			int threadIndex = i + 1; // for thread naming like Thread-1, Thread-2...
			threads[i] = new Thread(() -> {
				for (int j = 1; j <= numRequestsPerConfig; j++) {
					synchronized (lock) {
						try {
							long requestStartTime = System.currentTimeMillis();

							HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
									.header("Accept", "application/json").header("Cookie", getAuthCookie()).GET()
									.build();

							HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

							long requestEndTime = System.currentTimeMillis();
							long elapsedTime = requestEndTime - requestStartTime;

							if (response.statusCode() == 200) {
								System.out.println(Thread.currentThread().getName() + " Request " + (j)
										+ " completed in " + elapsedTime + " ms. Response: Success\n"
										+ "Response Body: " + response.body());
							} else {
								System.out.println(Thread.currentThread().getName() + " Request " + (j)
										+ " completed in " + elapsedTime + " ms. Response: Failed with status "
										+ response.statusCode() + "\n" + "Response Body: " + response.body());
							}
						} catch (Exception e) {
							System.err.println(
									Thread.currentThread().getName() + " Error during request: " + e.getMessage());
						}
					}
				}
			}, "Thread-" + threadIndex);
		}

		// Start all threads outside of the loop
		for (Thread thread : threads) {
			thread.start();
		}

		// Optionally, wait for all threads to finish before proceeding (if needed)
		for (Thread thread : threads) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}

		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	@Test
	public void performanceTest() {
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		long testStartTime = System.currentTimeMillis();

		final BlockingQueue<String> requestQueue = new LinkedBlockingQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll(); // Get and remove the next request
					if (request == null) {
						break; // Exit loop if no more requests
					}
					processRequest(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequest(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
			connection.setDoOutput(true);

			// Create JSON payload
			String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
					+ "    \"base\": \"0\",\r\n" + "    " + "\"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTesting() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Vector to hold the requests
		final Vector<String> requestVector = new Vector<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestVector.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestVector) {
						if (requestVector.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestVector.remove(0); // Safely remove the next request
					}
					processRequestTest(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestTest(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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

			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();
		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithStack() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Stack to hold the requests
		final Stack<String> requestStack = new Stack<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestStack.push("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestStack) {
						if (requestStack.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestStack.pop(); // Safely pop the next request
					}
					processRequestUsingStack1(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingStack1(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithHashSet() {

		numRequestsPerConfig = 100;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized HashSet to hold the requests
		final Set<String> requestSet = Collections.synchronizedSet(new HashSet<>());
		// final Set<String> requestSet = new HashSet<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestSet.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestSet) {
						if (requestSet.isEmpty()) {
							break; // Exit loop if no more requests
						}
						// Retrieve and remove a request safely
						Iterator<String> iterator = requestSet.iterator();
						if (iterator.hasNext()) {
							request = iterator.next();
							iterator.remove();
						} else {
							continue;
						}
					}
					processRequestUsingHashSet(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	private void processRequestUsingHashSet(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithStack2() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Stack to hold the requests
		final Stack<String> requestStack = new Stack<>();
		Collections.synchronizedList(requestStack); // Synchronize Stack explicitly
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestStack.push("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestStack) {
						if (requestStack.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestStack.pop(); // Retrieve and remove the request
					}
					processRequestUsingStack(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingStack(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithStack3() {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Stack to hold the requests
		final Stack<String> requestStack = new Stack<>();
		Collections.synchronizedList(requestStack); // Synchronize Stack explicitly
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestStack.push("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestStack) {
						if (requestStack.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestStack.pop(); // Retrieve and remove the request
					}
					processRequestUsingStack3(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingStack3(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithTreeSet() {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a TreeSet to hold the requests
		final TreeSet<String> requestSet = new TreeSet<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestSet.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestSet) {
						if (requestSet.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestSet.pollFirst(); // Retrieve and remove the first request

					}
					processRequestUsingTreeSet(request); // Process the request
				}
			});
		}
		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingTreeSet(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithQueue() {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();
		// Create a synchronized Queue to hold the requests
		final Queue<String> requestQueue = new LinkedList<>();

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestQueue) {
						if (requestQueue.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestQueue.poll(); // Retrieve and remove the first request
					}
					processRequestUsingQueue(request); // Process the request
				}
			});
		}
		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingQueue(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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

			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithQueueModel() {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Queue to hold the requests
		final Queue<String> requestQueue = new LinkedList<>();

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestQueue) {
						if (requestQueue.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestQueue.poll(); // Retrieve and remove the first request
					}
					processRequestUsingQueueTest(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingQueueTest(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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

			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithConcurrentQueueModel() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Queue to hold the requests
		final Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		// Set<String> threadSafeSet = new ConcurrentSkipListSet<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestQueue) {
						if (requestQueue.isEmpty()) {
							break; // Exit loop if no more requests
						}
						request = requestQueue.poll(); // Retrieve and remove the first request
					}
					processRequestUsingConcurrentQueueTest(request); // Process the request
				}
			});
		}
		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processRequestUsingConcurrentQueueTest(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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

			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithCopyOnWriteArraySetQueueModel() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Queue to hold the requests
		Set<String> threadSafeSet = new CopyOnWriteArraySet<>();

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			threadSafeSet.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (threadSafeSet) {
						if (threadSafeSet.isEmpty()) {
							break; // Exit loop ifAZsasz no more requests
						}
						// Retrieve and remove an element from the set
						request = threadSafeSet.iterator().next();
						threadSafeSet.remove(request);
					}
					processPostRequest(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	private void processPostRequest(String request) {
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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
			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			// Check response code
			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + "Response Body: " + responsemessage);

			// Close connection
			connection.disconnect();

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
	}

	@Test
	public void performanceTestWithConcurrentSkipListSetQueueModel() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized Queue to hold the requests
		Set<String> threadSafeSet = new ConcurrentSkipListSet<>();

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			threadSafeSet.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (threadSafeSet) {
						if (threadSafeSet.isEmpty()) {
							break; // Exit loop ifAZsasz no more requests
						}
						// Retrieve and remove an element from the set
						request = threadSafeSet.iterator().next();
						threadSafeSet.remove(request);
					}
					processPostRequest(request); // Process the request
				}
			});
		}
		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");

	}

	@Test
	public void performanceTestWithSynchronizeQueueModel() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a thread-safe queue to hold the requests
		final Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll(); // Retrieve and remove the head of the queue
					if (request == null) {
						break; // Exit loop if no more requests
					}
					processPostRequest(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithLinkedList() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();
		// Create a synchronized Queue to hold the requests
		final List<String> requestQueue = Collections.synchronizedList(new LinkedList<String>());

		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			int index = i; // Create a separate variable for the current loop index
			executor.submit(() -> {
				while (true) {
					String request;
					synchronized (requestQueue) {
						if (requestQueue.isEmpty()) {
							break; // Exit loop if no more requests
						}

						if (index - 1 < requestQueue.size()) { // 1-1=>0 <5
							request = requestQueue.remove(index - 1); // Adjusted for zero-based index
							//
						} else {
							break;
						}
					}
					processPostRequest(request); // Process the request
				}
			});
		}

		executor.shutdown(); // Initiates an orderly shutdown

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithTreeMap() {

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a synchronized TreeMap to hold the requests
		final Map<Integer, String> requestQueue = new TreeMap<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.put(i, "Request-" + i);
		}

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					Map.Entry<Integer, String> entry;
					synchronized (requestQueue) {
						if (requestQueue.isEmpty()) {
							break; // Exit loop if no more requests
						}
						// Get the first entry in the TreeMap and remove it
						entry = requestQueue.entrySet().iterator().next();
						requestQueue.remove(entry.getKey());
					}
					processPostRequest(entry.getValue()); // Process the request
				}
			});
		}

		try {
			// Wait up to 60 seconds for all tasks to finish
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				System.out.println("Timeout reached before all tasks finished. Forcing shutdown...");
				executor.shutdownNow(); // Force shutdown if not completed
			} else {
				System.out.println("All tasks completed successfully.");
			}
		} catch (InterruptedException e) {
			System.err.println("Interrupted while waiting for termination.");
			executor.shutdownNow(); // Force shutdown on interruption
			Thread.currentThread().interrupt(); // Restore interrupt status
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithReentrantLock() {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a shared queue for requests
		final Queue<String> requestQueue = new LinkedList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a ReentrantLock to synchronize access to the queue
		final Lock lock = new ReentrantLock();

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;

					// Lock the queue to safely retrieve a request
					lock.lock();
					try {
						if (!requestQueue.isEmpty()) { // false->True
							request = requestQueue.poll();
						}
					} finally {
						lock.unlock();
					}

					if (request == null) {
						break; // Exit loop if no more requests
					}

					// Process the retrieved request
					processPostRequest(request);
				}
			});
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithReadWriteLock() {

		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a shared queue for requests
		final Queue<String> requestQueue = new LinkedList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a ReadWriteLock
		final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;

					// Acquire write lock to safely retrieve a request
					readWriteLock.writeLock().lock();
					try {
						if (!requestQueue.isEmpty()) {
							request = requestQueue.poll();
						}
					} finally {
						readWriteLock.writeLock().unlock();
					}

					if (request == null) {
						break; // Exit loop if no more requests
					}

					// Process the retrieved request
					processPostRequest(request);
				}
			});
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithReadWriteLock1() throws InterruptedException {
		numRequestsPerConfig = 2000;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a shared queue for requests with initial capacity
		final Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a thread pool with fixed size
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		// Submit tasks to process requests with improved error handling
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (!Thread.currentThread().isInterrupted() && !requestQueue.isEmpty()) {
					String request = requestQueue.poll();
					if (request != null) {
						try {
							processPostRequest(request);
						} catch (Exception e) {
							System.err.println("Error processing " + request + ": " + e.getMessage());
						} finally {
							latch.countDown();
						}
					}
				}
			});
		}

		// Wait for all requests to be processed with timeout
		if (!latch.await(60, TimeUnit.SECONDS)) {
			System.err.println("Warning: Not all requests completed within timeout");
		}

		// Shutdown the executor service with proper resource cleanup
		executor.shutdown();
		try {
			if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
				executor.shutdownNow();
				if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
					System.err.println("Executor did not terminate properly");
				}
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithStampedLock() {
		numRequestsPerConfig = 3000;
		CONCURRENCY_LEVEL = 5;

		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a shared queue for requests
		final Queue<String> requestQueue = new LinkedList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a StampedLock for synchronization
		final StampedLock stampedLock = new StampedLock();

		// Create a thread pool with monitoring
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;
					long stamp = stampedLock.writeLock(); // Acquire write lock
					try {
						if (!requestQueue.isEmpty()) {
							request = requestQueue.poll();
						}
					} finally {
						stampedLock.unlockWrite(stamp); // Release write lock
					}

					if (request == null) {
						break; // Exit loop if no more requests
					}

					try {
						processPostRequest(request);
					} finally {
						latch.countDown(); // Track completed requests
					}
				}
			});
		}

		// Wait for all requests to be processed
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Timeout occurred while waiting for requests to complete");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithStampedLock1() throws InterruptedException {
		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Create a thread-safe queue for requests
		final Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Create a StampedLock for optimistic reads/writes
		final StampedLock stampedLock = new StampedLock();

		// Create a thread pool with monitoring
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) { // Changed from noOfRequests to noOfThreads
			executor.submit(() -> {
				while (!Thread.currentThread().isInterrupted()) {
					String request = null;

					// Optimistic read first
					long stamp = stampedLock.tryOptimisticRead();
					if (!requestQueue.isEmpty()) { //
						// Upgrade to write lock if needed
						stamp = stampedLock.writeLock();
						try {
							if (!requestQueue.isEmpty()) { // Double-check
								request = requestQueue.poll();
							}
						} finally {
							stampedLock.unlockWrite(stamp);
						}
					}

					if (request == null) {
						if (requestQueue.isEmpty()) { // Additional check
							break;
						}
						continue; // Try again if queue might have new elements
					}

					try {
						processPostRequest(request);
					} catch (Exception e) {
						System.err.println("Failed to process request: " + e.getMessage());
					} finally {
						latch.countDown();
					}
				}
			});
		}

		// Wait for all requests to be processed
		if (!latch.await(60, TimeUnit.SECONDS)) {
			System.err.println("Warning: Not all requests completed within timeout");
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithSemaphore() throws InterruptedException {
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests (thread-safe)
		final Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Semaphore with fairness enabled
		final Semaphore semaphore = new Semaphore(1, true);

		// Create a thread pool with monitoring
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (!Thread.currentThread().isInterrupted()) {
					String request = null;

					// Acquire semaphore with timeout
					try {
						if (semaphore.tryAcquire(100, TimeUnit.MILLISECONDS)) {
							try {
								request = requestQueue.poll();
							} finally {
								semaphore.release(); // Always release after acquisition
							}
						}
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						break;
					}

					if (request == null) {
						if (requestQueue.isEmpty()) {
							break; // Exit if queue is truly empty
						}
						continue; // Retry if queue might have new elements
					}

					try {
						processPostRequest(request);
					} finally {
						latch.countDown();
					}
				}
			});
		}

		// Wait for all requests to be processed
		if (!latch.await(60, TimeUnit.SECONDS)) {
			System.err.println("Warning: Not all requests completed within timeout");
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithSemaphoreAndCountDownLatch() throws InterruptedException {
		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared thread-safe queue for requests
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Semaphore to control queue access (1 permit = mutual exclusion)
		Semaphore semaphore = new Semaphore(1);

		// Countdown latch to wait for all request processing
		latch = new CountDownLatch(numRequestsPerConfig);

		// Fixed thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit worker tasks
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;
					boolean acquired = false;

					try {
						// Try to acquire semaphore for queue access
						acquired = semaphore.tryAcquire(5, TimeUnit.SECONDS);
						if (acquired && !requestQueue.isEmpty()) {
							request = requestQueue.poll();
						}
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
					} finally {
						if (acquired) {
							semaphore.release();
						}
					}

					if (request == null) {
						break; // Exit if no request to process
					}

					// Process the request
					processPostRequest(request);
					latch.countDown();
				}
			});
		}

		// Wait until all requests are processed
		latch.await();

		// Shutdown executor
		executor.shutdown();
		if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
			executor.shutdownNow();
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithLock() {
		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests
		final Queue<String> requestQueue = new LinkedList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Lock and Condition
		final Lock lock = new ReentrantLock(true); // Added fairness
		final Condition queueNotEmpty = lock.newCondition();
		latch = new CountDownLatch(numRequestsPerConfig); // Added completion tracking

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;

					lock.lock(); // Acquire lock
					try {
						while (requestQueue.isEmpty()) {
							// Avoid infinite waiting - Wait for 5 seconds max
							if (!queueNotEmpty.await(5, TimeUnit.SECONDS)) {
								System.out
										.println(Thread.currentThread().getName() + " timed out waiting for requests.");
								return; // Good place: Clean exit when no work remains
							}
						}
						request = requestQueue.poll(); // Fetch request from queue
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						System.out.println(Thread.currentThread().getName() + " was interrupted.");
						return; // Changed from break to return for cleaner thread exit
					} finally {
						lock.unlock(); // Release lock
					}

					if (request == null) {
						return; // Changed from break to prevent empty queue spin
					}

					// Process the retrieved request
					try {
						processPostRequest(request);
					} catch (Exception e) {
						System.err.println("Failed to process request: " + e.getMessage());
						return; // Added: Exit thread on processing failure
					} finally {
						latch.countDown(); // Track completed requests
					}
				}
			});
		}

		// Wait for all requests to be processed
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
	}

	@Test
	public void performanceTestWithLock1() {
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);
		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests
		final Queue<String> requestQueue = new LinkedList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Lock and Condition
		final Lock lock = new ReentrantLock(true);
		final Condition queueNotEmpty = lock.newCondition();
		latch = new CountDownLatch(numRequestsPerConfig);

		// Create a thread pool
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		// Submit tasks to process requests
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;

					lock.lock();
					try {
						while (requestQueue.isEmpty()) {
							if (!queueNotEmpty.await(5, TimeUnit.SECONDS)) {
								System.out.println(Thread.currentThread().getName() + " timed out.");
								return;
							}
						}
						request = requestQueue.poll();

						if (!requestQueue.isEmpty()) {
							queueNotEmpty.signal(); // Cooperative signaling
						}
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						return;
					} finally {
						lock.unlock();
					}

					if (request == null)
						return;

					try {
						boolean success = processRequestUsingLock1(request);
						totalCompletedRequests.incrementAndGet();

						if (success) {
							successCount.incrementAndGet();
						} else {
							failedRequests.incrementAndGet();
						}
					} finally {
						latch.countDown();
					}
				}
			});
		}

		// Wait for all requests to be processed
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Shutdown the executor service
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			System.out.println("Thread interrupted: " + Thread.currentThread().getName());
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		System.out.println("All requests processed!");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());
	}

	private boolean processRequestUsingLock1(String request) {
		boolean success = false;
		try {
			// Create URL connection
			URL url = new URL(API_URL);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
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

			String responsemessage;
			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				StringBuilder response = new StringBuilder();
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
				responsemessage = response.toString();
			}

			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + " Response Body: " + responsemessage);

			connection.disconnect();

			if (responseCode == 200) {
				success = true;
			} else {
				success = false;
				System.err.println(Thread.currentThread().getName() + " failed request " + request
						+ " with non-200 response: " + responseCode);
			}

		} catch (Exception e) {
			System.err.println(
					Thread.currentThread().getName() + " failed to process " + request + " due to: " + e.getMessage());
		}
		return success;
	}

	@Test
	public void performanceTestWithAtomicReference() throws InterruptedException {
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Atomic tracking
		AtomicReferenceArray<Boolean> requestStatuses = new AtomicReferenceArray<>(numRequestsPerConfig);
		latch = new CountDownLatch(numRequestsPerConfig);
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null) {
						break;
					}

					try {
						boolean success = processRequestUsingLock1(request);
						int index = totalCompletedRequests.getAndIncrement();
						requestStatuses.set(index, success);

						if (success) {
							successCount.incrementAndGet();
						} else {
							failedRequests.incrementAndGet();
						}
					} finally {
						latch.countDown();
					}
				}
			});
		}

		// Await all requests
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Shutdown executor
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Report
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());

		for (int i = 0; i < numRequestsPerConfig; i++) {
			Boolean status = requestStatuses.get(i);
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure"));
		}
	}

	@Test
	public void performanceTestWithAtomicReference1() throws InterruptedException {
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);
		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Atomic tracking
		AtomicReferenceArray<Boolean> requestStatuses = new AtomicReferenceArray<>(numRequestsPerConfig);
		latch = new CountDownLatch(numRequestsPerConfig);
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		Map<String, String> results = Collections.synchronizedMap(new LinkedHashMap<>());

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null) {
						break;
					}

					// Process the retrieved request
					String response = processRequest21(request);

					int index = totalCompletedRequests.getAndIncrement(); // unified index

					synchronized (results) {
						results.put(request, response);
					}

					try {
						boolean success = processRequestUsingLock1(request);
						requestStatuses.set(index, success);

						if (success) {
							successCount.incrementAndGet();
						} else {
							failedRequests.incrementAndGet();
						}
					} finally {
						latch.countDown();
					}
				}
			});
		}

		// Await all requests
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Shutdown executor
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Report
		long testEndTime = System.currentTimeMillis();

		for (Map.Entry<String, String> entry : results.entrySet()) {
			System.out.println(entry.getKey() + " Response: " + entry.getValue());
		}

		for (int i = 0; i < numRequestsPerConfig; i++) { // 0<1000
			Boolean status = requestStatuses.get(i);
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure"));
		}
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());

	}

	private String processRequest21(String request) {
		StringBuilder response = new StringBuilder();
		HttpURLConnection connection = null;

		try {
			URL url = new URL(API_URL);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
			connection.setDoOutput(true);

			String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
					+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
					+ "    \"bulkCode\": \"\",\r\n" + "    \"bulkSp\": \"\",\r\n" + "    \"spBasedOn\": \"0\",\r\n"
					+ "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n" + "    \"refArea\": \"\",\r\n"
					+ "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
					+ "    \"itemCode\": \"891179372\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
					+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";

			try (OutputStream os = connection.getOutputStream()) {
				os.write(jsonPayload.getBytes());
				os.flush();
			}

			try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
				String line;
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
			}

			int responseCode = connection.getResponseCode();
			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + " Response Body: " + response.toString());

		} catch (Exception e) {
			String errMsg = "Failed to process " + request + " due to: " + e.getMessage();
			System.err.println(Thread.currentThread().getName() + " " + errMsg);
			response.append(errMsg); // ✅ Append error message to ensure the result is not blank
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}

		return response.toString();
	}

	@Test
	public void performanceTestWithAtomicReference13() throws InterruptedException {
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);
		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}
		Lock lock = new ReentrantLock();
		Condition queueNotEmpty = lock.newCondition();
		Map<String, String> results = new LinkedHashMap<>();

		// Atomic tracking
		AtomicReferenceArray<Boolean> requestStatuses = new AtomicReferenceArray<>(numRequestsPerConfig);
		latch = new CountDownLatch(numRequestsPerConfig);
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = null;

					lock.lock(); // Acquire lock
					try {
						while (requestQueue.isEmpty()) {
							// Avoid infinite waiting - Wait for 5 seconds max
							if (!queueNotEmpty.await(5, TimeUnit.SECONDS)) {
								System.out
										.println(Thread.currentThread().getName() + " timed out waiting for requests.");
								return; // Exit thread if no new requests
							}
						}
						request = requestQueue.poll(); // Fetch request from queue
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						System.out.println(Thread.currentThread().getName() + " was interrupted.");
						break;
					} finally {
						lock.unlock(); // Release lock
					}

					if (request == null) {
						break; // Exit loop if no more requests
					}

					// Process the retrieved request
					boolean success = processRequestUsingLock1(request);

					// Update Atomic references
					int requestIndex = totalCompletedRequests.getAndIncrement();
					requestStatuses.set(requestIndex, success); // Set true if successful, false otherwise

					// Synchronize access to the results map
					synchronized (results) {
						results.put(request, success ? "Success" : "Failure");
					}
					if (success) {
						successCount.incrementAndGet();
					} else {
						failedRequests.incrementAndGet();
					}

					// Count down the latch
					latch.countDown();
				}
			});
		}

		// Await all requests
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Shutdown executor
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Report
		long testEndTime = System.currentTimeMillis();

		for (Map.Entry<String, String> entry : results.entrySet()) {
			System.out.println(entry.getKey() + " Response: " + entry.getValue());
		}

		for (int i = 0; i < numRequestsPerConfig; i++) { // 0<1000
			Boolean status = requestStatuses.get(i);
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure"));
		}
		long totalElapsedTime = testEndTime - testStartTime;
		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());

	}

	@Test
	public void performanceTestWithCAS() throws InterruptedException {
		// Reset counters
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);

		// Configuration
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		long testStartTime = System.currentTimeMillis();

		// Shared queue for requests
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Atomic tracking array for status
		AtomicReferenceArray<Boolean> requestStatuses = new AtomicReferenceArray<>(numRequestsPerConfig);

		// Thread pool and latch
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		// Submit processing tasks
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null)
						break;

					// Process the request and determine success
					boolean success = processRequestUsingLock1(request);

					// Assign the index atomically
					int index = totalCompletedRequests.getAndIncrement();

					// Update the status
					boolean updated = requestStatuses.compareAndSet(index, null, success);
					if (!updated) {
						System.err
								.println("CAS conflict at index " + index + " by " + Thread.currentThread().getName());
					}

					// Count success/failure
					if (success) {
						successCount.incrementAndGet();
					} else {
						failedRequests.incrementAndGet();
					}

					latch.countDown();
				}
			});
		}

		// Await latch
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		// Shutdown executor
		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Report
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;

		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total Completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());

		// Print request results
		for (int i = 0; i < numRequestsPerConfig; i++) {
			Boolean status = requestStatuses.get(i);
			String outcome = (status != null && status) ? "Success" : "Failure";
			System.out.println("Request-" + (i + 1) + " Status: " + outcome);
		}
	}

	@Test
	public void performanceTestWithSynchronization() throws InterruptedException {

		// Reset counters
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);

		numRequestsPerConfig = 5;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Status array
		Boolean[] requestStatuses = new Boolean[numRequestsPerConfig];

		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null)
						break;

					boolean success = processRequestUsingLock1(request);

					int responseCode = processRequestAndGetStatusCode(API_URL, request);

					synchronized (requestStatuses) {
						int requestIndex = getNextAvailableIndex(requestStatuses);
						if (requestIndex != -1) {
							requestStatuses[requestIndex] = (responseCode == 200);
						} else {
							System.err.println("No available index to update for: " + request);
						}
					}
					if (success) {
						successCount.incrementAndGet();
					} else {
						failedRequests.incrementAndGet();
					}

					latch.countDown();
				}
			});
		}

		// Await latch
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}

		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Report
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;

		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());

		for (int i = 0; i < requestStatuses.length; i++) {
			Boolean status = requestStatuses[i];
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure")); //
		}
	}

	private int getNextAvailableIndex(Boolean[] requestStatuses) {
		for (int i = 0; i < requestStatuses.length; i++) { // 0<1000=>0...999
			if (requestStatuses[i] == null) {
				return i;
			}
		}
		return -1;
	}

	private int processRequestAndGetStatusCode(String apiUrl, String request) {

		StringBuilder response = new StringBuilder();
		HttpURLConnection connection = null;
		int responseCode = -1;

		try {
			URL url = new URL(apiUrl);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setRequestProperty("Cookie", getAuthCookie());
			connection.setDoOutput(true);

			String jsonPayload = "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n"
					+ "    \"base\": \"0\",\r\n" + "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n"
					+ "    \"bulkCode\": \"\",\r\n" + "    \"bulkSp\": \"\",\r\n" + "    \"spBasedOn\": \"0\",\r\n"
					+ "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n" + "    \"refArea\": \"\",\r\n"
					+ "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
					+ "    \"itemCode\": \"891179372\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
					+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";

			try (OutputStream os = connection.getOutputStream()) {
				os.write(jsonPayload.getBytes());
				os.flush();
			}

			responseCode = connection.getResponseCode(); // ✅ Moved up to make it accessible

			try (BufferedReader in = new BufferedReader(
					new InputStreamReader(responseCode >= 200 && responseCode < 300 ? connection.getInputStream()
							: connection.getErrorStream()))) {
				String line;
				while ((line = in.readLine()) != null) {
					response.append(line);
				}
			}

			System.out.println(Thread.currentThread().getName() + " processed " + request + " with response code: "
					+ responseCode + " Response Body: " + response);

		} catch (Exception e) {
			String errMsg = "Failed to process " + request + " due to: " + e.getMessage();
			System.err.println(Thread.currentThread().getName() + " " + errMsg);
			response.append(errMsg);
		} finally {
			if (connection != null) {
				connection.disconnect();
			}
		}

		return responseCode;
	}

	@Test
	public void performanceTestWithDeadlockAvoidance() throws InterruptedException {

		// Reset counters
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);

		numRequestsPerConfig = 5;
		CONCURRENCY_LEVEL = 2;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Shared queue
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}
		// Shared status tracker
		Boolean[] requestStatuses = new Boolean[numRequestsPerConfig];
		Lock lock = new ReentrantLock();

		// Executor and latch
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		// Submit processing threads
		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null)
						break;

					// Process request and get HTTP response code
					int responseCode = processRequestAndGetStatusCode(API_URL, request);
					boolean lockAcquired = false;
					boolean success = false;

					// Use tryLock with timeout to avoid deadlock
					try {
						lockAcquired = lock.tryLock(5, TimeUnit.SECONDS);
						if (lockAcquired) {
							try {
								int index = getNextAvailableIndex(requestStatuses);
								if (index != -1) {
									requestStatuses[index] = (responseCode == 200);
									success = processRequestUsingLock1(request);
								} else {
									System.err.println("No available index for " + request);
								}
							} finally {
								if (lockAcquired) {
									lock.unlock(); // Always release the lock if it was acquired
								}
							}
						} else {
							System.err.println(
									Thread.currentThread().getName() + " could not acquire lock for " + request);
						}
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						System.err.println(
								Thread.currentThread().getName() + " interrupted while locking for " + request);
						return;
					}
					if (success) {
						successCount.incrementAndGet();
					} else {
						failedRequests.incrementAndGet();
					}

					latch.countDown();
				}
			});
		}

		// Await latch
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}

		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		// Report
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;

		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());
		for (int i = 0; i < numRequestsPerConfig; i++) {
			Boolean status = requestStatuses[i];
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure"));
		}
	}

	@Test
	public void performanceTestWithFairLock() throws InterruptedException {
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);

		numRequestsPerConfig = 1000;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();
		// Prepare request queue
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Status tracking
		Boolean[] requestStatuses = new Boolean[numRequestsPerConfig];
		Lock lock = new ReentrantLock(true); // Fair lock

		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null)
						break;

					int responseCode = processRequestAndGetStatusCode(API_URL, request);
					boolean updated = false;
					boolean success = false;

					while (!updated) {
						try {
							if (lock.tryLock(5, TimeUnit.SECONDS)) {
								try {
									int requestIndex = getNextAvailableIndex(requestStatuses);
									if (requestIndex != -1) {
										requestStatuses[requestIndex] = (responseCode == 200);
										success = processRequestUsingLock1(request);
										updated = true;
									} else {
										System.err.println("No available index for " + request + ", skipping update.");
										break; // Prevent infinite retry
									}
								} finally {
									lock.unlock();
								}
							} else {
								System.out.println(Thread.currentThread().getName() + " could not acquire the lock for "
										+ request + ", retrying...");
								Thread.sleep(100); // Backoff before retrying
							}
						} catch (InterruptedException e) {
							System.err.println(
									Thread.currentThread().getName() + " interrupted while processing " + request);
							Thread.currentThread().interrupt();
							break;
						}
					}
					if (success) {
						successCount.incrementAndGet();
					} else {
						failedRequests.incrementAndGet();
					}

					latch.countDown();
				}
			});
		}
		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}

		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;

		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());
		// Print results
		System.out.println("\nAll requests processed!\n");
		for (int i = 0; i < numRequestsPerConfig; i++) {
			Boolean status = requestStatuses[i];
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure"));
		}
	}

	@Test
	public void performanceTestWithRacingConditionsLock1() throws InterruptedException {
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		// Prepare request queue
		Queue<String> requestQueue = new ConcurrentLinkedQueue<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			requestQueue.add("Request-" + i);
		}

		// Status tracking
		Boolean[] requestStatuses = new Boolean[numRequestsPerConfig];
		Lock lock = new ReentrantLock(true); // Fair lock

		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig);
		AtomicInteger nextIndex = new AtomicInteger(0); // Thread-safe index tracker

		for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
			executor.submit(() -> {
				while (true) {
					String request = requestQueue.poll();
					if (request == null)
						break;

					int responseCode = processRequestAndGetStatusCode(API_URL, request);
					boolean success = (responseCode == 200);
					boolean updated = false;
					int retryCount = 0;
					final int MAX_RETRIES = 3;
					final long BACKOFF_TIME = 100;

					while (!updated && retryCount < MAX_RETRIES) {
						try {
							if (lock.tryLock(5, TimeUnit.SECONDS)) {
								try {
									int requestIndex = nextIndex.getAndIncrement();// 0
									System.out.println("Request Index: " + requestIndex);
									if (requestIndex < numRequestsPerConfig) { // 0<10 , 10
										requestStatuses[requestIndex] = success;
										updated = true;
									} else {
										System.out.println("No available index for request: " + request);
									}
								} finally {
									lock.unlock();
								}
							} else {
								System.out.println("Thread " + Thread.currentThread().getName()
										+ " could not acquire the lock, retrying...");
								retryCount++;
								Thread.sleep(BACKOFF_TIME * retryCount);//
							}
						} catch (InterruptedException e) {
							System.out.println("Thread " + Thread.currentThread().getName() + " interrupted.");
							Thread.currentThread().interrupt();
							break;
						}
					}

					if (!updated) {
						System.out.println("Thread " + Thread.currentThread().getName()
								+ " failed to update request status after " + MAX_RETRIES + " retries.");
					}

					if (success) {
						successCount.incrementAndGet();
					} else {
						failedRequests.incrementAndGet();
					}

					totalCompletedRequests.incrementAndGet();
					latch.countDown();
				}
			});
		}

		try {
			if (!latch.await(60, TimeUnit.SECONDS)) {
				System.err.println("Warning: Not all requests completed within timeout");
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return;
		}

		executor.shutdown();
		try {
			if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
				executor.shutdownNow();
			}
		} catch (InterruptedException e) {
			executor.shutdownNow();
			Thread.currentThread().interrupt();
		}

		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;

		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());
		System.out.println("Success: " + successCount.get());
		System.out.println("Failed: " + failedRequests.get());

		for (int i = 0; i < numRequestsPerConfig; i++) {
			Boolean status = requestStatuses[i];
			System.out.println("Request-" + (i + 1) + " Status: " + (status != null && status ? "Success" : "Failure"));
		}
	}

	@Test
	public void threadedPostRequestProcessor() {
		totalCompletedRequests.set(0);

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
		long testStartTime = System.currentTimeMillis();

		final AtomicInteger requestCounter = new AtomicInteger(0);

		Thread[] threads = new Thread[CONCURRENCY_LEVEL];
		for (int i = 0; i < CONCURRENCY_LEVEL; i++) {
			threads[i] = new Thread(
					new RequestProcessor(i, requestCounter, numRequestsPerConfig, totalCompletedRequests));
			threads[i].start();
		}

		for (Thread thread : threads) {
			try {
				thread.join();
			} catch (InterruptedException e) {
				System.err.println("Main thread interrupted while waiting for threads to complete.");
				Thread.currentThread().interrupt();
			}
		}

		System.out.println("All requests have been processed.");
		long testEndTime = System.currentTimeMillis();
		long totalElapsedTime = testEndTime - testStartTime;

		System.out.println("All requests completed in " + totalElapsedTime + " ms.");
		System.out.println("Total completed: " + totalCompletedRequests.get());

	}

	private class RequestProcessor implements Runnable {
		private final int threadId;
		private final AtomicInteger requestCounter;
		private final int numRequests;
		private final AtomicInteger totalRequests;

		public RequestProcessor(int threadId, AtomicInteger requestCounter, int numRequests,
				AtomicInteger totalRequests) {
			this.threadId = threadId;
			this.requestCounter = requestCounter;
			this.numRequests = numRequests;
			this.totalRequests = totalCompletedRequests;
		}

		@Override
		public void run() {
			while (true) {
				int currentRequest = requestCounter.getAndIncrement();

				if (currentRequest >= numRequests) {
					break;
				}

				PostRequestProcess(currentRequest);
				totalRequests.incrementAndGet();

				try {
					Thread.sleep((long) (Math.random() * 400 + 100));
				} catch (InterruptedException e) {
					System.err.println("Thread " + threadId + " was interrupted.");
					Thread.currentThread().interrupt();
					break;
				}
			}
		}

		@Test
		public void test89() {
			totalCompletedRequests.set(0);

			numRequestsPerConfig = 10;
			CONCURRENCY_LEVEL = 5;
			API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

			executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
			long testStartTime = System.currentTimeMillis();

			final AtomicInteger requestCounter = new AtomicInteger(0);

			for (int i = 1; i <= CONCURRENCY_LEVEL; i++) {
				executor.execute(new RequestCallProcess(requestCounter, numRequestsPerConfig));
			}

			executor.shutdown();
			try {
				executor.awaitTermination(5, TimeUnit.MINUTES);
			} catch (InterruptedException e) {
				System.err.println("Main thread interrupted while waiting for executor to finish.");
				Thread.currentThread().interrupt();
			}

			System.out.println("All requests have been processed.");
			long testEndTime = System.currentTimeMillis();
			long totalElapsedTime = testEndTime - testStartTime;

			System.out.println("All requests completed in " + totalElapsedTime + " ms.");
			System.out.println("Total completed: " + totalCompletedRequests.get());
		}

		// Changed to static nested class to prevent instantiation issues
		class RequestCallProcess implements Runnable {
			private final AtomicInteger requestCounter;
			private final int numRequests;

			public RequestCallProcess(AtomicInteger requestCounter, int numRequests) {
				this.requestCounter = requestCounter;
				this.numRequests = numRequests;
			}

			@Override
			public void run() {
				while (!Thread.currentThread().isInterrupted()) {
					int currentRequest = requestCounter.getAndIncrement();
					if (currentRequest >= numRequests) {
						break;
					}

					PostRequestProcess(currentRequest);
					totalCompletedRequests.incrementAndGet();

					try {
						Thread.sleep((long) (Math.random() * 400 + 100));
					} catch (InterruptedException e) {
						Thread.currentThread().interrupt();
						break;
					}
				}
			}

		}

		public void PostRequestProcess(int requestId) {
			try {
				// Create URL connection
				URL url = new URL(API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("POST");
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setRequestProperty("Cookie", getAuthCookie());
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

				String responsemessage;
				try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
					String line;
					StringBuilder response = new StringBuilder();
					while ((line = in.readLine()) != null) {
						response.append(line);
					}
					responsemessage = response.toString();
				}

				// Check response code
				int responseCode = connection.getResponseCode();
				System.out.println(Thread.currentThread().getName() + " processed " + requestId
						+ " with response code: " + responseCode + " Response Body: " + responsemessage);

				// Close connection
				connection.disconnect();

			} catch (Exception e) {
				System.err.println(Thread.currentThread().getName() + " failed to process " + requestId + " due to: "
						+ e.getMessage());
			}
		}

	}

	@Test
	public void multiThreadRequestPerformanceTest() throws InterruptedException {

		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);

		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);
		latch = new CountDownLatch(numRequestsPerConfig); // latch to wait all tasks

		long start = System.currentTimeMillis();

		List<CompletableFuture<Void>> futures = new ArrayList<>();
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			final int requestNo = i;

			CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
				long reqStart = System.currentTimeMillis();
				String payload = generateBulkPayload();
				try {
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.POST(HttpRequest.BodyPublishers.ofString(payload)).build();

					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long reqEnd = System.currentTimeMillis();

					int status = response.statusCode();
					long timeTaken = reqEnd - reqStart;
					responseTimes.add(timeTaken);

					statusCodeCounts.computeIfAbsent(status, k -> new AtomicInteger(0)).incrementAndGet();

					if (status == 200 || status == 201) {
						successCount.incrementAndGet();
						successMessages.add("Request#" + requestNo + " | Status: " + status + " | Body: " + payload
								+ " | Response: " + response.body());
					} else {
						failedRequests.incrementAndGet();
						failedMessages.add("Request#" + requestNo + " | Status: " + status + " | Body: " + payload
								+ " | Response: " + response.body());
					}
				} catch (Exception e) {
					failedRequests.incrementAndGet();
					long reqEnd = System.currentTimeMillis();
					responseTimes.add(reqEnd - reqStart);
					failedMessages.add("Request#" + requestNo + " | Status: EXCEPTION | Body: " + payload + " | Error: "
							+ e.getMessage());
				} finally {
					latch.countDown();
					totalCompletedRequests.incrementAndGet();
				}
				return null;
			}, executor);
			futures.add(future);
		}

		// Wait for all async tasks to finish
		CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
		if (!latch.await(60, TimeUnit.SECONDS)) {
			System.out.println("Timeout reached before all requests finished.");
		}

		executor.shutdown();
		if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
			executor.shutdownNow();
		}

		long end = System.currentTimeMillis();
		long totalTime = end - start;

		printAllResponses();
		printSummary(totalTime);
	}

	private static String generateBulkPayload() {
		return "{\r\n" + "    \"productType\": \"1\",\r\n" + "    \"type\": \"S\",\r\n" + "    \"base\": \"0\",\r\n"
				+ "    \"groupCode\": \"\",\r\n" + "    \"bulkType\": \"\",\r\n" + "    \"spBasedOn\": \"0\",\r\n"
				+ "    \"applyFor\": \"0\",\r\n" + "    \"refOutlet\": \"\",\r\n" + "    \"refArea\": \"\",\r\n"
				+ "    \"catCode\": \"\",\r\n" + "    \"catValueCode\": \"\",\r\n"
				+ "    \"itemCode\": \"891179412\",\r\n" + "    \"isChildItems\": \"false\",\r\n"
				+ "    \"hstock\": \"false\",\r\n" + "    \"catName\": \"\"\r\n" + "}";
	}

	private void printSummary(long totalTime) {
		int totalProcessed = successCount.get() + failedRequests.get();
		System.out.println("\n===== Test Summary =====");
		System.out.println("Total Requests: " + numRequestsPerConfig);
		System.out.println("Processed Requests: " + totalCompletedRequests.get());
		System.out.println("Successful Requests (200/201): " + successCount.get());
		System.out.println("Failed Requests: " + failedRequests.get());
		System.out.println("Total Test Duration (ms): " + totalTime);
		System.out.println("Average Request Time (ms): " + average(responseTimes));
		System.out.println("P95 Request Time (ms): " + percentile(responseTimes, 95));
		System.out.println("Requests per second: " + (totalProcessed / (totalTime / 1000.0)));
		System.out.println("HTTP Status Distribution: " + statusCodeCounts.entrySet().stream()
				.map(e -> e.getKey() + "=" + e.getValue().get()).collect(Collectors.joining(", ")));
	}

	private static void printAllResponses() {
		if (!successMessages.isEmpty()) {
			System.out.println("\nSample Success Messages:");
			successMessages.stream().forEach(msg -> System.out.println(msg));
		}

		if (!failedMessages.isEmpty()) {
			System.out.println("Sample Failure Messages:");
			failedMessages.stream().forEach(msg -> System.out.println("\t" + msg));
		}
	}

	private static double average(List<Long> times) {
		if (times.isEmpty())
			return 0;
		return times.stream().mapToLong(Long::longValue).average().orElse(0);
	}

	private static long percentile(List<Long> times, int percentile) {
		if (times.isEmpty())
			return 0;
		List<Long> sorted = new ArrayList<>(times);
		Collections.sort(sorted);
		int index = (int) Math.ceil((percentile / 100.0) * sorted.size()) - 1;
		return sorted.get(Math.max(0, Math.min(index, sorted.size() - 1)));
	}

	@Test
	public void runConcurrentPerformanceTest() throws InterruptedException {
		// Reset metrics
		totalCompletedRequests.set(0);
		successCount.set(0);
		failedRequests.set(0);
		responseTimes.clear();

		// Test parameters
		numRequestsPerConfig = 10;
		CONCURRENCY_LEVEL = 5;
		API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

		HttpClient client = HttpClient.newHttpClient();
		executor = Executors.newFixedThreadPool(CONCURRENCY_LEVEL);

		latch = new CountDownLatch(numRequestsPerConfig);
		List<Future<Long>> futures = new ArrayList<>();

		long start = System.currentTimeMillis();

		// Submit numRequestsPerConfig tasks; concurrency is enforced by the pool size
		for (int i = 1; i <= numRequestsPerConfig; i++) {
			Future<Long> f = executor.submit(() -> {
				long reqStart = System.currentTimeMillis();
				try {
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(API_URL))
							.header("Content-Type", "application/json").header("Cookie", getAuthCookie())
							.POST(HttpRequest.BodyPublishers.ofString(generateBulkPayload())).build();

					HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
					long reqEnd = System.currentTimeMillis();
					long timeTaken = reqEnd - reqStart;

					responseTimes.add(timeTaken);
					int status = response.statusCode();
					statusCodeCounts.computeIfAbsent(status, k -> new AtomicInteger()).incrementAndGet();

					if (status == 200 || status == 201) {
						successCount.incrementAndGet();
						System.out.println("Success: HTTP " + status + " | " + response.body());
					} else {
						failedRequests.incrementAndGet();
						System.out.println("Failure: HTTP " + status + " | " + response.body());
					}
					return timeTaken;
				} catch (Exception e) {
					failedRequests.incrementAndGet();
					System.err.println("Failure: Exception - " + e.getMessage());
					return 0L;
				} finally {
					totalCompletedRequests.incrementAndGet();
					latch.countDown();
				}
			});
			futures.add(f);
		}

		// Wait for tasks to complete (first latch, then pool termination)
		if (!latch.await(60, TimeUnit.SECONDS)) {
			System.out.println(" Timeout reached before all requests finished.");
		}
		executor.shutdown();
		if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
			executor.shutdownNow();
		}

		// Optional: surface any latent task exceptions (results already recorded
		// in-Task)
		for (Future<Long> f : futures) {
			try {
				Long result = f.get();
				responseTimes.add(result);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		long end = System.currentTimeMillis();
		printSummary(end - start);
	}

}
