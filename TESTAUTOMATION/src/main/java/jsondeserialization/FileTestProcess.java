package jsondeserialization;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJODESERIALIZATION.ListUsersPOJO;

public class FileTestProcess {
	
	static String a;

	@Test
	public void test() throws StreamReadException, DatabindException, IOException {

		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
		ObjectMapper mapper = new ObjectMapper();
		ListUsersPOJO pojo = mapper.readValue(file, ListUsersPOJO.class);
	 a = pojo.toString();
		System.out.println("The Obj Representation of an Object is : " + FileTestProcess.getdata());
	
		

	}
	
	public static String getdata() {
		return a;
	}
}
