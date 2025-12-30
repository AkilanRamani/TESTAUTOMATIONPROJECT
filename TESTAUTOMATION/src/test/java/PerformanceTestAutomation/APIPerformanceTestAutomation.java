package PerformanceTestAutomation;

import static org.testng.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.testng.annotations.Test;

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

public class APIPerformanceTestAutomation {
	
	private static final String API_URL_PATH = "http://10.63.39.201:8181/RayMedi_HQ/rest/hq/filter/flatoffer"; // Replace

	private static final String API_URL_PATHREQ = "http://10.63.39.201:8181/RayMedi_HQ/api/listvalues?q=catID==2";

	private static final String API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchaseEntry/importcsv";
	private static final String CSV_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\commoncp.csv";
	private static final String SAVE_API_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/purchase/raisePO";

	private static final String API_URLPATH = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/parent-offer?offerName="; // Replace
	private static final Object lock = new Object();
	private static int requestCount = 0;
	private static CountDownLatch latch;

	private static final int BULK_SIZE = 1000; // Number of requests to send

	private static final String TARGET_URL = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/save"; // Replace with
																									// actual endpoint
	private static final String PAYLOAD_FILE_PATH = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\data.json"; // Replace
																																											// payload
	private static final Random RANDOM = new Random();
	private static JsonNode basePayload;
	private static final ObjectMapper mapper = new ObjectMapper();

	private volatile boolean deadlockDetected = false;
	private ExecutorService executor;
	private static final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(30, TimeUnit.SECONDS) // Increase
																												// connection
																												// timeout
			.readTimeout(30, TimeUnit.SECONDS) // Increase read timeout
			.writeTimeout(30, TimeUnit.SECONDS) // Increase write timeout
			.build();
	

	@Test
	public void testImportCsvPerformance() {
		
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

			HttpEntity entity = MultipartEntityBuilder.create()
					.addBinaryBody("file", csvFile, ContentType.create("text/csv"), csvFile.getName()).build();
			post.addHeader("Cookie", "JSESSIONID=2A146273921D57D8BB99BCD5086D81EC.jvm1;");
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

	public static long measureApiPerformance(Map<String, Object> payload) throws IOException {
		// Convert payload to JSON
		ObjectMapper objectMapper = new ObjectMapper();
		String jsonPayload = objectMapper.writeValueAsString(payload);

		// Create HTTP client
		try (CloseableHttpClient client = HttpClients.createDefault()) {
			HttpPost post = new HttpPost(SAVE_API_URL);
			post.setHeader("Content-Type", "application/json");
			post.setHeader("Cookie", "JSESSIONID=2A146273921D57D8BB99BCD5086D81EC.jvm1");
			post.setEntity(new StringEntity(jsonPayload, ContentType.APPLICATION_JSON));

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
					String prettyJson = objectMapper.writerWithDefaultPrettyPrinter()
							.writeValueAsString(responseContent);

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
		final String DB_URL = "jdbc:oracle:thin:@10.63.39.201:1521:xe"; // Update with your DB URL
		final String USER = "raymedi_hq"; // Update with your DB username
		final String PASSWORD = "raymedi_hq";

		String mainDistCode = "1N60000011";
		List<String> hqItemCodes = new ArrayList<>();

		try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD)) {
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

		final String DB_URL = "jdbc:oracle:thin:@10.63.39.201:1521:xe"; // Update with your DB URL
		final String USER = "raymedi_hq"; // Update with your DB username
		final String PASSWORD = "raymedi_hq";

		String mainDistCode = "1N60000011";
		List<String> hqItemCodes = new ArrayList<>();

		try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD)) {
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
			URL url = new URL(API_URLPATH);
			connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.addRequestProperty("Cookie", "JSESSIONID=2A146273921D57D8BB99BCD5086D81EC.jvm1;");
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

	@Test
	public void DynamicPayloadLoadBalancerTest() throws IOException {

		List<Long> responseTimes = new ArrayList<>();
		String originalPayload = new String(Files.readAllBytes(Paths.get(PAYLOAD_FILE_PATH)), StandardCharsets.UTF_8);

		long totalStartTime = System.currentTimeMillis();

		// Iterate through requests and update offerName with a random string
		for (int i = 0; i < BULK_SIZE; i++) {
			String updatedPayload = updateOfferName(originalPayload); // Generate a random offerName

			long startTime = System.currentTimeMillis();
			int responseCode = sendPostRequest(TARGET_URL, updatedPayload);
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
		connection.addRequestProperty("Cookie", "JSESSIONID=2A146273921D57D8BB99BCD5086D81EC.jvm1;");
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

		ExecutorService executor = Executors.newFixedThreadPool(50); // Configure thread pool size based on system
																		// capability
		List<Future<Long>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Submit tasks for each request
		for (int i = 0; i < BULK_SIZE; i++) {
			Future<Long> future = executor.submit(new ApiRequestTask(API_URL_PATHREQ));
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
	private static class ApiRequestTask implements Callable<Long> {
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
				connection.addRequestProperty("Cookie", "JSESSIONID=2A146273921D57D8BB99BCD5086D81EC.jvm1;");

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

	@Test
	public void LoadPerformanceTest() throws java.util.concurrent.ExecutionException {

		ExecutorService executor = Executors.newFixedThreadPool(50); // Configure thread pool size based on system
																		// capability
		List<Future<Long>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		StringBuilder content = new StringBuilder();

		try (BufferedReader br = new BufferedReader(new FileReader(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\dataRead.json"))) {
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
			Future<Long> future = executor.submit(new ApiRequestTaskImp(API_URL_PATH, content.toString())); // Pass data
																											// for each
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
	private static class ApiRequestTaskImp implements Callable<Long> {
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
				connection.addRequestProperty("Cookie", "JSESSIONID=38B19E670BBBB4BBDF1CD95A8B7C5A85.jvm1");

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
		List<String[]> csvData = readCSV(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\commoncp.txt");

		// Set up a thread pool for concurrent execution
		ExecutorService executor = Executors.newFixedThreadPool(50);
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
		ObjectMapper mapper = new ObjectMapper();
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

	static class ApiRequestTaskTestImpl implements Callable<Long> {
		private final String requestPayload;

		public ApiRequestTaskTestImpl(String requestPayload) {
			this.requestPayload = requestPayload;

		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();

			try {
				URL url = new URL(SAVE_API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				connection.addRequestProperty("Cookie", "JSESSIONID=FD48E9C3B72553F9D5DB078F3B9AC3EC.jvm1");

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
		List<String[]> csvData = readCSVData(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\file.csv");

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
		ObjectMapper mapper = new ObjectMapper();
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

	static class ApiRequestTaskTestImplemnet implements Callable<Long> {
		private final String requestPayload;

		public ApiRequestTaskTestImplemnet(String requestPayload) {
			this.requestPayload = requestPayload;

		}

		@Override
		public Long call() {
			long startTime = System.currentTimeMillis();

			try {
				URL url = new URL(SAVE_API_URL);
				HttpURLConnection connection = (HttpURLConnection) url.openConnection();

				connection.addRequestProperty("Cookie", "JSESSIONID=38B19E670BBBB4BBDF1CD95A8B7C5A85.jvm1");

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
	private static long sendApiRequestCall() {
		long startTime = System.currentTimeMillis();
		try {
			URL url = new URL(
					"http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1");
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET"); // Set to "POST" if needed for your API
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", "JSESSIONID=0868A160E51CFE9E218FA8964191571A.jvm1");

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
	private static long sendApiRequestGetCall() {
		long startTime = System.currentTimeMillis();
		try {
			URL url = new URL(
					"http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/get/item-info?itemName=&itemCode=&isMapped=no&selectAll=1");
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", "JSESSIONID=0868A160E51CFE9E218FA8964191571A.jvm1");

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
	private static long sendApiPostRequest() {
		long startTime = System.currentTimeMillis();
		try {
			URL url = new URL("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/uomType");
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("POST");
			connection.setConnectTimeout(5000);
			connection.setReadTimeout(5000);
			connection.addRequestProperty("Cookie", "JSESSIONID=0868A160E51CFE9E218FA8964191571A.jvm1");
			connection.setRequestProperty("Content-Type", "application/json"); // Specify JSON content type
			connection.setDoOutput(true); // Enable output stream for request body

			String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postreq.json"; // Specify
																																						// the
																																						// path
																																						// to
																																						// your
																																						// file
			StringBuilder fileContent = new StringBuilder();

			try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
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

	@Test
	public void testGetRequestPerformanceUnderLoad() {
		int numberOfThreads = 10; // Number of concurrent threads
		int requestsPerThread = 100; // Requests each thread will handle
		ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);

		long startTime = System.currentTimeMillis();
		long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		// Submitting tasks to the executor service
		for (int i = 0; i < numberOfThreads; i++) {
			executorService.submit(() -> {
				for (int j = 0; j < requestsPerThread; j++) {
					try {
						URL url = new URL(API_URLPATH);
						HttpURLConnection connection = (HttpURLConnection) url.openConnection();
						connection.setConnectTimeout(5000);
						connection.setReadTimeout(5000);
						connection.addRequestProperty("Cookie", "JSESSIONID=73F9E32FBA22067B7E1DD921659A4D1B.jvm1");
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
		executorService.shutdown();
		try {
			boolean finished = executorService.awaitTermination(1, TimeUnit.HOURS);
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
		ExecutorService executorService = Executors.newFixedThreadPool(numberOfThreads);

		long startTime = System.currentTimeMillis();
		long startMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();

		// Submitting tasks to the executor service
		for (int i = 0; i < numberOfThreads; i++) {
			executorService.submit(() -> {
				for (int j = 0; j < requestsPerThread; j++) {
					try {
						URL url = new URL("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/itemconversion/uomType");
						HttpURLConnection connection = (HttpURLConnection) url.openConnection();
						connection.setRequestMethod("POST");
						connection.setRequestProperty("Content-Type", "application/json");
						connection.addRequestProperty("Cookie", "JSESSIONID=73F9E32FBA22067B7E1DD921659A4D1B.jvm1");
						connection.setDoOutput(true);
						String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postreq.json"; // Specify
																																									// the
																																									// path
																																									// to
																																									// your
																																									// file
						StringBuilder fileContent = new StringBuilder();

						try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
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
		executorService.shutdown();
		try {
			boolean finished = executorService.awaitTermination(1, TimeUnit.HOURS);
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
	public static void executeGetLoadTest() {
		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long startTime = System.currentTimeMillis(); // Start time for total execution

		// Loop to create and send multiple GET requests
		for (int i = 0; i < 1000; i++) {
			final int requestId = i + 1;

			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				long requestStartTime = System.currentTimeMillis(); // Start time for each request

				// Create GET request
				HttpRequest request = HttpRequest.newBuilder()
						.uri(URI.create("http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/detail/1/56"))
						.header("Cookie", "JSESSIONID=5BF36F85262E29B4EB183043989C9161.jvm1").GET().build();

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

	@Test
	public void executePostLoadTest() throws IOException {
		java.net.http.HttpClient client = java.net.http.HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long startTime = System.currentTimeMillis(); // Start time for total execution

		String jsonPayload = Files.readString(Path.of(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\postdataReq.json"));
		AtomicInteger requestCounter = new AtomicInteger(1);
		// Loop to create and send multiple POST requests
		for (int i = 0; i < 1000; i++) {

			long requestStartTime = System.currentTimeMillis(); // Start time for each request

			CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
				int requestNumber = requestCounter.getAndIncrement(); // Unique identifier for each request

				// Create JSON payload for the POST request
				try {
					HttpRequest request = HttpRequest.newBuilder()
							.uri(URI.create("http://10.63.39.201:8181/RayMedi_HQ/rest/itemgrouping/saveitemgrouping"))
							.header("Content-Type", "application/json")
							.header("Cookie", "JSESSIONID=5BF36F85262E29B4EB183043989C9161.jvm1")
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
		// Create a fixed thread pool with 100 threads for parallel execution
		ExecutorService executorService = Executors.newFixedThreadPool(100);

		long startTime = System.currentTimeMillis();

		for (int i = 0; i < 1000; i++) {
			final int requestNumber = i + 1;
			executorService.submit(() -> {
				try {
					// Construct the full URL with query parameters
					HttpUrl url = HttpUrl
							.parse("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/item-info")
							.newBuilder().addQueryParameter("spType", "S").addQueryParameter("itemName", "")
							.addQueryParameter("outlet", "null").addQueryParameter("area", "null")
							.addQueryParameter("isItemCodeSearch", "1").build();

					// Build the GET request
					Request request = new Request.Builder().url(url)
							.addHeader("Cookie", "JSESSIONID=9C7D6482B526C29A537D4316EB097BA9.jvm1").get().build();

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
		executorService.shutdown();
		executorService.awaitTermination(1, TimeUnit.HOURS);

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
		final String DB_URL = "jdbc:oracle:thin:@10.63.39.201:1521:xe"; // Update with your DB URL
		final String USER = "raymedi_hq"; // Update with your DB username
		final String PASSWORD = "raymedi_hq";

		// Read the payload from file once
		basePayload = mapper.readTree(new File(
				"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\stockupdatepayload.json"));

		// Create a fixed thread pool with 100 threads for parallel execution
		ExecutorService executorService = Executors.newFixedThreadPool(1000);
		long startTime = System.currentTimeMillis();

		for (int i = 0; i < 1000; i++) {
			final int requestNumber = i + 1; // For printing request number
			executorService.submit(() -> {
				try {
					// Generate a modified payload with a unique erpRefID
					JsonNode modifiedPayload = basePayload.deepCopy();
					String uniqueErpRefID = UUID.randomUUID().toString() + "-StockUpdate";
					((ObjectNode) modifiedPayload.get(0)).put("erpRefID", uniqueErpRefID);
					String jsonPayload = mapper.writeValueAsString(modifiedPayload);

					// Send the POST request
					RequestBody body = RequestBody.create(jsonPayload,
							MediaType.get("application/json; charset=utf-8"));
					String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/stockupdate";

					Request request = new Request.Builder()
							.url("http://10.63.39.201:8181/RayMedi_HQ/rest/trans/stockupdate").post(body)
							.addHeader("Cookie", "JSESSIONID=9C7D6482B526C29A537D4316EB097BA9.jvm1").build();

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
					e.printStackTrace();
				}
			});
		}

		// Shutdown executor service after all tasks are submitted
		executorService.shutdown();
		executorService.awaitTermination(1, TimeUnit.HOURS);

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

		try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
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

		int iterations = 1000; // Number of requests to send for each URL
		ExecutorService executor = Executors.newFixedThreadPool(10); // Adjust thread pool size as needed

		long startTime = System.currentTimeMillis();

		// Iterate over each URL and method, submitting requests
		for (String urlMethod : urlMethods) {
			String[] parts = urlMethod.split(",");
			String url = parts[0];
			String method = parts[1];

			for (int i = 0; i < iterations; i++) {
				executor.submit(() -> {
					try {
						// Create a URL object
						URL urlObj = new URL(url);
						HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
						connection.setRequestMethod(method);
						connection.addRequestProperty("Cookie", "JSESSIONID=9C7D6482B526C29A537D4316EB097BA9.jvm1");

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
		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/save"; // Replace with your target URL
		int iterations = 1000; // Number of requests to send

		ExecutorService executor = Executors.newFixedThreadPool(10); // Adjust thread pool size as needed

		long startTime = System.currentTimeMillis(); // Start time measurement

		// Submit POST requests multiple times
		for (int i = 0; i < iterations; i++) {
			executor.submit(() -> {
				try {
					// Create a URL object
					HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
					connection.setRequestMethod("POST");
					connection.setDoOutput(true); // Indicates that we will send a request body
					connection.setRequestProperty("Content-Type", "application/json"); // Set content type
					connection.addRequestProperty("Cookie", "JSESSIONID=9C7D6482B526C29A537D4316EB097BA9.jvm1");

					String jsonInputString = new String(Files.readAllBytes(Paths.get(
							"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\changesellingPostBody.json")));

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
						System.out.println(
								"Request " + requestCount + " for URL: " + url + " - Response code: " + responseCode);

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
					System.err.println("Error sending POST request to " + url + ": " + e.getMessage());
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
		String csvFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\change_selling.txt"; // Path
																																							// to
																																							// CSV
																																							// file
		int numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Read CSV and generate JSON payloads
		List<Map<String, String>> dataMapList = readCsvFile(csvFilePath);
		latch = new CountDownLatch(100 * dataMapList.size()); // Initialize the latch

		if (dataMapList.isEmpty()) {
			System.err.println("No data available for testing.");
			return;
		}

		// System.out.println("Data read from CSV: " + dataMapList);

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items"; // Specify your URL here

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
					HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
							.header("Content-Type", "application/json")
							.header("Cookie", "JSESSIONID=F8C39F820779BBF96D97352CBF954550.jvm1")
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
		ObjectMapper objectMapper = new ObjectMapper();
		ObjectNode payload = objectMapper.createObjectNode();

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
			return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (IOException e) {
			System.err.println("Error generating JSON payload: " + e.getMessage());
			return null;
		}
	}

	@Test
	public void performanceLoadTest() {
		String csvFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\change_selling.csv";
		int numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		long totalStartTime = System.currentTimeMillis();

		// Read CSV and generate JSON payload
		List<Map<String, String>> dataMapList = readCsvFileReq(csvFilePath);

		if (dataMapList == null || dataMapList.isEmpty()) {
			System.err.println("No data available for testing.");
			return;
		}

		System.out.println("CSV Data Map: " + dataMapList);

		String url = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";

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
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
						.header("Content-Type", "application/json")
						.header("Cookie", "JSESSIONID=9C7D6482B526C29A537D4316EB097BA9.jvm1")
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
		ObjectMapper objectMapper = new ObjectMapper();
		ObjectNode payload = objectMapper.createObjectNode();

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
			return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(payload);
		} catch (IOException e) {
			System.err.println("Error generating JSON payload: " + e.getMessage());
			return null;
		}

	}

	@Test
	public void executeDataDrivenLoadTestPerformance() throws IOException {
		String csvFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\GetRequestDataDriven.csv"; // Path
																																									// to
																																									// CSV
																																									// file
		int numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Load configurations from the CSV file
		try (BufferedReader reader = new BufferedReader(new FileReader(csvFilePath))) {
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
									.setHeader("Cookie", "JSESSIONID=9C7D6482B526C29A537D4316EB097BA9.jvm1").GET()
									.build();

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
		String csvFilePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\GetRequestDataDriven.csv"; // Path

		int numRequestsPerConfig = 100; // Number of requests per configuration

		HttpClient client = HttpClient.newHttpClient();
		List<CompletableFuture<Void>> futures = new ArrayList<>();

		long totalStartTime = System.currentTimeMillis();

		// Load configurations from the CSV file
		try (BufferedReader reader = new BufferedReader(new FileReader(csvFilePath))) {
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
									.setHeader("Cookie", "JSESSIONID=F8C39F820779BBF96D97352CBF954550.jvm1").GET()
									.build();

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

	 @Test
	    public void testApiPerformance() throws InterruptedException {
	        // Number of concurrent users to simulate
	        final int NUM_THREADS = 10;
	        
	        // Number of requests each user will make
	        final int REQUESTS_PER_USER = 100;
	        
	        // API endpoint to test
	        final String API_URL = "https://example.com/api/endpoint";
	        
	        // Atomic variable to count the total number of completed requests
	        final AtomicInteger totalCompletedRequests = new AtomicInteger(0);

	        // Create a thread pool with a fixed number of threads
	        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);

	        // CountDownLatch to synchronize the start and end of all threads
	        CountDownLatch startLatch = new CountDownLatch(1);
	        CountDownLatch endLatch = new CountDownLatch(NUM_THREADS);

	        long startTime = System.currentTimeMillis();

	        // Submit tasks to the thread pool
	        for (int i = 0; i < NUM_THREADS; i++) {
	            final int userId = i;
	            executor.submit(() -> {
	                try {
	                    startLatch.await(); // Wait for the start signal
	                    for (int j = 0; j < REQUESTS_PER_USER; j++) {
	                        simulatePostRequest(userId, j, API_URL, totalCompletedRequests);
	                    }
	                } catch (InterruptedException e) {
	                    e.printStackTrace();
	                } finally {
	                    endLatch.countDown(); // Signal task completion
	                }
	            });
	        }

	        // Start all threads at the same time
	        startLatch.countDown();

	        // Wait for all threads to finish
	        endLatch.await();

	        long endTime = System.currentTimeMillis();

	        // Shutdown the thread pool
	        executor.shutdown();

	        // Calculate and print performance metrics
	        long totalTime = endTime - startTime;
	        System.out.println("Total time taken: " + totalTime + " ms");
	        System.out.println("Total completed requests: " + totalCompletedRequests.get());
	        System.out.println("Throughput: " + (totalCompletedRequests.get() / (totalTime / 1000.0)) + " requests/second");
	    }

	    private void simulatePostRequest(int userId, int requestId, String apiUrl, AtomicInteger counter) {
	        try {
	            // Create the URL object
	            URL url = new URL(apiUrl);
	            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

	            // Set the request method to POST
	            connection.setRequestMethod("POST");
	            connection.setRequestProperty("Content-Type", "application/json; utf-8");
	            connection.setRequestProperty("Accept", "application/json");
	            connection.setDoOutput(true);

	            // Create the JSON payload
	            String jsonInputString = String.format("{\"userId\": %d, \"requestId\": %d}", userId, requestId);

	            // Write the payload to the request body
	            try (OutputStream os = connection.getOutputStream()) {
	                byte[] input = jsonInputString.getBytes("utf-8");
	                os.write(input, 0, input.length);
	            }

	            // Send the request and get the response code
	            int responseCode = connection.getResponseCode();
	            System.out.println("User " + userId + " completed request " + requestId + " with response code: " + responseCode);

	            // Increment the total completed requests count atomically
	            counter.incrementAndGet();

	            // Close the connection
	            connection.disconnect();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	

}




