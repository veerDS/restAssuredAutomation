package com.pack.chapter1;



import org.junit.Assert;

import static io.restassured.RestAssured.given;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class GetAPIRequest {
	
	public static void main(String[] args) {
		getAllBookings();
	}

	public static void getAllBookings() {
		
		Response response =
				given()
					.contentType(ContentType.JSON)
					.baseUri("https://restful-booker.herokuapp.com/booking")
				.when()
					.get()
				.then()
					.assertThat()
					.statusCode(200)
					.statusLine("HTTP/1.1 200 OK")
					.header("Content-Type", "application/json; charset=utf-8")
					.log().all()
				.extract()
					.response();
		
		Assert.assertTrue("FAIL", response.getBody().asString().contains("bookingid"));
		
		
		RequestSpecification reqSpec= new RequestSpecBuilder()
				.setBaseUri("https://restful-booker.herokuapp.com/booking")
				.addCookie("adajskla54654")
				.setContentType("application/json")
				.build();
		
		ResponseSpecification resSpec=new ResponseSpecBuilder()
				.expectStatusCode(200)
				.expectStatusLine("HTTP/1.1 200 OK")
				.expectHeader("Content-Type", "application/json; charset=utf-8")
				.expectCookie("XRRF")
				.build();
		
		
		given()
		.spec(reqSpec)
		.when()
		.get("")
		.then().spec(resSpec);
		
		
		//h3[text()='Backhoe Loaders']//..//span
		
	}

}
