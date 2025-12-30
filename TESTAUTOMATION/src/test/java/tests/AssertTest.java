package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class AssertTest {
	
	@Test
	public void test() {
		
		String json = "{\r\n"
				+ "    \"status\": \"success\",\r\n"
				+ "    \"message\": \"Success\",\r\n"
				+ "    \"data\": [\r\n"
				+ "        {\r\n"
				+ "            \"outletId\": 101,\r\n"
				+ "            \"outletName\": \"ARUN SUPERMARKET\",\r\n"
				+ "            \"confirmation\": 0,\r\n"
				+ "            \"status\": 0,\r\n"
				+ "            \"sendOutlet\": 0,\r\n"
				+ "            \"areaName\": \"NA\",\r\n"
				+ "            \"vatAreaName\": \"CHENNAI\",\r\n"
				+ "            \"toolsConfig\": \"r6834\"\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"outletId\": 102,\r\n"
				+ "            \"outletName\": \"DHEVA SUPERMARKET\",\r\n"
				+ "            \"confirmation\": 0,\r\n"
				+ "            \"status\": 0,\r\n"
				+ "            \"sendOutlet\": 0,\r\n"
				+ "            \"areaName\": \"NA\",\r\n"
				+ "            \"vatAreaName\": \"CHENNAI\",\r\n"
				+ "            \"toolsConfig\": \"tools31\"\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "}";
		JsonPath jp = new JsonPath(json); 
		int o = (int)jp.get("data[0].outletId");
		
		Assert.assertEquals(101, o);
		
	}

}
