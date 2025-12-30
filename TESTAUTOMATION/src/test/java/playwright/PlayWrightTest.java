package playwright;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.HttpHeader;
import com.microsoft.playwright.options.RequestOptions;

import POJODESERIALIZATION.Product;

public class PlayWrightTest {

	Playwright playwright;
	APIRequest request;
	static APIRequestContext requestContext;
	static boolean resval;
	static int statusCode;
	static String jsonPrettyResponse;
	static JsonNode postJsonResponse;
	static APIResponse apiResponse;
	static String jsonrequestBody;
	static String headername;
	static String headervalue;
	static HashMap<Object, Object> mpMaps;
	

	@BeforeTest
	public void setup() {
		playwright = Playwright.create();
		request = playwright.request();
		requestContext = request.newContext();
	}

	
	@Test
	public void getHeadersTest() {
		apiResponse = requestContext.get("http://10.63.39.201:8181/RayMedi_HQ/rest/itemmaster/bulkupdate/getsupplier",
				RequestOptions.create().setHeader("Cookie", "JSESSIONID=B62F1726A1EB75236348C5FD3457E402.jvm1;"));
		int statusCode = apiResponse.status();
		System.out.println("response status code: " + statusCode);
		Assert.assertEquals(statusCode, 200);

		// using map:
		// Map<String, String> headersMap = apiResponse.headers();

		List<HttpHeader> headersList = apiResponse.headersArray();

		HashMap<Object, String> mp = new HashMap<Object, String>();
		HashMap<Object, String> mp1 = new HashMap<Object, String>();
		mpMaps = new HashMap<Object, Object>();

		boolean b = headersList.isEmpty(); // false
		int len = headersList.size();
		
		// System.out.println(len);

		if (!b) { // true 

			for (int i = 0; i < len; i++) {
				HttpHeader test = headersList.get(i);

				headername = test.name;
				headervalue = test.value;
				mp.put("Key name is ", headername);
				mp1.put(" Value name is ", headervalue);

				 mpMaps = new HashMap<Object, Object>();
				mpMaps.put(" Key Name is ", mp);
				mpMaps.put(" value Name is", mp1);
				
				System.out.println("The key and value pair is :" + mpMaps.toString());


	}
		}
	}
	
	
	
}
