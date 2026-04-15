package com.pack.chapter4;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.Arrays;

import com.definations.CucumberHooks;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pojos.BookingIdPojo;
import com.pojos.User;

import io.restassured.response.Response;

public class GetAllBookingIdUsingPojo {

	String baseUrl;
	String endPoint;
	String apiUrl;
	public static final ObjectMapper MAPPER = new ObjectMapper();
	
	public static void main(String[] args) throws JsonMappingException, JsonProcessingException {
		Response response;
		baseURI = "https://restful-booker.herokuapp.com";
		response = given().get("/booking").then().statusCode(200).log().all().extract().response();
		
		//deserialization - json stream to java object
		BookingIdPojo[] idList = MAPPER.readValue(response.asString(), BookingIdPojo[].class);
		
		System.out.println(Arrays.toString(idList));
	
	}
}
