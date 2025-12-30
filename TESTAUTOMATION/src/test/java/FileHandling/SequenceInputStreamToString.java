package FileHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.SequenceInputStream;
import java.util.Enumeration;
import java.util.Vector;

public class SequenceInputStreamToString {
	
	  public static String readMultipleFilesToString(String[] filePaths) throws IOException {
	        // Create a vector to hold the FileInputStreams
	        Vector<FileInputStream> streams = new Vector<>();

	        try {
	            // Add each FileInputStream to the vector
	            for (String filePath : filePaths) {
	                streams.add(new FileInputStream(filePath));
	            }

	            // Create an Enumeration from the vector
	            Enumeration<FileInputStream> e = streams.elements();

	            // Create a SequenceInputStream from the Enumeration
	            try (SequenceInputStream sis = new SequenceInputStream(e)) {
	                StringBuilder content = new StringBuilder();
	                int data;
	                
	                // Read the data from SequenceInputStream and append to StringBuilder
	                while ((data = sis.read()) != -1) {
	                    content.append((char) data);
	                }

	                // Return the complete string
	                return content.toString();
	            }
	        } finally {
	            // Ensure all streams are closed
	            for (FileInputStream fis : streams) {
	                fis.close();
	            }
	        }
	    }

	    public static void main(String[] args) {
	        try {
	            // Example file paths
	            String[] filePaths = {"C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\file1.txt", "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\file2.txt"};
	            
	            // Read the files and convert to a single string
	            String combinedContent = readMultipleFilesToString(filePaths);
	            
	            // Output the combined content
	            System.out.println("Combined Content:\n" + combinedContent);
	            
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

}
