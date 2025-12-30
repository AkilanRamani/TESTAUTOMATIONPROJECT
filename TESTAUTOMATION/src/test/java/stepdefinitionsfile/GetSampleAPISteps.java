package stepdefinitionsfile;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetSampleAPISteps {
	
	  private String endpoint;
	    private Response response;

	 @Given("I have the API endpoint {string}")
	    public void i_have_the_api_endpoint(String url) {
	        endpoint = url;
	    }

	    @When("I send a GET request to the endpoint")
	    public void i_send_a_get_request_to_the_endpoint() {
	        response = given().get(endpoint);
	    }

	    @Then("the response status code should be {int}")
	    public void the_response_status_code_should_be(int statusCode) {
	        response.then().statusCode(statusCode);
	    }

	    @Then("the response body should contain {string}")
	    public void the_response_body_should_contain(String key) {
	        response.then().body("$", hasKey(key));
	       System.out.println( response.body().asPrettyString());
	    }

}
