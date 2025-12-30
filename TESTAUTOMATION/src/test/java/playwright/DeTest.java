package playwright;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJODESERIALIZATION.DataPojo;
import POJODESERIALIZATION.ListUsersPOJO;
import POJODESERIALIZATION.Product;
import io.restassured.RestAssured;

public class DeTest {

	@Test
	public void DeserTest() throws StreamReadException, DatabindException, IOException {

		/*RestAssured.baseURI = "https://reqres.in/api/users?page=2";
		ListUsersPOJO pojo = RestAssured.given().when().get().as(ListUsersPOJO.class);
		System.out.println("List" + pojo.getData());
		List<DataPojo> list = pojo.getData();
		for (int i = 0; i < list.size(); i++) {
			System.out.println("This is my " + i + "element" + list.get(i)); */
		
		
		File file = new File("C:\\Users\\akilan-18633\\Desktop\\WorkSpace\\TESTAUTOMATION\\data\\responsedata.json");
		ObjectMapper mapper = new ObjectMapper();
		Product prod = mapper.readValue(file, Product.class);
		System.out.println(prod);
		
		
			

		}

	}

