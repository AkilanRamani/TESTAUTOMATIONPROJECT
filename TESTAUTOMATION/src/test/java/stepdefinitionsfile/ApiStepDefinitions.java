package stepdefinitionsfile;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class ApiStepDefinitions {
	
	 private Response response;

	    @Given("the user is authenticated")
	    public void theUserIsAuthenticated() {
	        // Authentication setup, if required. Can include OAuth, token generation, etc.
	        RestAssured.baseURI = "https://reqres.in";
	    }

	    @When("the user sends a GET request to {string}")
	    public void theUserSendsGETRequest(String endpoint) {
	        response = given()
	                    .header("Content-Type", "application/json")
	                    .when()
	                    .get(endpoint)
	                    .then()
	                    .extract()
	                    .response();
	    }

	    @Then("the status code is {int}")
	    public void theStatusCodeIs(int expectedStatusCode) {
	        assertEquals(expectedStatusCode, response.getStatusCode(), "Status Code Mismatch!");
	    }

	    @Then("the response contains {string} with value {string}")
	    public void theResponseContainsKeyWithValue(String key, String expectedValue) {
	        response.then().body(key, equalTo(expectedValue));
	    }
	

}
