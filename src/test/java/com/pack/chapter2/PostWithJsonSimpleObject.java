package com.pack.chapter2;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PostWithJsonSimpleObject {

	public static void main(String[] args) {
		
//		RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
		//prepare request body
		//JSONobjects child class of HashMap 
				HashMap<Object, Object> booking = new JSONObject();
				HashMap<Object, Object> bookingDates = new JSONObject();
				
				booking.put("firstname", "yashians");
				booking.put("lastname", "@pune");
				booking.put("totalprice", 1000);
				booking.put("depositpaid", true);
				booking.put("additionalneeds", "breakfast");
				booking.put("bookingdates", bookingDates);
				
				bookingDates.put("checkin", "2024-03-25");
				bookingDates.put("checkout", "2024-03-30");
				
				baseURI = "https://restful-booker.herokuapp.com";
				String endPoint = "/booking";
				Response response =
								given()
									.contentType(ContentType.JSON)
									.body(booking.toString())
									.log().headers()                                                     
								.when()
									.post(endPoint)
								.then()
									.assertThat()
//									.log().ifValidationFails()
									.statusCode(200)
									.body("booking.firstname", Matchers.equalTo("yashians"))
									.body("booking.totalprice", Matchers.equalTo(1000))
									.body("booking.bookingdates.checkin", Matchers.equalTo("2024-03-25"))
									.log().all()
								.extract()
									.response();
	}
}
