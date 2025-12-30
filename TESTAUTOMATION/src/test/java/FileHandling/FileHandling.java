package FileHandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;

import org.testng.annotations.Test;

public class FileHandling {
	
	@Test
	public void createDir() {

	 File dir = new File("C:\\Users\\akilan-18633\\Pictures\\Screenshots\\binarydatas");

     // Create directory
     if (dir.mkdir()) {
         System.out.println("Directory created: " + dir.getName());
     } else {
         System.out.println("Directory already exists.");
     }

     // List files in the directory
     File[] files = dir.listFiles();
     if (files != null) {
         for (File file : files) {
             System.out.println("File: " + file.getName());
         }
     }

     // Delete directory
    if (dir.delete()) {
         System.out.println("Directory deleted: " + dir.getName());
     } else {
         System.out.println("Failed to delete directory.");
     } 
 }
	
	@Test
	public void fileHandle() {
		 String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\outputfiledata.txt";
		 int lineCount = 0;
		 
		 try (RandomAccessFile raf = new RandomAccessFile(new File(filePath), "r")) {
	            // Count lines
	            while (raf.readLine() != null) {
	                lineCount++;
	            }
	            System.out.println("Total number of lines: " + lineCount);

	            // Reset file pointer to the beginning of the file
	            raf.seek(0);

	            // Loop to read and print lines again
	            for (int i = 0; i < lineCount; i++) {
	                String line = raf.readLine();
	                if (line == null) {
	                    break; // End of file reached
	                }
	                System.out.println(line); // Print the line
	            }
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	    }
	
	@Test
	public void sampleFileHandling() {
		
		String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\outputfiledata.txt";
		try (RandomAccessFile raf = new RandomAccessFile(new File(filePath), "r")) {
            long fileLength = raf.length(); // Get the length of the file
            System.out.println(fileLength);
            long currentPosition = 0; // Initialize the position to the start of the file
            
            // Loop until we have read the entire file
            while (currentPosition < fileLength) {
                raf.seek(currentPosition); // Move to the current position
                String line = raf.readLine(); // Read the next line
                
                if (line == null) {
                    break; // End of file reached
                }
                
                System.out.println(line); // Print the line
                
                // Move the position to the next line
                currentPosition = raf.getFilePointer();
                System.out.println(currentPosition);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	
}
