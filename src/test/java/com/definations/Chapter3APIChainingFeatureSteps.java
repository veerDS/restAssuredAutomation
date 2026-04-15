package com.definations;

import static io.restassured.RestAssured.requestSpecification;
import static io.restassured.RestAssured.baseURI;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;

import com.apitesting.logs.listener.RestAssuredListener;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class Chapter3APIChainingFeatureSteps {
	Response response;
	int bookingId;

	@When("user create new booking with following payload and attaches to the request body:")
	public void createPayload(DataTable dataTable) {
		List<Map<String,String>> dataList = dataTable.asMaps();

		//prepare request body
		//JSONobjects child class of HashMap 
		HashMap<Object, Object> booking = new JSONObject();
		HashMap<Object, Object> bookingDates = new JSONObject();
		for(Map<String,String> row:dataList){
			booking.put("firstname", row.get("firstname"));
			booking.put("lastname", row.get("lastname"));
			booking.put("totalprice", row.get("totalprice"));
			booking.put("depositpaid", row.get("depositpaid"));
			booking.put("additionalneeds", row.get("additionalneeds"));
			booking.put("bookingdates", bookingDates);

			bookingDates.put("checkin", row.get("checkin"));
			bookingDates.put("checkout", row.get("checkout"));
		}


		requestSpecification= requestSpecification.body(booking.toString())
				.filter(new RestAssuredListener(CucumberHooks.scenario));
	}

	@Then("verify booking API response body  at {string} is equal to {string} value {string}")
	public void verifyBookingAPIResponseBody(String body, String responseType, String value) {
		if(responseType.equals("string"))
			CucumberHooks.validateResponse.body(body, Matchers.equalTo(value));
		if(responseType.equals("int"))
			CucumberHooks.validateResponse.body(body, Matchers.equalTo(Integer.parseInt(value)));
	}


	@When("user gets the booking ID from the response")
	public void getbookingId() {
		bookingId = CucumberHooks.response.path("bookingid");
	}

	@When("user sets the path parameter {string} with value {string} for endpoint {string}")
	public void setPathParameter(String paramName, String value, String endPoint) {
		
		requestSpecification= requestSpecification.pathParam(paramName, bookingId)
				.baseUri(baseURI+endPoint);
	}

	@When("performs GET request  for endpoint {string} and parameter {string}")
	public void performsGetRequestForEndpointAndParameter(String endPoint, String paramName) {
		CucumberHooks.response = requestSpecification.when().get("{bookingID}");
	}


	@Then("log complete response")
	public void logCompleteResponse() {
		CucumberHooks.response.then().log().all();
	}

}
