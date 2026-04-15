package com.definations;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import com.apitesting.logs.listener.RestAssuredListener;
import com.utils.FileNameConstants;

import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class Chapter5EndToEndFeatureSteps {

	String postAPIRequestBody, tokenAPIRequestBody, patchAPIRequestBody;
	Response response, tokenAPIResponse;
	int bookingId;
	String token;
	
	
	
	
	@Given("user loads the postAPIRequestBody, tokenAPIRequestBody, patchAPIRequestBody files")
	public void userLoadsThePostAPIRequestBodyTokenAPIRequestBodyPatchAPIRequestBodyFiles() throws IOException {
		postAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_API_REQUEST_BODY),"UTF-8");
		tokenAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.TOKEN_API_REQUEST_BODY),"UTF-8");
		patchAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.PATCH_API_REQUEST_BODY),"UTF-8");
	}
	
	@When("user does POST request to create new booking")
	public void userDoesPOSTRequestToCreateNewBooking() {
		response = given()
		.filter(new RestAssuredListener(CucumberHooks.scenario))
		.contentType(ContentType.JSON).body(postAPIRequestBody)
		.baseUri("https://restful-booker.herokuapp.com/booking")
	.when()
		.post()
	.then()
		.assertThat()
		.statusCode(200)
	.extract()
		.response();

	}
	
	@Then("user takes bookingID from booking response")
	public void userTakesBookingIDFromBookingResponse() {
		bookingId = response.path("bookingid");
		System.out.println("Booking Id : " + bookingId);

	}
	
	@When("user does POST request to generate new token")
	public void userDoesPOSTRequestToGenerateNewToken() {
		tokenAPIResponse = given()
					.filter(new RestAssuredListener(CucumberHooks.scenario))
					.contentType(ContentType.JSON)
					.body(tokenAPIRequestBody)
					.baseUri("https://restful-booker.herokuapp.com/auth")
				.when()
					.post()
				.then()
					.assertThat()
					.statusCode(200)
				.extract()
					.response();

	}
	
	@Then("user stores tokenID from response")
	public void userStoresTokenIDFromResponse() {
		token = tokenAPIResponse.path("token");
		System.out.println("Token Id : " + token);

	}
	
	@When("user does PATCH request to modify the booking")
	public void userDoesPATCHRequestToModifyTheBooking() {
		given()
		.filter(new RestAssuredListener(CucumberHooks.scenario))
		.contentType(ContentType.JSON)
		.body(patchAPIRequestBody)
		.header("Cookie", "token=" + token)
		.baseUri("https://restful-booker.herokuapp.com/booking")
	.when()
		.patch("/{bookingId}", bookingId)
	.then()
		.assertThat()
		.statusCode(200)
		.body("firstname", equalTo("yash@magarpattaoffice"));

		
	}
	@When("user does DELETE request to delete the created booking")
	public void userDoesDELETERequestToDeleteTheCreatedBooking() {
		given()
			.filter(new RestAssuredListener(CucumberHooks.scenario))
			.contentType(ContentType.JSON)
			.header("Cookie", "token=" + token)
			.pathParam("bookingID", bookingId)
			.baseUri("https://restful-booker.herokuapp.com/booking")
		.when()
			.delete("{bookingID}")
		.then()
			.assertThat()
			.statusCode(201)
			.log().all();

	}
}
