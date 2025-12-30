package tests;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileToString {

	public static void main(String[] args) {
		StringBuffer content = new StringBuffer();
        try (FileReader reader = new FileReader("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\test.txt");
             BufferedReader bufferedReader = new BufferedReader(reader)) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                content.append(line).append(System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Output the content
        System.out.println(content.toString());
	}

}
 
