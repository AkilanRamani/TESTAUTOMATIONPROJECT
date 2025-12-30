package JDBCAutomation;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;

import java.util.logging.SimpleFormatter;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.appender.ConsoleAppender;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder;
import org.apache.logging.log4j.core.config.builder.api.ComponentBuilder;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory;
import org.apache.logging.log4j.core.config.builder.api.LayoutComponentBuilder;
import org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder;
import org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class LoggerSetup {

	String fileContent = null;
	String responsecontent = null;

	private static final org.apache.logging.log4j.Logger logger = LogManager.getLogger(LoggerSetup.class);

	@Test
	public void RestAssuredLoggerExample() {
		Logger logger = LoggerSetup.getLogger();

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\csitems.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/priceupdate/get/cs-items").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/priceupdate/get/cs-items");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/trans/priceupdate/get/cs-items");
		logger.info("Request Body: " + fileContent);

		// Log the response details
		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	private String getAuth() {

		return "JSESSIONID=30266DC268B82F41ED690F88F37A37A3.jvm1;";
	}

	public static Logger getLogger() {
		System.out.println(LoggerSetup.class.getName());

		final Logger logger = Logger.getLogger(LoggerSetup.class.getName());
		try {

			FileHandler fileHandler = new FileHandler("app.log", true);
			fileHandler.setFormatter(new SimpleFormatter());

			ConsoleHandler consoleHandler = new ConsoleHandler();

			logger.addHandler(fileHandler);
			logger.addHandler(consoleHandler);

			logger.setLevel(Level.ALL);

		} catch (IOException e) {
			logger.log(Level.SEVERE, "Failed to initialize logger handler.", e);
		}

		return logger;

	}

	@Test
	public void configureLoggerForAPI() {

		Logger logger = configureLogger();

		logger.info("Starting the REST Assured POST request");

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savechangeselling.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/priceupdate/save").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/priceupdate/get/cs-items");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/trans/priceupdate/get/cs-items");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	private static Logger configureLogger() throws SecurityException {
		Logger logger = Logger.getLogger(LoggerSetup.class.getName());
		try {
			// Configure the logger to log to both console and a file
			ConsoleHandler consoleHandler = new ConsoleHandler();
			FileHandler fileHandler = new FileHandler(LogFileNameGenerator(), true); // Log to a file
			consoleHandler.setLevel(Level.ALL); // Log everything to the console
			fileHandler.setLevel(Level.ALL); // Log everything to the file

			// Set a simple formatter for the file handler
			SimpleFormatter simpleFormatter = new SimpleFormatter();
			fileHandler.setFormatter(simpleFormatter);

			// Add the handlers to the logger
			logger.addHandler(consoleHandler);
			logger.addHandler(fileHandler);

			// Set the logger level to ALL
			logger.setLevel(Level.ALL);

		} catch (IOException e) {
			logger.severe("Failed to configure logger: " + e.getMessage());
		}
		return logger;
	}

	public static String LogFileNameGenerator() {
		String baseName = "application";
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmssSSS");

		// Get the current date and time
		String currentDateTime = dateFormat.format(new Date());

		// Create the new file name with the date-time pattern and .log extension
		String newFileName = baseName + "_" + currentDateTime + ".log";
		return newFileName;

	}

	@Test
	public void loadLog4J2XMLFile() throws IOException {

		System.setProperty("log4j.configuration",
				new File("").getCanonicalPath() + File.separatorChar + "resources" + File.separatorChar + "log4j.xml");

		String log4j2ConfigFile = Paths
				.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\main\\resources\\log4j2.xml")
				.toString();

		// Configure Log4j2 using the specified configuration file
		Configurator.initialize("Log-Generation", log4j2ConfigFile);
		logger.info("Starting the REST Assured POST request");

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\conversionRequestData.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/itemconversion/save-hq?selectAll=0").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/itemconversion/save-hq?selectAll=0");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info(
				"Sending POST request to: " + RestAssured.baseURI + "/rest/trans/itemconversion/save-hq?selectAll=0");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void loadLog4J2JSONFile() throws IOException {

		System.setProperty("log4j.configuration", new File("").getCanonicalPath() + File.separatorChar + "resources"
				+ File.separatorChar + "log4j12.json");

		String log4j2ConfigFile = Paths
				.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\main\\resources\\log4j12.json")
				.toString();

		// Configure Log4j2 using the specified configuration file
		Configurator.initialize("Log-Generation", log4j2ConfigFile);
		logger.info("Starting the REST Assured POST request");

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\savechangeselling.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/priceupdate/save").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/priceupdate/get/cs-items");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/trans/priceupdate/get/cs-items");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void test1() {

		initializeYourLogger("%d %p %c [%t] %m%n");
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\conversionTypes.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/itemconversion/conversionTypes").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/itemconversion/conversionTypes");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/trans/itemconversion/conversionTypes");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void test2() {

		String logFilePath = "appTestRes1.log"; // Log file path
		String logPattern = "%d [%t] %-5p %c - %m%n";

		appendTheLoggerUsingFile(logFilePath, logPattern);
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\uomtypereqload.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/itemconversion/uomType").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/itemconversion/uomType");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/trans/itemconversion/uomType");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void test3() {

		String logFilePath = "appTestResLogger.log"; // Log file path
		String logPattern = "%d [%t] %-5p %c - %m%n";

		rollingFileAppenderinJava(logPattern, logFilePath);
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\raisesorequest.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[3024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/clusterportal/raiseso").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/clusterportal/raiseso");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/clusterportal/raiseso");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void test4() {

		String logFilePath = "appTestResLogger.log"; // Log file path
		String logPattern = "%d [%t] %-5p %c - %m%n";

		initializeYourLoggerInConsoleAndFile(logFilePath, logPattern);
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\purchaseOrderRequestBody.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[5024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/purchase/raisePO").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/purchase/raisePO");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/purchase/raisePO");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void loadLog4J2XLayoutMLFile() throws IOException {

		System.setProperty("log4j.configuration", new File("").getCanonicalPath() + File.separatorChar + "resources"
				+ File.separatorChar + "log4j22.xml");

		String log4j2ConfigFile = Paths
				.get("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\main\\resources\\log4j22.xml")
				.toString();

		// Configure Log4j2 using the specified configuration file
		Configurator.initialize("Log-Generation", log4j2ConfigFile);
		logger.info("Starting the REST Assured POST request");

		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\conversionRequestData.json";

		// Using try-with-resources to ensure the stream is closed automatically
		try (FileInputStream fis = new FileInputStream(filePath);
				BufferedInputStream bis = new BufferedInputStream(fis)) {
			byte[] buffer = new byte[1024]; // Buffer size of 1KB
			int bytesRead;

			while ((bytesRead = bis.read(buffer)) != -1) {
				fileContent = new String(buffer, 0, bytesRead);
				System.out.println(fileContent);

			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

		// Send POST request
		Response response = RestAssured.given().header("Content-Type", "application/json").header("Cookie", getAuth())
				.body(fileContent).when().post("/rest/trans/itemconversion/save-hq?selectAll=0").then()

				.extract().response();

		logger.info(RestAssured.baseURI + "/rest/trans/itemconversion/save-hq?selectAll=0");
		// Print response
		System.out.println("Response Body:");
		responsecontent = response.getBody().asString();
		System.out.println(responsecontent);

		// Log the request details
		logger.info(
				"Sending POST request to: " + RestAssured.baseURI + "/rest/trans/itemconversion/save-hq?selectAll=0");
		logger.info("Request Body: " + fileContent);

		logger.info("Response Status Code: " + response.getStatusCode());
		logger.info("Response Body: " + response.getBody().asString());

	}

	@Test
	public void log4jPropertiesFileLoading() throws IOException {

		System.setProperty("log4j.configuration", new File("").getCanonicalPath() + File.separatorChar + "resources"
				+ File.separatorChar + "log4j2.properties");

		logger.info("Starting the REST Assured POST request");
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\ponewitems.json";

		// Create a FileReader and BufferedReader to read the file
		try (FileReader fileReader = new FileReader(filePath);
				BufferedReader bufferedReader = new BufferedReader(fileReader)) {

			String line;
			StringBuffer sb = new StringBuffer();

			// Read the file line by line
			while ((line = bufferedReader.readLine()) != null) {
				logger.info("Read line: {}", line); // Log each line read
				sb.append(line).append("\n");
			}
			fileContent = sb.toString();
			System.out.println(fileContent);
			RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

			// Send POST request
			Response response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuth()).body(fileContent).when().post("/rest/purchaseEntry/newItems").then()

					.extract().response();

			logger.info(RestAssured.baseURI + "/rest/purchaseEntry/newItems");
			// Print response
			System.out.println("Response Body:");
			responsecontent = response.getBody().asString();
			System.out.println(responsecontent);

			// Log the request details
			logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/purchaseEntry/newItems");
			logger.info("Request Body: " + fileContent);

			logger.info("Response Status Code: " + response.getStatusCode());
			logger.info("Response Body: " + response.getBody().asString());

		} catch (IOException e) {
			logger.error("Error reading the file: {}", filePath, e); // Log any exceptions
		}
	}

	@Test
	public void log4jyamlFileLoading() throws IOException {

		System.setProperty("log4j.configuration",
				new File("").getCanonicalPath() + File.separatorChar + "resources" + File.separatorChar + "log4j2.yml");

		logger.info("Starting the REST Assured POST request");
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\ponewitems.json";

		// Create a FileReader and BufferedReader to read the file
		try (FileReader fileReader = new FileReader(filePath);
				BufferedReader bufferedReader = new BufferedReader(fileReader)) {

			String line;
			StringBuffer sb = new StringBuffer();

			// Read the file line by line
			while ((line = bufferedReader.readLine()) != null) {
				logger.info("Read line: {}", line); // Log each line read
				sb.append(line).append("\n");
			}
			fileContent = sb.toString();
			System.out.println(fileContent);
			RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ";

			// Send POST request
			Response response = RestAssured.given().header("Content-Type", "application/json")
					.header("Cookie", getAuth()).body(fileContent).when().post("/rest/purchaseEntry/newItems").then()

					.extract().response();

			logger.info(RestAssured.baseURI + "/rest/purchaseEntry/newItems");
			// Print response
			System.out.println("Response Body:");
			responsecontent = response.getBody().asString();
			System.out.println(responsecontent);

			// Log the request details
			logger.info("Sending POST request to: " + RestAssured.baseURI + "/rest/purchaseEntry/newItems");
			logger.info("Request Body: " + fileContent);

			logger.info("Response Status Code: " + response.getStatusCode());
			logger.info("Response Body: " + response.getBody().asString());

		} catch (IOException e) {
			logger.error("Error reading the file: {}", filePath, e); // Log any exceptions
		}
	}

	public static void initializeYourLogger(String pattern) {

		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(org.apache.logging.log4j.Level.DEBUG);
		// naming the logger configuration
		builder.setConfigurationName("DefaultLogger");

		// create a console appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("Console", "CONSOLE").addAttribute("target",
				ConsoleAppender.Target.SYSTEM_OUT);
		// add a layout like pattern, json etc
		appenderBuilder.add(builder.newLayout("PatternLayout").addAttribute("pattern", pattern));
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(org.apache.logging.log4j.Level.DEBUG);
		rootLogger.add(builder.newAppenderRef("Console"));

		builder.add(appenderBuilder);
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());

	}

	public static void appendTheLoggerUsingFile(String filename, String pattern) {

		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(org.apache.logging.log4j.Level.DEBUG);
		builder.setConfigurationName("DefaultFileLogger");

		// set the pattern layout and pattern
		LayoutComponentBuilder layoutBuilder = builder.newLayout("PatternLayout").addAttribute("pattern", pattern);

		// create a file appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("LogToFile", "File")
				.addAttribute("fileName", filename).add(layoutBuilder);

		builder.add(appenderBuilder);
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(org.apache.logging.log4j.Level.DEBUG);

		rootLogger.add(builder.newAppenderRef("LogToFile"));
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());

	}

	@Test
	public void rollingFileAppenderinJava(String pattern, String fileName) {

		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(org.apache.logging.log4j.Level.DEBUG);
		builder.setConfigurationName("DefaultRollingFileLogger");
		// specifying the pattern layout
		LayoutComponentBuilder layoutBuilder = builder.newLayout("PatternLayout").addAttribute("pattern", pattern);
		// specifying the policy for rolling file
		ComponentBuilder<?> triggeringPolicy = builder.newComponent("Policies")
				.addComponent(builder.newComponent("SizeBasedTriggeringPolicy").addAttribute("size", "10MB"));

		// create a console appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("LogToRollingFile", "RollingFile")
				.addAttribute("fileName", fileName)
				.addAttribute("filePattern", fileName + "-%d{MM-dd-yy-HH-mm-ss}.log.").add(layoutBuilder)
				.addComponent(triggeringPolicy);

		builder.add(appenderBuilder);
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(org.apache.logging.log4j.Level.DEBUG);
		rootLogger.add(builder.newAppenderRef("LogToRollingFile"));
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());

	}

	public static void initializeYourLoggerInConsoleAndFile(String fileName, String pattern) {

		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(org.apache.logging.log4j.Level.DEBUG);
		builder.setConfigurationName("DefaultLogger");

		// create a console appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("Console", "CONSOLE").addAttribute("target",
				ConsoleAppender.Target.SYSTEM_OUT);
		appenderBuilder.add(builder.newLayout("PatternLayout").addAttribute("pattern", pattern));
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(org.apache.logging.log4j.Level.DEBUG);
		rootLogger.add(builder.newAppenderRef("Console"));

		builder.add(appenderBuilder);

		// create a rolling file appender
		LayoutComponentBuilder layoutBuilder = builder.newLayout("PatternLayout").addAttribute("pattern", pattern);
		ComponentBuilder<?> triggeringPolicy = builder.newComponent("Policies")
				.addComponent(builder.newComponent("SizeBasedTriggeringPolicy").addAttribute("size", "10MB"));
		appenderBuilder = builder.newAppender("LogToRollingFile", "RollingFile").addAttribute("fileName", fileName)
				.addAttribute("filePattern", fileName + "-%d{MM-dd-yy-HH-mm-ss}.log.").add(layoutBuilder)
				.addComponent(triggeringPolicy);
		builder.add(appenderBuilder);
		rootLogger.add(builder.newAppenderRef("LogToRollingFile"));
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());
	}

}
