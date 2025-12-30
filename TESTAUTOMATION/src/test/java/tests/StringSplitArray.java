package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class StringSplitArray {

	public static void main(String[] args) throws FileNotFoundException {
		/*String s1="java string split method by javatpoint";  
		String[] words=s1.split("\\s");//splits the string based on whitespace  
		//using java foreach loop to print elements of string array  
		for(String w:words){  
		System.out.println(w);  */
		
		 String filePath = "C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\jsontext.txt";
     File f = new File(filePath);
	String uuid = 	java.util.UUID.randomUUID().toString();
		
		String a = "multipart/form-data; boundary=" + uuid;
		String arr = a.split("=")[1];
		
		StringBuffer buffer = new StringBuffer(arr);
	
		
		try (PrintWriter printWriter = new PrintWriter(filePath)) {
			printWriter.append("---" + buffer).append("\r\n");

			 printWriter.append("Content-Disposition: form-data; name=\"file\"; filename=\"" + f.getName() + "\"").append("\r\n");
			printWriter.append("Content-Type: application/octet-stream").append("\r\n");
			printWriter.append("\r\n").flush();
			printWriter.append("--" + buffer).append("\r\n")
			.flush();

		}
		System.out.println(buffer);  
		
	
	}

	}
