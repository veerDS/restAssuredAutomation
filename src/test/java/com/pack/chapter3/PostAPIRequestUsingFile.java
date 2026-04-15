package com.pack.chapter3;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

import com.utils.FileNameConstants;


import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import io.restassured.http.ContentType;
import io.restassured.response.Response;



public class PostAPIRequestUsingFile{
	
	public static void main(String[] args) {
		
		try {
			String postAPIRequestBody = FileUtils.readFileToString(new File(FileNameConstants.POST_API_REQUEST_BODY),"UTF-8");
			baseURI = "https://restful-booker.herokuapp.com";
			String endPoint = "/booking";
			Response response =
					given()
						.contentType(ContentType.JSON)
						.body(postAPIRequestBody)
					.when()
						.post(endPoint)
					.then()
						.assertThat()
						.statusCode(200)
						.log().all()
					.extract()
						.response();
		System.out.println("aaaaaaaaaaaaaaaaaaaa   "+response.path("booking.bookingdates.checkin"));
		
		
		int bookingId = response.path("bookingid");
		
//				given()
//					.contentType(ContentType.JSON)
//					.pathParam("bookingID", bookingId)
//					.baseUri(baseURI+endPoint)
//				.when()
//					.get("{bookingID}")
//				.then()
//					.assertThat()
//					.statusCode(200)
//					.log().all();
		endPoint = "/booking/"+bookingId;
		
		given()
		.contentType(ContentType.JSON)
	.when()
		.get(endPoint)
	.then()
		.assertThat()
		.statusCode(200)
		.log().all();
		
		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
