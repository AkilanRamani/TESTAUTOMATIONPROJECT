package tests;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class CSVToByteArrayExample {

	
	 public static void main(String[] args) {
	   // Replace with your CSV file path
		String csvFilePath ="C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\commoncp.csv";
       try {
           // Step 1: Read CSV file content into byte array
           byte[] fileBytes = convertFileToByteArray(csvFilePath);

           // Step 2: Use fileBytes as needed (e.g., send over network, store in database, etc.)
           System.out.println("CSV file converted to byte array successfully. Byte array length: " + fileBytes.length);

       } catch (IOException e) {
           e.printStackTrace();
       }
   }

   // Method to convert file to byte array
   private static byte[] convertFileToByteArray(String filePath) throws IOException {
       File file = new File(filePath);
       long fileSize = file.length();
       byte[] fileBytes = new byte[(int) fileSize];

       try (FileInputStream fis = new FileInputStream(file)) {
           // Read file content into byte array
           fis.read(fileBytes);
       }

       return fileBytes;
   }
}
