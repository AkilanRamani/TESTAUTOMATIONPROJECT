package JDBCAutomation;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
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

public class RestAssuredPostRequest {
	
	 private static final Logger logger = LogManager.getLogger(RestAssuredPostRequest.class);
	
	
	@Test 
	public void test1() {
		
		 logger.info("Starting the REST Assured POST request");
	        logger.debug("This is a DEBUG message");

	        try {
	            // Perform a POST request with Rest Assured
	            RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
	            String requestBody = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";

	            Response response = RestAssured.given()
	                    .header("Content-Type", "application/json")
	                    .body(requestBody)
	                    .log().all()  // Log the request details
	                    .post("/posts")
	                    .then()
	                    .log().all()  // Log the response details
	                    .extract().response();

	            // Log the response details
	            logger.info("Response Status Code: " + response.getStatusCode());
	            logger.info("Response Body of the Request: " + response.getBody().asString());

	        } catch (Exception e) {
	            logger.error("An error occurred during the POST request", e);
	        }
	    }
	
	@Test
	public void test2() {
		 String logFilePath = "logs/appTestRes.log";  // Log file path
	        String logPattern = "%d [%t] %-5p %c - %m%n"; 
	        
	        appendTheLoggerUsingFile(logFilePath ,logPattern);
	        
		
		logger.debug("Hello from Log4j 2");
		logger.debug("This is a Debug Message!");
		logger.info("This is an Info Message!");
		logger.error("And here comes the Error Message!", new RuntimeException("RunRunRun"));
		
		
	}
	

	@Test
	public void test211() {
		 String logFilePath = "logs/appTestResponse.log";  // Log file path
	        String logPattern = "%d [%t] %-5p %c - %m%n"; 
	        
	        rollingFileAppenderinJava( logPattern , logFilePath);
	        
		
		logger.debug("Hello from Log4j 2");
		logger.debug("This is a Debug Message!");
		logger.info("This is an Info Message!");
		logger.error("And here comes the Error Message!", new RuntimeException("RunRunRun"));
		
		
	}
	
	
	

	@Test
	public void test21() {
		initializeYourLogger("%d %p %c [%t] %m%n");
		logger.debug("Hello from Log4j 2");
		logger.debug("This is a Debug Message!");
		logger.info("This is an Info Message!");
		try {
			System.out.println(100/0);
		}
		catch(Exception e) {
            // to print stacktrace
			logger.error("Error Occured", e);
		}
		
	}
	

	@Test
	public void test21777() {
		initializeYourLoggerInConsoleAndFile("logs/app.log","%d %p %c [%t] %m%n");

		
		logger.debug("Hello from Log4j 2");
		logger.debug("This is a Debug Message!");
		logger.info("This is an Info Message!");
		try {
			System.out.println(100/0);
		}
		catch(Exception e) {
            // to print stacktrace
			logger.error("Error Occured", e);
		}
		
	}
	public static void initializeYourLogger(String pattern) {
		
		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(Level.DEBUG);
		// naming the logger configuration
		builder.setConfigurationName("DefaultLogger");

		// create a console appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("Console", "CONSOLE")
		                .addAttribute("target", ConsoleAppender.Target.SYSTEM_OUT);
		// add a layout like pattern, json etc
		appenderBuilder.add(builder.newLayout("PatternLayout")
		                .addAttribute("pattern", pattern));
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(Level.DEBUG);
		rootLogger.add(builder.newAppenderRef("Console"));

		builder.add(appenderBuilder);
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());
		
	}
	
	public static void appendTheLoggerUsingFile(String filename ,String pattern) {
		
		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(Level.DEBUG);
		builder.setConfigurationName("DefaultFileLogger");

		// set the pattern layout and pattern
		LayoutComponentBuilder layoutBuilder = builder.newLayout("PatternLayout")
		                .addAttribute("pattern", pattern);

		// create a file appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("LogToFile", "File")
		                .addAttribute("fileName", filename)
		                .add(layoutBuilder);

		builder.add(appenderBuilder);
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(Level.DEBUG); 
		
		rootLogger.add(builder.newAppenderRef("LogToFile"));
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());
		
	}
	
	@Test
	public void rollingFileAppenderinJava(String pattern , String fileName) {
		
		

		ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

		builder.setStatusLevel(Level.DEBUG);
		builder.setConfigurationName("DefaultRollingFileLogger");
		// specifying the pattern layout
		LayoutComponentBuilder layoutBuilder = builder.newLayout("PatternLayout")
		                .addAttribute("pattern", pattern);
		// specifying the policy for rolling file
		ComponentBuilder<?> triggeringPolicy = builder.newComponent("Policies")
		               .addComponent(builder.newComponent("SizeBasedTriggeringPolicy").addAttribute("size", "10MB"));

		// create a console appender
		AppenderComponentBuilder appenderBuilder = builder.newAppender("LogToRollingFile", "RollingFile")
		                .addAttribute("fileName", fileName)
		                .addAttribute("filePattern", fileName+"-%d{MM-dd-yy-HH-mm-ss}.log.")
		                .add(layoutBuilder)
		                .addComponent(triggeringPolicy);

		builder.add(appenderBuilder);
		RootLoggerComponentBuilder rootLogger = builder.newRootLogger(Level.DEBUG); 
		rootLogger.add(builder.newAppenderRef("LogToRollingFile"));
		builder.add(rootLogger);
		Configurator.reconfigure(builder.build());
	
	}
	
	public static void initializeYourLoggerInConsoleAndFile(String fileName, String pattern) {

        ConfigurationBuilder<BuiltConfiguration> builder = ConfigurationBuilderFactory.newConfigurationBuilder();

        builder.setStatusLevel(Level.DEBUG);
        builder.setConfigurationName("DefaultLogger");

        // create a console appender
        AppenderComponentBuilder appenderBuilder = builder.newAppender("Console", "CONSOLE").addAttribute("target",
                ConsoleAppender.Target.SYSTEM_OUT);
        appenderBuilder.add(builder.newLayout("PatternLayout")
                .addAttribute("pattern", pattern));
        RootLoggerComponentBuilder rootLogger = builder.newRootLogger(Level.DEBUG);
        rootLogger.add(builder.newAppenderRef("Console"));

        builder.add(appenderBuilder);

        // create a rolling file appender
        LayoutComponentBuilder layoutBuilder = builder.newLayout("PatternLayout")
                .addAttribute("pattern", pattern);
        ComponentBuilder<?> triggeringPolicy = builder.newComponent("Policies")
                .addComponent(builder.newComponent("SizeBasedTriggeringPolicy").addAttribute("size", "1KB"));
        appenderBuilder = builder.newAppender("LogToRollingFile", "RollingFile")
                .addAttribute("fileName", fileName)
                .addAttribute("filePattern", fileName+"-%d{MM-dd-yy-HH-mm-ss}.log.")
                .add(layoutBuilder)
                .addComponent(triggeringPolicy);
        builder.add(appenderBuilder);
        rootLogger.add(builder.newAppenderRef("LogToRollingFile"));
        builder.add(rootLogger);
        Configurator.reconfigure(builder.build());
    }
	
}



	

