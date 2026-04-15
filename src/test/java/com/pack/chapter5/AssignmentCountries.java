package com.pack.chapter5;

import static org.hamcrest.Matchers.equalTo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.apitesting.logs.listener.RestAssuredListener;
import com.utils.FileNameConstants;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AssignmentCountries {
	
	private static final Logger logger = LogManager.getLogger(EndToEndAPITest.class);

	public static void main(String[] args){

		logger.info("AssignmentCountries test execution started...");

		try {
			String countryCitiesReqBody = FileUtils.readFileToString(new File(FileNameConstants.COUNTRY_CITIES_POST_REQUEST_BODY),"UTF-8");
			baseURI = "https://countriesnow.space/api/v0.1/countries";

			// post api call
			Response response = RestAssured
					.given()
						.log().all()
						.contentType(ContentType.JSON)
						.when()
						.get("states")
					.then()
						.assertThat()
						.statusCode(200)
						.log().all()
					.extract()
						.response();

			logger.info("aaaaaaaaaaaaaaaaaaaaaa  "+response.asString());
			
			String countryName = response.path("data[99].name");
			System.out.println("countryName Id : " + countryName);
			String body = "{\n\"country\":\"India\"\n}";
//
//			// get api call
			RestAssured
				.given()
					.filter(new RestAssuredListener())
					.contentType(ContentType.JSON)
					.body(body)
				.when()
					.post("states")
				.then()
					.assertThat()
					.statusCode(200);

	

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logger.info("AssignmentCountries test execution ended...");

	}
}
