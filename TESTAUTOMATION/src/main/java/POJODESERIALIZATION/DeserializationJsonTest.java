package POJODESERIALIZATION;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;



public class DeserializationJsonTest {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		
		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
		ObjectMapper objectMapper1 = new ObjectMapper();
		ListUsersPOJO proddetails = objectMapper1.readValue(file, ListUsersPOJO.class);
		
		System.out.println(proddetails);
		}

}
