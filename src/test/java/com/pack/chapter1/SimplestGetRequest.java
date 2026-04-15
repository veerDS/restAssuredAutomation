package com.pack.chapter1;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class SimplestGetRequest {

	String baseUrl;
	String endPoint;
	String apiUrl;
	
	
	public static void main(String[] args) {
		Response response;
		baseURI = "https://restful-booker.herokuapp.com";
		response = given().get("/booking").then().statusCode(200).log().all().extract().response();
	}
}
