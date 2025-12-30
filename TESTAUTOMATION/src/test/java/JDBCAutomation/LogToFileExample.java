package JDBCAutomation;


import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import java.util.logging.Level;
public class LogToFileExample {

	private static final Logger logger = Logger.getLogger(LogToFileExample.class.getName());

    public static void main(String[] args) {
        try {
            // Create a FileHandler that writes log messages to a file
            FileHandler fileHandler = new FileHandler("app.log", true);  // 'true' enables appending to the file
            fileHandler.setFormatter(new SimpleFormatter());  // Use SimpleFormatter for plain text formatting

            // Add the file handler to the logger
            logger.addHandler(fileHandler);

            // Set logger level to log all messages (from FINEST to SEVERE)
            logger.setLevel(Level.ALL);
            
            LogToFileExample.class.getName();
            // Log messages at different levels
            logger.severe("Severe level log");
            logger.warning("Warning level log");
            logger.info("Info level log");
            logger.config("Config level log");
            logger.fine("Fine level log");
            logger.finer("Finer level log");
            logger.finest("Finest level log");

        } catch (IOException e) {
            logger.severe("Error occurred while setting up logger: " + e.getMessage());
        }
}
}
