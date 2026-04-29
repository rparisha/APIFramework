package stepdefinitions;
import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;
import resources.ExtenetManager;
public class stepDefinitions extends Utils {
	
	static RequestSpecification res;
	static ResponseSpecification resspec;
	static Response response;
	 static String place_id;
	 
	 
	
	TestDataBuild data = new TestDataBuild();
	
	//First Scenario: Verify if place is being successfully added using AddPlaceAPI
		
	@Given("Add place payload {string} {string} {string}")
	public void add_place_payload(String name, String language, String address) throws IOException {
				
			
		 res =given().relaxedHTTPSValidation()
				 .spec(requestSpecification())
		.when()
		.body(data.addPlacePayLoad(name, language, address));	
		
	}

	@When("user calls {string} using {string} http request")
	public void user_calls_using_http_request(String resource, String method) {
		
		//Constructor will be called with the resource which you pass 
	
		APIResources resourceAPI = APIResources.valueOf(resource);
		System.out.println(resourceAPI.getResource());
		
		 resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		 
		 if(method.equalsIgnoreCase("POST"))
			 response = res.post(resourceAPI.getResource());
		 else if(method.equalsIgnoreCase("GET"))
		 response = res.get(resourceAPI.getResource());
	}
	
	@Then("the api call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
	    
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String expectedValue) {
	    
		 
		 Assert.assertEquals(getJsonPath(response, keyValue), expectedValue);
	}
	
	
	@Then("{string} in response is {string}")
	public void in_response_is(String keyValue, String expectedValue) {
	    // Write code here that turns the phrase above into concrete actions
		Assert.assertEquals(getJsonPath(response, keyValue), expectedValue);
	}

	
	@Then("Verify place_id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		
		place_id = getJsonPath(response, "place_id");
		System.out.println(place_id);
		
		res =given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_calls_using_http_request(resource, "GET");
		String actualName = getJsonPath(response, "name");
		
	
		Assert.assertEquals(actualName, expectedName);		
		
}
	//Second Scenario : Verify if DeletePlace functionality is working
	@Given("DeletePlace payload")
	public void delete_place_payload() throws IOException {
		
	
		res = given().spec(requestSpecification()).body(data.deletePayLoad(place_id));
		
	}

	
}
