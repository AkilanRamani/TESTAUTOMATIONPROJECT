package tests;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class OutputStreamWriterExample {
	
	 public static void main(String[] args) throws IOException {
	
	String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\mfile.txt";

    // Create FileOutputStream
    FileOutputStream fileOutputStream = new FileOutputStream(filePath);

    // Create OutputStreamWriter with UTF-8 encoding
    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, "UTF-8");

    // Create BufferedWriter for efficient writing
    BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);

    try {
        // Write content to the file
        bufferedWriter.write("Hello, UTF-8 encoded content!");
        bufferedWriter.newLine(); // Write a new line

        // You can continue writing more content as needed
        bufferedWriter.write("This is another line.");

        // Flush the writer to ensure all data is written to the underlying stream
        bufferedWriter.flush();

        System.out.println("Content successfully written to " + filePath);
    } finally {
        // Close resources in reverse order of creation
        if (bufferedWriter != null) {
            bufferedWriter.close();
        }
        if (outputStreamWriter != null) {
            outputStreamWriter.close();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
    }
}
}
