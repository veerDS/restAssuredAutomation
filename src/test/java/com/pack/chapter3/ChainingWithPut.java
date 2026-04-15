package com.pack.chapter3;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ChainingWithPut {

	public static void main(String[] args) {
		baseURI = "https://reqres.in/api";
		String endPoint = "/users";
		Response response =
				given()
					.contentType(ContentType.JSON)
					.queryParam("page", 2)
				.when()
					.get(endPoint)
				.then()
					.assertThat()
					.statusCode(200)
					.body("data[4].first_name", Matchers.equalTo("George"))
					.log().all()
				.extract()
					.response();
		
		String firstName = response.path("data[4].first_name");
		System.out.println(firstName);
		
		HashMap<Object, Object> user = new JSONObject();
		user.put("name", firstName);
		user.put("job", "yash technologies");
		
		given()
		.contentType(ContentType.JSON)
		.body(user.toString())
	.when()
		.put(endPoint+"/2")
		.then()
		.log().all();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
