package PerformanceTestAutomation;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class csvRead {
	
	   private static List<String[]> readCSV(String filePath) {
	
	 List<String[]> data = new ArrayList<>();

     try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
         String headerLine = br.readLine(); // Read and skip the header
         System.out.println("CSV Header: " + headerLine); // Debug print for header

         // Using lines() to handle each line explicitly
         br.lines().forEach(line -> {
             line = line.trim(); // Trim whitespace around each line
             System.out.println("Reading line: " + line); // Print each line to debug
             if (!line.isEmpty()) {
                 String[] values = line.split(","); // Adjust split for comma-separated values
                 for (int i = 0; i < values.length; i++) {
                     values[i] = values[i].trim(); // Remove whitespace for each cell
                 }
                 data.add(values); // Add parsed row to data list
             }
         });
     } catch (IOException e) {
         e.printStackTrace();
     }

     System.out.println("Total rows read (excluding header): " + data.size());
     return data;
 }

 public static void main(String[] args) {
     String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\src\\test\\java\\PerformanceTestAutomation\\commoncp.csv"; // Update with correct path
     List<String[]> rows = readCSV(filePath);

     System.out.println("CSV Content:");
     for (String[] row : rows) {
         for (String value : row) {
             System.out.print(value + " ");
         }
         System.out.println();
     }
 }

}

