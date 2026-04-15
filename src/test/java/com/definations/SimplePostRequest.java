package com.definations;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;

import org.json.simple.JSONObject;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
//import com.pojo.User;
import com.pojos.User;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

public class SimplePostRequest {

//	Response response;
//	{
//		this.response = Cucumber
//	}
	public static final ObjectMapper MAPPER = new ObjectMapper();
	
	@When("user configure header {string} with value {string}")
	public void userConfigureHeaderWithValue(String name, String value) {
	//	requestSpecification = given().header(name, value);
		if(name.equals("Content-Type,accept") && value.equals("application/json")) {
			requestSpecification = given().
					contentType(ContentType.JSON).
					accept(ContentType.JSON);
		}else if(name.equals("Content-Type") && value.equals("application/json")) {
			requestSpecification = given().
					contentType(ContentType.JSON);
		}
		
	}
	
	@When("user create new user and put payload with name {string} and job {string}")
	public void userCreateNewUserWithNameAndJob(String name, String job) {
		JSONObject payLoad = new JSONObject();
		payLoad.put("name", name);
		payLoad.put("job", job);
		System.out.println(payLoad.toJSONString());
		
		requestSpecification= requestSpecification.body(payLoad.toJSONString());
	}

	@When("preforms POST action for endpoint {string}")
	public void iPreformPOSTActionForEndpoint(String endpoint) {
		CucumberHooks.response = requestSpecification.when().post(endpoint);
	}

	@Then("verify statuscode is {int}")
	public void verifyStatuscodeIs(Integer code) {
		CucumberHooks.validateResponse = CucumberHooks.response.then().assertThat().statusCode(code).log().all();
	}
	
	//serialization using json api
	@When("user create new user and put payload with name {string} and job {string} with jackson api")
	public void userCreateNewUserAndPutPayloadWithNameAndJobWithJacksonApi(String name, String job) throws JsonProcessingException {
	  User user  = new User();
	  user.setId("77");
	  user.setName(name);
	  user.setJob(job);
	  
	  String payLoad = MAPPER.writeValueAsString(user);
	  requestSpecification= requestSpecification.body(payLoad);
	}

	@Then("verify response is of type user")
	public void verifyResponseIsOfTypeUser() throws JsonMappingException, JsonProcessingException {
		User user1 = MAPPER.readValue(CucumberHooks.response.asString(), User.class);
//	  User user = CucumberHooks.response.as(User.class);
	  System.out.println("aaaaa  "+user1.getId());
	  System.out.println(user1.getName());
	  System.out.println(user1.getJob());
	}
}

//serialization is a process of converting object into data streamm

//de-serialization is a process of converting dat stream into object











