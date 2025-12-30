package tests;

import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.JsonObject;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.Response;

public class PlayWrightTestAutomation {

	public static void main(String[] args) throws IOException {
		try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            BrowserContext context = browser.newContext();
            Page page = context.newPage();

            // Example URL and request object
            String apiUrl = "http://10.63.39.201:8181/RayMedi_HQ/rest/trans/priceupdate/get/cs-items";
          JsonObject requestBody = new JsonObject();
         requestBody.addProperty("Cookie", "JSESSIONID=96403A0B4AE813D12915BAABCA6C385E.jvm1;");

            // Send POST request
            Response response = page.navigate(apiUrl,  new Page.NavigateOptions().setReferer("POST"));
        
          

            // Handle response
            if (response.status() == 200) {
                System.out.println("Request successful!");
                System.out.println("Response body:");
                
             byte[] arr=    response.body();
             ObjectMapper obj = new ObjectMapper();
            JsonNode node =  obj.readTree(arr);
          System.out.println(node.toPrettyString());
                //System.out.println(response.body());
            } else {
                System.out.println("Request failed with status code: " + response.status());
            }

        } catch (PlaywrightException e) {
            System.err.println("PlaywrightException: " + e.getMessage());
        }

	}

}
