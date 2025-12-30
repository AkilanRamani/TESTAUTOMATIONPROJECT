package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TestLoad {
	RequestSpecification httpRequest=null;
	
	@BeforeTest
	public void loadCommonDetails() {
	httpRequest = RestAssured.given();
	
		String authKey = getCookieID();
		httpRequest =	httpRequest.header("Cookie", authKey);
	
		
		
	}
	
	@Test
	public void getDetails() {
		
		RestAssured.baseURI = "http://10.63.39.201:8181/RayMedi_HQ/rest/offer/";
	 httpRequest = RestAssured.given();
		Response res = httpRequest.request(Method.GET, "outlet-specific?offerId=0&process=outletspecific");
		System.out.println(res.asPrettyString());
		
	}
	

	public String getCookieID() {
		return "JSESSIONID=9E701502755870A6DC10BB623FC0DD60.jvm1; ";

	}


}
