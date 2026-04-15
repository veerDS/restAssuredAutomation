package com.pack.chapter1;

import static io.restassured.RestAssured.*;

import io.restassured.response.Response;

public class ClassOne {
	String baseUrl;
	String endPoint;
	String apiUrl;
	
	
	public static void main(String[] args) {
		Response response;
		baseURI = "https://reqres.in";
		given().get("/api/users?page=2").then().statusCode(200).log().all();
	}

}
