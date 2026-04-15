package com.definations;

import static io.restassured.RestAssured.*;

import org.junit.Assert;

//import com.pojo.AllUsers;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

//import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class MostSimpleGetRequest {

	String baseUrl;
	String endPoint;
	String apiUrl;
	Response response;
	
		@Given("user has base url {string}")
		public void userHasBaseUrl(String baseUrl) {
			this.baseUrl = baseUrl;
			baseURI = baseUrl;
		}

		@Given("endpoint for getting user list is {string}")
		public void endpointForGettingUserListIs(String endPoint) {
			apiUrl = baseUrl + endPoint;
			System.out.println(apiUrl);
			
		}

		@When("user consumes the GET request")
		public void userConsumesTheGETRequest() {
			response = get(apiUrl);
			System.out.println(response.asPrettyString());
			System.out.println("=======================================");
			System.out.println(response.asString());
			
		}

		@Then("status code is {int}")
		public void statusCodeIs(Integer int1) {
			System.out.println(response.statusCode());
			Assert.assertTrue("Status Code is not correct", response.statusCode()==int1);
			System.out.println("Total time taken is:-"+response.getTime()+" ms");
			System.out.println("Stattus Line is :-"+response.getStatusLine());
			System.out.println("Content Type header:- "+response.getHeader("content-type"));
			
		}
		
		@Then("verify statuscode is {int} for {string} request and endpoint {string}")
		public void verifyStatuscodeIsForRequestAndEndpoint(Integer code, String reqType, String endPoint) {
			
			//given() is a method in RestAssured class which returns RequestSpecification interface object.
			//then() method and statusCode() method  and body() method returns ValidatableResponse interface object.
			given().get(endPoint).then().statusCode(code);

			
		}
		
		@Then("verify body at {string} is equal to {string} for endpoint {string}")
		public void verifyBodyAtIsEqualToForEndpoint(String body, String result, String endpoint) {
			//equalTo() static method is from Matchers class
		 given().
		 get(endpoint).
		 then().
		 statusCode(200).
		 body(body, equalTo(Integer.valueOf(result)));		//data[1].id =8
		}

		@Then("body at {string} has items {string} and {string} for endpoint {string}")
		public void bodyAtHasItemsAndForEndpoint(String body, String item1, String item2, String endpoint) {
			//then() method and statusCode() method  and body() method returns ValidatableResponse interface object.
			given().
			 get(endpoint).
			 then().
			 statusCode(200).
			 body(body, hasItems(Integer.valueOf(item1),Integer.valueOf(item2)));		//data.id(7,8)
		}

		@Then("log all results for endpoint {string}")
		public void logAllResultsForEndpoint(String endpoint) {
			//then() method and statusCode() method  and body() method returns ValidatableResponse interface object.
			given().
			 get(endpoint).
			 then().
			 log().all();
		}
		
		@Then("verify response is of type AllUsers")
		public void verifyResponseIsOfTypeAllUsers() {
//		   AllUsers au =  given().get("/api/users?page=2").as(AllUsers.class);
//		   System.out.println("aaaaa  "+au);
		}
		
	}


