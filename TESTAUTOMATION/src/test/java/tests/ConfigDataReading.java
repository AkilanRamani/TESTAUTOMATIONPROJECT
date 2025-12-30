package tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigDataReading {

	public static void main(String[] args) {
		Properties prop = new Properties();
        InputStream input = null;

        try {
            // Load the properties file
            input = new FileInputStream("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\config.properties");
            prop.load(input);

            // Get the property values
            String baseURL = prop.getProperty("baseURI");
            

            // Display the property values
            System.out.println("BSE URL : " + baseURL);
           

        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            // Close the input stream
            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

	}

}
