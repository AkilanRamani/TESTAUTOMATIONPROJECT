package tests;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileTestClass {
	  public static void main(String[] args) {
	
	String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\offer.json";

    try {
        // Read file content into byte array
        byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));

        // Convert byte array to string using UTF-8 encoding
        String fileContent = new String(fileBytes, StandardCharsets.UTF_8);

        // Print the content of the file as string
        System.out.println("File content:");
        System.out.println(fileContent);
    } catch (IOException e) {
        e.printStackTrace();
    }

}
}