package com.definations;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class BoxCreateFolderAPISteps2 {
	Response response;

	@When("user configure OAuth2 with access token as {string}")
	public void userConfigureOAuth2WithAccessTokenAs(String accessToken) {
		requestSpecification = given().auth().oauth2(accessToken);
	}

	@When("user create new folder and put payload with name {string} and parent has id {string}")
	public void userCreateNewFolderAndPutPayloadWithNameAndParentHasId(String name, String id) {
		JSONObject smObject = new JSONObject();
		smObject.put("id", id);
		JSONObject payLoad = new JSONObject();
		payLoad.put("name", name);
		payLoad.put("parent", smObject);
		System.out.println(payLoad.toJSONString());

		requestSpecification = requestSpecification.body(payLoad.toJSONString());

	}

	@When("preform POST action in box for endpoint {string}")
	public void preformPOSTActionInBoxForEndpoint(String endpoint) {
		response = requestSpecification.when().post(endpoint);

	}

	@Then("verify statuscode for box createFolder is {int}")
	public void verifyStatuscodeForBoxCreateFolderIs(Integer code) {
		response.then().statusCode(code).log().all();
		//	response.asPrettyString();
	}


}
