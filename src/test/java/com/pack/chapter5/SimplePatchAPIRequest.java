package com.pack.chapter5;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.hamcrest.Matchers;
import org.json.simple.JSONObject;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class SimplePatchAPIRequest {

public static void main(String[] args) {
		

		//prepare request body
		//JSONobjects child class of HashMap 
				HashMap<Object, Object> user = new JSONObject();
				user.put("name", "yash tech");
				user.put("job", "se");


				baseURI = "https://reqres.in/api/users/2";
//				String endPoint = "/booking";
				Response response =
								given()
									.contentType(ContentType.JSON)
									.body(user.toString())
									.log().all()                                                     
								.when()
									.patch()
								.then()
									.assertThat()
//									.log().ifValidationFails()
									.statusCode(200)
									.log().all()
								.extract()
									.response();
	}
}
