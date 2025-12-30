package extentreports;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import org.testng.SkipException;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;

import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import javax.mail.*;
import javax.mail.internet.*;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;

// Extent Reports imports
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class sampleAPITestautomation {
	private Properties configProps;
	private Properties payloadMap;
	private String cookieValue;
	private Response response;
	private String url;
	private String filepath;
	private String responseBody;
	private int statuscode;
	private List<APIResult> successResults = new ArrayList<>();
	private List<APIResult> failureResults = new ArrayList<>();

	// Extent Report variables
	private static ExtentReports extent;
	private ExtentTest test;
	private static final String REPORT_PATH = "test-output/ExtentReport.html";
	private static final String SUCCESS_PDF_PATH = "test-output/success.pdf";
	private static final String FAILURE_PDF_PATH = "test-output/failure.pdf";

	@BeforeSuite
	public void setUpReport() {
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);
		sparkReporter.config().setTheme(Theme.DARK);
		sparkReporter.config().setDocumentTitle("API Test Automation Report");
		sparkReporter.config().setReportName("REST API Test Results");

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Project", "API Test Automation Report"); // This will be visible in the report

		extent.setSystemInfo("Tester", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
	}

	@BeforeClass
	public void setUp() {
		test = extent.createTest("Initial Setup", "Loading configuration and payload mapping");

		configProps = new Properties();
		payloadMap = new Properties();

		try (FileInputStream configInput = new FileInputStream("src/test/resources/config.properties");
				FileInputStream payloadInput = new FileInputStream("src/test/resources/payload_mapping.properties")) {

			configProps.load(configInput);
			payloadMap.load(payloadInput);
			configInput.close();

			cookieValue = configProps.getProperty("Cookie");

			if (cookieValue == null || cookieValue.trim().isEmpty()) {
				String message = "Cookie value not found or empty in config.properties";
				test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
				throw new SkipException("Skipping tests due to missing cookie.");
			}

			String connectTimeoutStr = configProps.getProperty("timeout.connect");
			String readTimeoutStr = configProps.getProperty("timeout.read");

			int connectTimeout = (connectTimeoutStr != null) ? Integer.parseInt(connectTimeoutStr) : 5000;
			int readTimeout = (readTimeoutStr != null) ? Integer.parseInt(readTimeoutStr) : 10000;

			RestAssured.config = RestAssuredConfig.config().httpClient(HttpClientConfig.httpClientConfig()
					.setParam("http.connection.timeout", connectTimeout).setParam("http.socket.timeout", readTimeout));

			test.log(Status.PASS, "Configuration and payload mapping loaded successfully");
			test.log(Status.INFO, "Cookie: " + cookieValue);

		} catch (IOException e) {
			String message = "Error loading config or payload properties: " + e.getMessage();
			test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			String message = "Invalid timeout configuration: " + e.getMessage();
			test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
		}
	}

	@Test(priority = 1)
	public void executeGetRequests() {
		test = extent.createTest("GET Requests", "Executing all GET API requests");

		Set<String> keys = configProps.stringPropertyNames();

		for (String key : keys) {
			if (key.startsWith("get.api.url")) {
				url = configProps.getProperty(key);
				// Validate URL before processing
				if (url == null || url.trim().isEmpty()) {
					String errorMessage = "URL is empty or null for key: " + key + ". Test terminated.";
					test.log(Status.FAIL, MarkupHelper.createLabel(errorMessage, ExtentColor.RED));
					System.err.println(errorMessage);

					// Add to failure results and continue to next iteration
					String testCaseKey = "TestCaseForGet" + key.substring(key.lastIndexOf(".") + 1);
					String testCaseDescription = configProps.getProperty(testCaseKey,
							"No test case description available");

					failureResults.add(new APIResult(testCaseDescription, "EMPTY_URL", "GET", 0, "URL is empty or null",
							null, false, "URL validation failed: Empty or null URL", false,
							"Request not sent due to empty URL"));

					test.log(Status.INFO,
							MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
					System.out.println("--------------------------------------------------");
					continue; // Skip this iteration and move to next key
				}
				String testCaseKey = "TestCaseForGet" + key.substring(key.lastIndexOf(".") + 1);
				System.out.println(testCaseKey);
				String testCaseDescription = configProps.getProperty(testCaseKey, "No test case description available");

				if (testCaseDescription == null || testCaseDescription.trim().isEmpty()
						|| testCaseDescription.equals("No test case description available")) {
					String errorMessage = "Test case description is missing or invalid for key: " + key
							+ ". Test terminated.";
					test.log(Status.FAIL, MarkupHelper.createLabel(errorMessage, ExtentColor.RED));
					System.err.println(errorMessage);

					failureResults.add(new APIResult("MISSING_TEST_CASE_DESCRIPTION", url, "GET", 0,
							"Test case description missing", null, false,
							"Test case validation failed: Missing or invalid description", false,
							"Request not sent due to missing test case description"));

					test.log(Status.INFO,
							MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
					System.out.println("--------------------------------------------------");
					continue; // Skip this iteration and move to next key
				}

				// Print test case information
				System.out.println("==================================================");
				System.out.println("Test Case: " + testCaseDescription);
				System.out.println("Request Type: GET");
				System.out.println("==================================================");

				test.log(Status.INFO, "Test Case: " + testCaseDescription);
				test.log(Status.INFO, "Request Type: GET");

				try {
					long startTime = System.currentTimeMillis();

					response = RestAssured.given().header("Cookie", cookieValue).get(url).then().extract().response();

					long responseTime = System.currentTimeMillis() - startTime;
					statuscode = response.getStatusCode();
					responseBody = response.getBody().asPrettyString();

					boolean isEmptyResponse = isResponseEmpty(responseBody);
					String displayResponseBody = isEmptyResponse ? "[EMPTY RESPONSE]" : responseBody;

					// Log request details to Extent Report
					test.log(Status.INFO, "Request URL: " + url);
					test.log(Status.INFO, "Request Method: GET");
					test.log(Status.INFO, "Request Headers: Cookie=" + cookieValue);

					boolean responseValidated = false;
					String validationMessage = "";
					boolean responseTimeValid = false;
					String responseTimeMessage = "";

					try {
						// Custom validation for meaningful response content
						responseValidated = validateResponseContent(responseBody, statuscode);

						if (responseValidated) {
							validationMessage = "Response contains meaningful content";
						} else {
							validationMessage = "Response is empty or contains no meaningful data";
						}

						// Response time validation (e.g., should be less than 5 seconds)
						long maxAllowedTime = 5000; // 5 seconds
						responseTimeValid = responseTime <= maxAllowedTime;
						responseTimeMessage = responseTimeValid
								? "Response time: " + responseTime + "ms (within acceptable limit)"
								: "Response time: " + responseTime + "ms (exceeds " + maxAllowedTime + "ms limit)";

					} catch (Exception e) {
						responseValidated = false;
						validationMessage = "Validation error: " + e.getMessage();
					}

					// Log response details to Extent Report
					if (statuscode >= 200 && statuscode < 300) { // Success codes
						if (isEmptyResponse || !responseValidated || !responseTimeValid) {
							String warningMessage = "Status " + statuscode;
							if (!responseTimeValid)
								warningMessage += " - Slow response";
							if (isEmptyResponse || !responseValidated)
								warningMessage += " - Content issues";

							test.log(Status.WARNING, MarkupHelper.createLabel(warningMessage, ExtentColor.ORANGE));
							test.log(Status.INFO, "Validation: " + validationMessage);
							test.log(Status.INFO, responseTimeMessage);

							successResults.add(new APIResult(testCaseDescription, url, "GET", statuscode,
									displayResponseBody, null, responseValidated && responseTimeValid,
									validationMessage + " | " + responseTimeMessage, responseTimeValid,
									responseTimeMessage));
						} else {
							test.log(Status.PASS, MarkupHelper.createLabel(
									"Status Code: " + statuscode + " - All validations passed", ExtentColor.GREEN));
							test.log(Status.INFO, "Validation: " + validationMessage);
							test.log(Status.INFO, responseTimeMessage);

							successResults.add(new APIResult(testCaseDescription, url, "GET", statuscode, responseBody,
									null, true, validationMessage + " | " + responseTimeMessage, responseTimeValid,
									responseTimeMessage));
						}
					} else { // Failure codes
						test.log(Status.FAIL, MarkupHelper.createLabel("Status Code: " + statuscode, ExtentColor.RED));
						test.log(Status.INFO, "Validation: " + validationMessage);
						test.log(Status.INFO, responseTimeMessage);

						failureResults.add(new APIResult(testCaseDescription, url, "GET", statuscode,
								displayResponseBody, null, false, validationMessage + " | " + responseTimeMessage,
								responseTimeValid, responseTimeMessage));
					}

					test.log(Status.INFO, "Response Body:");
					test.log(Status.INFO, MarkupHelper.createCodeBlock(displayResponseBody));

					System.out.println("GET Request to: " + url);
					System.out.println("Status Code: " + statuscode);
					System.out.println("Response Time: " + responseTime + "ms");
					System.out.println("Response Body:\n" + displayResponseBody);
					System.out.println("Validation Result: " + validationMessage);
					System.out.println("Response Time Result: " + responseTimeMessage);

				} catch (Exception e) {
					String message = "Error sending GET to: " + url + ". Error: " + e.getMessage();
					test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
					e.printStackTrace();
					failureResults.add(new APIResult(testCaseDescription, url, "GET", 0, "Error: " + e.getMessage(),
							null, false, "Exception occurred: " + e.getMessage(), false,
							"Response time not measured due to exception"));
				}

				test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
				System.out.println("--------------------------------------------------");
			}
		}
	}
	

	@Test(priority = 2)
	public void executePostAndPutRequests() {
	    test = extent.createTest("POST/PUT Requests", "Executing all POST/PUT API requests (JSON + CSV Upload)");

	    Set<String> keys = configProps.stringPropertyNames();
	    for (String key : keys) {
	        // Skip irrelevant keys - now including put.api.url
	        if (!(key.startsWith("post.api.url") || key.startsWith("put.api.url") || key.startsWith("csv.api.url") || "csv.api.multipoimport".equals(key))) {
	            continue;
	        }

	        url = configProps.getProperty(key);
	        filepath = payloadMap.getProperty(key);

	        if (url == null || url.trim().isEmpty()) {
	            String errorMessage = "URL is empty or null for key: " + key + ". Test terminated.";
	            test.log(Status.FAIL, MarkupHelper.createLabel(errorMessage, ExtentColor.RED));
	            System.err.println(errorMessage);

	            String testCaseKey = "";
	            String testType = "";
	            if (key.startsWith("post.api.url")) {
	                testCaseKey = "TestCaseForPost" + key.substring(key.lastIndexOf(".") + 1);
	                testType = "POST";
	            } else if (key.startsWith("put.api.url")) {
	                testCaseKey = "TestCaseForPut" + key.substring(key.lastIndexOf(".") + 1);
	                testType = "PUT";
	            } else if (key.startsWith("csv.api.url") || "csv.api.multipoimport".equals(key)) {
	                // Handle both old format (csv.api.url.x) and new format (csv.api.multipoimport)
	                if ("csv.api.multipoimport".equals(key)) {
	                    testCaseKey = "TestCaseForMultipoimport";
	                } else {
	                    testCaseKey = "TestCaseForCSV" + key.substring(key.lastIndexOf(".") + 1);
	                }
	                testType = "CSV Upload";
	            }

	            String testCaseDescription = configProps.getProperty(testCaseKey, "No test case description available");

	            failureResults.add(new APIResult(testCaseDescription, "EMPTY_URL", testType, 0, "URL is empty or null",
	                    null, false, "URL validation failed: Empty or null URL", false,
	                    "Request not sent due to empty URL"));

	            test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	            System.out.println("---------------------------------------");
	            continue; // Skip this iteration and move to next key
	        }

	        String testCaseKey = "";
	        String testType = "";
	        if (key.startsWith("post.api.url")) {
	            testCaseKey = "TestCaseForPost" + key.substring(key.lastIndexOf(".") + 1);
	            testType = "POST";
	        } else if (key.startsWith("put.api.url")) {
	            testCaseKey = "TestCaseForPut" + key.substring(key.lastIndexOf(".") + 1);
	            testType = "PUT";
	        } else if (key.startsWith("csv.api.url") || "csv.api.multipoimport".equals(key)) {
	            // Handle both old format (csv.api.url.x) and new format (csv.api.multipoimport)
	            if ("csv.api.multipoimport".equals(key)) {
	                testCaseKey = "TestCaseForMultipoimport";
	            } else {
	                testCaseKey = "TestCaseForCSV" + key.substring(key.lastIndexOf(".") + 1);
	            }
	            testType = "CSV Upload";
	        }

	        // Check if testType is null or empty
	        if (testType == null || testType.trim().isEmpty()) {
	            String errorMessage = "Test type is empty or null for key: " + key + ". Test terminated.";
	            test.log(Status.FAIL, MarkupHelper.createLabel(errorMessage, ExtentColor.RED));
	            System.err.println(errorMessage);

	            String testCaseDescription = configProps.getProperty(testCaseKey, "No test case description available");

	            failureResults.add(new APIResult(testCaseDescription, url, "UNKNOWN_TEST_TYPE", 0, 
	                    "Test type is empty or null", null, false, 
	                    "Test type validation failed: Empty or null test type", false,
	                    "Request not sent due to empty test type"));

	            test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	            System.out.println("---------------------------------------");
	            continue; // Skip this iteration and move to next key
	        }

	        String testCaseDescription = configProps.getProperty(testCaseKey, "No test case description available");

	        if (testCaseDescription == null || testCaseDescription.trim().isEmpty()
	                || testCaseDescription.equals("No test case description available")) {
	            String errorMessage = "Test case description is missing or invalid for key: " + key
	                    + ". Test terminated.";
	            test.log(Status.FAIL, MarkupHelper.createLabel(errorMessage, ExtentColor.RED));
	            System.err.println(errorMessage);

	            failureResults.add(new APIResult("MISSING_TEST_CASE_DESCRIPTION", url, testType, 0,
	                    "Test case description missing", null, false,
	                    "Test case validation failed: Missing or invalid description", false,
	                    "Request not sent due to missing test case description"));

	            test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	            System.out.println("---------------------------------------");
	            continue; // Skip this iteration and move to next key
	        }

	        System.out.println("==================================================");
	        System.out.println("Test Case: " + testCaseDescription);
	        System.out.println("Request Type: " + testType);
	        System.out.println("URL: " + url);
	        System.out.println("==================================================");

	        test.log(Status.INFO, "Test Case: " + testCaseDescription);
	        test.log(Status.INFO, "Request Type: " + testType);
	        test.log(Status.INFO, "URL: " + url);
	        System.out.println("Filepath is :" + filepath);

	        if (filepath == null || filepath.trim().isEmpty()) {
	            String message = "Missing file path for key: " + key;
	            test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
	            System.err.println(message);

	            failureResults.add(new APIResult(testCaseDescription, url, testType, 0, "File path is empty or null",
	                    null, false, "Request body validation failed: Empty or null file path", false,
	                    "Request not sent due to empty file path"));

	            test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	            System.out.println("---------------------------------------");
	            continue;
	        }
	        File file = new File("src/test/resources/" + filepath);
	        if (!file.exists()) {
	            String message = "File not found: " + filepath;
	            test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
	            System.err.println(message);

	            failureResults.add(new APIResult(testCaseDescription, url, testType, 0,
	                    "File not found: " + file.getAbsolutePath(), null, false,
	                    "Request body validation failed: File does not exist", false,
	                    "Request not sent due to missing file"));

	            test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	            System.out.println("---------------------------------------");
	            continue;
	        }

	        String requestBody = null;

	        try {
	            long startTime = System.currentTimeMillis();

	            if ((key.startsWith("post.api.url") || key.startsWith("put.api.url")) && filepath.endsWith(".json")) {
	                // Handle JSON request for both POST and PUT
	                requestBody = readFileAsString(file);

	                // Validate JSON request body
	                if (requestBody == null || requestBody.trim().isEmpty()) {
	                    String message = "JSON request body is empty or null for key: " + key;
	                    test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
	                    System.err.println(message);

	                    failureResults.add(new APIResult(testCaseDescription, url, testType, 0,
	                            "JSON request body is empty or null", null, false,
	                            "Request body validation failed: Empty or null JSON content", false,
	                            "Request not sent due to empty JSON body"));

	                    test.log(Status.INFO,
	                            MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	                    System.out.println("---------------------------------------");
	                    continue;
	                }
	                
	                if ("post.api.url.30".equals(key)) {
	                    requestBody = modifyJsonForSpecificApis(requestBody, key);
	                    test.log(Status.INFO, "Modified JSON for " + key + " with unique formulaName");
	                }


	                test.log(Status.INFO, testType + " JSON URL: " + url);
	                test.log(Status.INFO, "Request Body:");
	                test.log(Status.INFO, MarkupHelper.createCodeBlock(requestBody));

	                // Use appropriate HTTP method based on key type
	                if (key.startsWith("post.api.url")) {
	                    response = RestAssured.given().header("Cookie", cookieValue).contentType("application/json")
	                            .body(requestBody).post(url).then().extract().response();
	                } else if (key.startsWith("put.api.url")) {
	                    response = RestAssured.given().header("Cookie", cookieValue).contentType("application/json")
	                            .body(requestBody).put(url).then().extract().response();
	                }
	            } else if ((key.startsWith("csv.api.url") || "csv.api.multipoimport".equals(key)) && filepath.endsWith(".csv")) {

	                if (file.length() == 0) {
	                    String message = "CSV file is empty for key: " + key;
	                    test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
	                    System.err.println(message);

	                    failureResults.add(new APIResult(testCaseDescription, url, testType, 0, "CSV file is empty",
	                            null, false, "Request body validation failed: Empty CSV file", false,
	                            "Request not sent due to empty CSV file"));

	                    test.log(Status.INFO,
	                            MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	                    System.out.println("---------------------------------------");
	                    continue;
	                }
	                
	                // Handle CSV upload
	                test.log(Status.INFO, "POST CSV Upload URL: " + url);
	                test.log(Status.INFO, "Uploading file: " + file.getName());
	                
	                // Check if this is the specific endpoint that requires form parameters
	                if ("csv.api.multipoimport".equals(key)) {
	                    // Create the request specification with form parameters for csv.api.multipoimport
	                    RequestSpecification request = RestAssured.given().header("Cookie", cookieValue);
	                    
	                    // Get form parameter names directly from configProps
	                    String poDateParam = configProps.getProperty("csv.api.multipoimport.poDate");
	                    String poDeliveryDateParam = configProps.getProperty("csv.api.multipoimport.poDeliveryDate");
	                    String poexpiryDateParam = configProps.getProperty("csv.api.multipoimport.poexpiryDate");
	                    String mailStatusParam = configProps.getProperty("csv.api.multipoimport.mailStatus");
	                    
	                    // Track missing parameters
	                    List<String> missingParams = new ArrayList<>();
	                    
	                    // Generate date values using utility methods
	                    String poDateValue = getCurrentDateDDMMYYYY(); // Today's date in YYYY-MM-DD format
	                    String poDeliveryDateValue = getCurrentDateYYYYMMDD(); // 7 days from today
	                    String poexpiryDateValue = getFutureDateYYYYMMDD(365); // 1 year from today
	                    String mailStatusValue = getBooleanValue(true); // Boolean value as string
	                    
	                    // Log the form parameters
	                    test.log(Status.INFO, "Form Parameters for " + key + ":");
	                    
	                    // Check and add each parameter with validation
	                    if (poDateParam != null && !poDateParam.trim().isEmpty()) {
	                        request.multiPart(poDateParam, poDateValue);
	                        test.log(Status.INFO, poDateParam + ": " + poDateValue);
	                    } else {
	                        missingParams.add(poDateParam);
	                    }
	                    
	                    if (poDeliveryDateParam != null && !poDeliveryDateParam.trim().isEmpty()) {
	                        request.multiPart(poDeliveryDateParam, poDeliveryDateValue);
	                        test.log(Status.INFO, poDeliveryDateParam + ": " + poDeliveryDateValue);
	                    } else {
	                        missingParams.add(poDeliveryDateParam);
	                    }
	                    
	                    if (poexpiryDateParam != null && !poexpiryDateParam.trim().isEmpty()) {
	                        request.multiPart(poexpiryDateParam, poexpiryDateValue);
	                        test.log(Status.INFO, poexpiryDateParam + ": " + poexpiryDateValue);
	                    } else {
	                        missingParams.add(poexpiryDateValue);
	                    }
	                    
	                    if (mailStatusParam != null && !mailStatusParam.trim().isEmpty()) {
	                        request.multiPart(mailStatusParam, mailStatusValue);
	                        test.log(Status.INFO, mailStatusParam + ": " + mailStatusValue);
	                    } else {
	                        missingParams.add(mailStatusParam);
	                    }
	                    
	                    // Check if any parameters are missing and add to failure results
	                    if (!missingParams.isEmpty()) {
	                        String missingParamsMessage = "Missing form parameters: " + String.join(", ", missingParams);
	                        test.log(Status.FAIL, MarkupHelper.createLabel(missingParamsMessage, ExtentColor.RED));
	                        
	                        failureResults.add(new APIResult(testCaseDescription, url, testType, 0,
	                                missingParamsMessage, null, false,
	                                "Request validation failed: Missing form parameters", false,
	                                "Request not sent due to missing form parameters"));
	                        
	                        test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	                        System.out.println("---------------------------------------");
	                        continue; // Skip this iteration
	                    }
	                    
	                    // Add the file and execute the request with form parameters
	                    response = request.multiPart("file", file).post(url).then().extract().response();
	                } else {
	                    // For all other CSV endpoints, use the normal approach without form parameters
	                    response = RestAssured.given().header("Cookie", cookieValue).multiPart("file", file).post(url)
	                            .then().extract().response();
	                }
	            } else {
	                String message = "Unsupported or mismatched file for key: " + key;
	                test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
	                System.err.println(message);

	                failureResults.add(new APIResult(testCaseDescription, url, testType, 0,
	                        "Unsupported or mismatched file type", null, false, "Request validation failed: " + message,
	                        false, "Request not sent due to unsupported file type"));

	                test.log(Status.INFO,
	                        MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	                System.out.println("---------------------------------------");
	                continue;
	            }

	            long responseTime = System.currentTimeMillis() - startTime;
	            statuscode = response.getStatusCode();
	            responseBody = response.getBody().asPrettyString();

	            // Check if response body is empty or null
	            boolean isEmptyResponse = isResponseEmpty(responseBody);
	            String displayResponseBody = isEmptyResponse ? "[EMPTY RESPONSE]" : responseBody;

	            // Log response details
	            test.log(Status.INFO, "Request Headers: Cookie=" + cookieValue);

	            boolean responseValidated = false;
	            String validationMessage = "";
	            boolean responseTimeValid = false;
	            String responseTimeMessage = "";

	            try {
	                // Custom validation for meaningful response content
	                responseValidated = validateResponseContent(responseBody, statuscode);

	                if (responseValidated) {
	                    validationMessage = "Response contains meaningful content";
	                } else {
	                    validationMessage = "Response is empty or contains no meaningful data";
	                }

	                // Response time validation (e.g., should be less than 5 seconds)
	                long maxAllowedTime = 5000; // 5 seconds
	                responseTimeValid = responseTime <= maxAllowedTime;
	                responseTimeMessage = responseTimeValid
	                        ? "Response time: " + responseTime + "ms (within acceptable limit)"
	                        : "Response time: " + responseTime + "ms (exceeds " + maxAllowedTime + "ms limit)";

	            } catch (Exception e) {
	                responseValidated = false;
	                validationMessage = "Validation error: " + e.getMessage();
	            }

	            // Log response details to Extent Report
	            if (statuscode >= 200 && statuscode < 300) { // Success codes
	                if (isEmptyResponse || !responseValidated || !responseTimeValid) {
	                    String warningMessage = "Status " + statuscode;
	                    if (!responseTimeValid)
	                        warningMessage += " - Slow response";
	                    if (isEmptyResponse || !responseValidated)
	                        warningMessage += " - Content issues";

	                    test.log(Status.WARNING, MarkupHelper.createLabel(warningMessage, ExtentColor.ORANGE));
	                    test.log(Status.INFO, "Validation: " + validationMessage);
	                    test.log(Status.INFO, responseTimeMessage);

	                    successResults.add(new APIResult(testCaseDescription, url, testType, statuscode,
	                            displayResponseBody, requestBody, responseValidated && responseTimeValid,
	                            validationMessage + " | " + responseTimeMessage, responseTimeValid,
	                            responseTimeMessage));
	                } else {
	                    test.log(Status.PASS, MarkupHelper.createLabel(
	                            "Status Code: " + statuscode + " - All validations passed", ExtentColor.GREEN));
	                    test.log(Status.INFO, "Validation: " + validationMessage);
	                    test.log(Status.INFO, responseTimeMessage);

	                    successResults.add(new APIResult(testCaseDescription, url, testType, statuscode, responseBody,
	                            requestBody, responseValidated && responseTimeValid,
	                            validationMessage + " | " + responseTimeMessage, responseTimeValid,
	                            responseTimeMessage)); // true
	                }
	            } else { // Failure codes
	                test.log(Status.FAIL, MarkupHelper.createLabel("Status Code: " + statuscode, ExtentColor.RED));
	                test.log(Status.INFO, "Validation: " + validationMessage);
	                test.log(Status.INFO, responseTimeMessage);

	                failureResults.add(new APIResult(testCaseDescription, url, testType, statuscode,
	                        displayResponseBody, requestBody, responseValidated && responseTimeValid,
	                        validationMessage + " | " + responseTimeMessage, responseTimeValid, responseTimeMessage));// false
	            }

	            // Always log the response (even if empty)
	            test.log(Status.INFO, "Response Body:");
	            test.log(Status.INFO, MarkupHelper.createCodeBlock(displayResponseBody));

	            System.out.println(testType + " URL: " + url);
	            System.out.println("Status Code: " + statuscode);
	            System.out.println("Response Time: " + responseTime + "ms");
	            System.out.println("Response Body:\n" + displayResponseBody);
	            System.out.println("Validation Result: " + validationMessage);
	            System.out.println("Response Time Result: " + responseTimeMessage);

	        } catch (Exception e) {
	            String message = "Error sending " + testType + " to: " + url + ". Error: " + e.getMessage();
	            test.log(Status.FAIL, MarkupHelper.createLabel(message, ExtentColor.RED));
	            e.printStackTrace();
	            failureResults.add(new APIResult(testCaseDescription, url, testType, 0, "Error: " + e.getMessage(),
	                    null, false, "Exception occurred: " + e.getMessage(), false,
	                    "Response time not measured due to exception"));
	        }

	        test.log(Status.INFO, MarkupHelper.createLabel("-------------------------------", ExtentColor.BLUE));
	        System.out.println("---------------------------------------");
	    }
	}
	
	// Utility method to generate random string
	private String generateRandomString(int length) {
	    String characters = "TAXPURCHASEFORMULAMAPPING";
	    StringBuilder randomString = new StringBuilder();
	    Random random = new Random();
	    
	    for (int i = 0; i < length; i++) {
	        randomString.append(characters.charAt(random.nextInt(characters.length())));
	    }
	    return randomString.toString();
	}

	// Utility method to modify JSON for specific API endpoints
	private String modifyJsonForSpecificApis(String originalJson, String key) {
	    try {
	        // Parse the JSON
	        ObjectMapper objectMapper = new ObjectMapper();
	        JsonNode rootNode = objectMapper.readTree(originalJson);
	        
	        // Check if this is the specific API that needs formulaName modification
	        if ("post.api.url.30".equals(key)) {
	            // Create a mutable copy
	            ObjectNode mutableNode = (ObjectNode) rootNode;
	            
	            // Generate unique formulaName with only random text (no timestamp)
	            String uniqueFormulaName = "GSTORVAT" + generateRandomString(4);
	            
	            // Update the formulaName field
	            mutableNode.put("formulaName", uniqueFormulaName);
	            
	            // Convert back to JSON string
	            return objectMapper.writeValueAsString(mutableNode);
	        }
	        
	        // For all other APIs, return the original JSON
	        return originalJson;
	        
	    } catch (Exception e) {
	        test.log(Status.WARNING, "Failed to modify JSON for key: " + key + ". Error: " + e.getMessage());
	        return originalJson; // Return original if modification fails
	    }
	}
	@AfterSuite
	public void tearDown() {
		System.out.println("=== AFTERSUITE METHOD STARTED ===");
		try {
			// Generate PDF reports
			System.out.println("Generating success PDF...");
			// generateSuccessPDF(successResults);
			generateSuccessTextFile();
			System.out.println("Success PDF completed.");

			System.out.println("Generating failure PDF...");
			// generateFailurePDF(failureResults);
			generateFailureTextFile();

			System.out.println("Failure PDF completed.");

			System.out.println("Flushing extent reports...");
			extent.flush();
			System.out.println("Extent reports flushed.");

			System.out.println("Opening report in browser...");
			openReportInBrowser(REPORT_PATH);
			System.out.println("Report opened in browser.");

			System.out.println("Sending email with report...");
			sendEmailWithReport();
			System.out.println("Email sent.");

			System.out.println("=== AFTERSUITE METHOD COMPLETED ===");
		} catch (Exception e) {
			System.err.println("ERROR in @AfterSuite method: " + e.getMessage());
			e.printStackTrace();
			// Still try to flush reports even if PDF generation fails
			try {
				extent.flush();
			} catch (Exception ex) {
				System.err.println("Also failed to flush extent reports: " + ex.getMessage());
			}
		}
	}

	private boolean isResponseEmpty(String responseBody) {
		if (responseBody == null) {
			return true;
		}

		String trimmed = responseBody.trim();

		// Check for various empty patterns
		return trimmed.isEmpty() || trimmed.equals("{}") || trimmed.equals("[]") || trimmed.equals("null")
				|| trimmed.equals("\"\"") || trimmed.equals("0") || trimmed.equals("false");
	}

	private boolean validateResponseContent(String responseBody, int statusCode) {
		if (isResponseEmpty(responseBody)) {
			return false;
		}

		String trimmed = responseBody.trim();

		// Check if JSON object/array has meaningful content
		if (trimmed.startsWith("{") && trimmed.endsWith("}")) {
			// JSON object - check if it has more than just braces
			String content = trimmed.substring(1, trimmed.length() - 1).trim();
			return !content.isEmpty();
		}

		if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
			// JSON array - check if it has more than just brackets
			String content = trimmed.substring(1, trimmed.length() - 1).trim();
			return !content.isEmpty();
		}

		// For all other content types (including error responses),
		// any non-empty content is considered meaningful
		return true;
	}
	
	// Add these utility methods to your class
		// Utility method to get current date in DD-MM-YYYY format
		private String getCurrentDateDDMMYYYY() {
		    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		    return sdf.format(new Date());
		}

		// Utility method to get current date in YYYY-MM-DD format
		private String getCurrentDateYYYYMMDD() {
		    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		    return sdf.format(new Date());
		}

		// Utility method to get future date in YYYY-MM-DD format (add days to current date)
		private String getFutureDateYYYYMMDD(int daysToAdd) {
		    Calendar calendar = Calendar.getInstance();
		    calendar.add(Calendar.DAY_OF_YEAR, daysToAdd);
		    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		    return sdf.format(calendar.getTime());
		}

		// Utility method to get boolean value as string
		private String getBooleanValue(boolean value) {
		    return value ? "true" : "false";
		}

	private void generateSuccessTextFile() {
		// Ensure output directory exists
		File outputDir = new File("test-output");
		if (!outputDir.exists()) {
			outputDir.mkdirs();
		}

		String textFilePath = SUCCESS_PDF_PATH.replace(".pdf", ".txt");
		BufferedWriter writer = null;

		try {
			writer = new BufferedWriter(new FileWriter(textFilePath, false)); // false = overwrite mode

			if (successResults.isEmpty()) {
				writer.write("No successful API responses in this test run");
				writer.newLine();
				writer.write("Generated at: " + new java.util.Date());
				writer.newLine();
				writer.write("Total Tests Executed: " + (successResults.size() + failureResults.size()));
				writer.newLine();
				System.out.println("No successful API responses to generate text file");
			} else {
				// Add title with timestamp
				writer.write("SUCCESSFUL API RESPONSES - TEST RUN RESULTS");
				writer.newLine();
				writer.write("Generated at: " + new java.util.Date());
				writer.newLine();
				writer.write("Total Successful: " + successResults.size() + " / "
						+ (successResults.size() + failureResults.size()));
				writer.newLine();
				writer.write("==================================================");
				writer.newLine();
				writer.newLine();

				int counter = 1;
				for (APIResult result : successResults) {
					if (result != null) {
						writer.write("SUCCESS CASE #" + counter);
						writer.newLine();
						writer.write(result.toString());
						writer.newLine();
						writer.write("--------------------------------------------------");
						writer.newLine();
						writer.newLine();
						counter++; // Increment after using the current value
					}
				}

				System.out.println("Success text file generated/overwritten: " + textFilePath);
				System.out.println("Success cases logged: " + successResults.size());
			}
		} catch (Exception e) {
			System.err.println("Error generating success text file: " + e.getMessage());
			e.printStackTrace();
		} finally {
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException e) {
					System.err.println("Error closing file writer: " + e.getMessage());
				}
			}
		}
	}

	private void generateFailureTextFile() {
		// Ensure output directory exists
		File outputDir = new File("test-output");
		if (!outputDir.exists()) {
			outputDir.mkdirs();
		}

		String textFilePath = FAILURE_PDF_PATH.replace(".pdf", ".txt");
		BufferedWriter writer = null;

		try {
			writer = new BufferedWriter(new FileWriter(textFilePath, false)); // false = overwrite mode

			if (failureResults.isEmpty()) {
				writer.write("No failed API responses in this test run");
				writer.newLine();
				writer.write("Generated at: " + new java.util.Date());
				writer.newLine();
				writer.write("Total Tests Executed: " + (successResults.size() + failureResults.size()));
				writer.newLine();
				System.out.println("No failed API responses to generate text file");
			} else {
				// Add title with timestamp
				writer.write("FAILED API RESPONSES - TEST RUN RESULTS");
				writer.newLine();
				writer.write("Generated at: " + new java.util.Date());
				writer.newLine();
				writer.write("Total Failed: " + failureResults.size() + " / "
						+ (successResults.size() + failureResults.size()));
				writer.newLine();
				writer.write("==================================================");
				writer.newLine();
				writer.newLine();

				int counter = 1;
				for (APIResult result : failureResults) {
					if (result != null) {
						writer.write("FAILURE CASE #" + counter);
						writer.newLine();
						writer.write(result.toString());
						writer.newLine();
						writer.write("--------------------------------------------------");
						writer.newLine();
						writer.newLine();
						counter++; // Increment after using the current value
					}
				}

				System.out.println("Failure text file generated/overwritten: " + textFilePath);
				System.out.println("Failure cases logged: " + failureResults.size());
			}
		} catch (Exception e) {
			System.err.println("Error generating failure text file: " + e.getMessage());
			e.printStackTrace();
		} finally {
			if (writer != null) {
				try {
					writer.close();
				} catch (IOException e) {
					System.err.println("Error closing file writer: " + e.getMessage());
				}
			}
		}
	}

	private void convertHtmlToPdf(String htmlPath, String pdfPath) {
		System.out.println(" Converting HTML report to PDF...");
		try {
			// Parse and clean HTML using Jsoup
			Document doc = Jsoup.parse(new File(htmlPath), "UTF-8", htmlPath, Parser.xmlParser());
			doc.outputSettings().syntax(Document.OutputSettings.Syntax.xml);

			try (OutputStream os = new FileOutputStream(pdfPath)) {
				PdfRendererBuilder builder = new PdfRendererBuilder();
				builder.useFastMode();
				builder.withHtmlContent(doc.html(), new File(htmlPath).toURI().toString());
				builder.toStream(os);
				builder.run();
				System.out.println(" PDF generated successfully at: " + pdfPath);
			}
		} catch (IOException e) {
			System.err.println(" File error during HTML to PDF conversion:");
			e.printStackTrace();
			return;
		} catch (Exception e) {
			System.err.println("Failed to convert HTML to PDF:");
			e.printStackTrace();
			return;
		}
	}

	private void sendEmailWithReport() {
		String pdfPath = "test-output/ExtentReport.pdf";
		try {
			// Convert HTML report to PDF (if you still want this)
			convertHtmlToPdf(REPORT_PATH, pdfPath);

			// Email configuration from properties file
			String host = configProps.getProperty("mail.smtp.host");
			String port = configProps.getProperty("mail.smtp.port");
			String username = configProps.getProperty("mail.username");
			String password = configProps.getProperty("mail.password");
			String recipients = configProps.getProperty("mail.to");

			// SMTP configuration
			Properties smtpProps = new Properties();
			smtpProps.put("mail.smtp.host", host);
			smtpProps.put("mail.smtp.port", port);
			smtpProps.put("mail.smtp.auth", "true");
			smtpProps.put("mail.smtp.starttls.enable", "true");
			smtpProps.put("mail.smtp.ssl.trust", host);

			if ((password == null || password.isEmpty()) || (username == null || username.isEmpty())
					|| (recipients == null || recipients.isEmpty())) {
				System.err.println("SMTP configuration (username, password, or recipients) missing in config file.");
				return;
			}

			// Create email session
			Session session = Session.getInstance(smtpProps, new Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(username, password);
				}
			});

			File successFile = new File(SUCCESS_PDF_PATH.replace(".pdf", ".txt"));
			File failureFile = new File(FAILURE_PDF_PATH.replace(".pdf", ".txt"));
			File attachmentFile = new File(pdfPath);

			if (!successFile.exists() && !failureFile.exists() && !attachmentFile.exists()) {
				System.err.println("No files found to attach. Skipping email.");
				return;
			}

			Message message = new MimeMessage(session);
			message.setFrom(new InternetAddress(username));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipients));
			message.setSubject("API Test Automation Report - " + new java.util.Date());

			// Create email parts
			MimeBodyPart textPart = new MimeBodyPart();

			StringBuilder emailText = new StringBuilder();
			emailText.append("Hi,\n\n");
			emailText.append("Please find the attached API Test Results Reports of Complete Purchase Management Module(BSL) from the latest test run.\n\n");

			if (successFile.exists()) {
				emailText.append("- success.txt: Contains successful API responses\n");
			}

			if (failureFile.exists()) {
				emailText.append("- failure.txt: Contains failed API responses\n");
			}

			if (attachmentFile.exists()) {
				emailText.append("- ExtentReport.pdf: Contains the detailed test report\n");
			}

			emailText.append("\nThese files are also available locally for reference.\n\n");
			emailText.append("Regards,\nTest Automation Bot");

			textPart.setText(emailText.toString());

			// Create multipart to hold attachments
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(textPart);

			// Attach ExtentReport PDF if it exists
			if (attachmentFile.exists()) {
				MimeBodyPart extentReportAttachment = new MimeBodyPart();
				extentReportAttachment.attachFile(attachmentFile);
				extentReportAttachment.setFileName("ExtentReport.pdf");
				multipart.addBodyPart(extentReportAttachment);
			}

			// Attach success text file if it exists
			if (successFile.exists()) {
				MimeBodyPart successAttachment = new MimeBodyPart();
				successAttachment.attachFile(successFile);
				successAttachment.setFileName("success.txt");
				multipart.addBodyPart(successAttachment);
			}

			// Attach failure text file if it exists
			if (failureFile.exists()) {
				MimeBodyPart failureAttachment = new MimeBodyPart();
				failureAttachment.attachFile(failureFile);
				failureAttachment.setFileName("failure.txt");
				multipart.addBodyPart(failureAttachment);
			}

			message.setContent(multipart);

			// Send email
			Transport.send(message);
			System.out.println("Email sent successfully to: " + recipients);

		} catch (Exception e) {
			System.err.println("Error sending email: " + e.getMessage());
			e.printStackTrace();
		} finally {
			// Only delete the temporary PDF file, keep the text files
			try {
				File pdfFile = new File(pdfPath);
				if (pdfFile.exists()) {
					if (pdfFile.delete()) {
						System.out.println("Temporary PDF file deleted.");
					} else {
						System.err.println("Could not delete temporary PDF file.");
					}
				}

				// DON'T delete the text files - they should be kept for reference
				File successFile = new File(SUCCESS_PDF_PATH.replace(".pdf", ".txt"));
				File failureFile = new File(FAILURE_PDF_PATH.replace(".pdf", ".txt"));

				if (successFile.exists()) {
					System.out.println("Success text file preserved: " + successFile.getAbsolutePath());
				}

				if (failureFile.exists()) {
					System.out.println("Failure text file preserved: " + failureFile.getAbsolutePath());
				}

			} catch (SecurityException e) {
				System.err.println("Security exception while handling files:");
				e.printStackTrace();
			}
		}
	}

	private static void openReportInBrowser(String filePath) {
		try {
			File reportFile = new File(filePath);

			// Check if Desktop API is supported on the current platform
			if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
				Desktop.getDesktop().browse(reportFile.toURI());
			} else {
				System.out.println("Desktop is not supported, unable to open report automatically.");
				System.out.println("You can manually open the report at: " + reportFile.getAbsolutePath());
			}
		} catch (IOException e) {
			System.err.println("Failed to open report in browser: " + e.getMessage());
			System.out.println("Report generated at: " + new File(filePath).getAbsolutePath());
		}
	}

	private String readFileAsString(File file) {
		StringBuilder contentBuilder = new StringBuilder();
		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
			String line;
			while ((line = reader.readLine()) != null)
				contentBuilder.append(line);
		} catch (IOException e) {
			test.log(Status.FAIL, "Error reading file: " + e.getMessage());
			e.printStackTrace();
		}
		return contentBuilder.toString();
	}

	private class APIResult {
		final String testCaseDescription;
		final String url;
		final String requestType;
		final int statusCode;
		final String responseBody;
		final String requestBody;
		final boolean validationPassed;
		final String validationMessage;
		final boolean responseTimeValid;
		final String responseTimeMessage;

		// Constructor with 10 parameters (schema validation fields removed)
		APIResult(String testCaseDescription, String url, String requestType, int statusCode, String responseBody,
				String requestBody, boolean validationPassed, String validationMessage, boolean responseTimeValid,
				String responseTimeMessage) {
			this.testCaseDescription = testCaseDescription;
			this.url = url;
			this.requestType = requestType;
			this.statusCode = statusCode;
			this.responseBody = responseBody;
			this.requestBody = requestBody;
			this.validationPassed = validationPassed;
			this.validationMessage = validationMessage;
			this.responseTimeValid = responseTimeValid;
			this.responseTimeMessage = responseTimeMessage;
		}

		@Override
		public String toString() {
			return "Test Case: " + testCaseDescription + "\n" + "URL: " + url + "\n" + "Type: " + requestType + "\n"
					+ "Status Code: " + statusCode + "\n" + "Validation Passed: " + validationPassed + "\n"
					+ "Validation Message: " + validationMessage + "\n" + "Response Time Valid: " + responseTimeValid
					+ "\n" + "Response Time Message: " + responseTimeMessage + "\n"
					+ (requestBody != null ? "Request Body: " + requestBody + "\n" : "") + "Response Body: "
					+ responseBody + "\n" + "====================================\n";
		}
	}

}
