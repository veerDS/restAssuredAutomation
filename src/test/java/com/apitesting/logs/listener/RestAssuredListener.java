package com.apitesting.logs.listener;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.cucumber.java.Scenario;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class RestAssuredListener implements Filter {
	
	Scenario scenario;
	public RestAssuredListener() {
		
	}
	
	public RestAssuredListener(Scenario sc) {
		this.scenario = sc;
	}

	private static final Logger logger = LogManager.getLogger(RestAssuredListener.class);

	@Override
	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {

		Response response = ctx.next(requestSpec, responseSpec);
		logger.info("my status code is " +response.getStatusCode());

		if(response.getStatusCode() >300){
		logger.info(
				"\n Method =>" + requestSpec.getMethod() + "\n URI => " + requestSpec.getURI() + "\n Request body => "
						+ requestSpec.getBody() + "\n Response body => " + response.getBody().prettyPrint());

		}
		
		if(scenario!=null) {
			if(response.getStatusCode() >300){
				scenario.log(
						"\n Method =>" + requestSpec.getMethod() + "\n URI => " + requestSpec.getURI() + "\n Request body => "
								+ requestSpec.getBody() + "\n Response body => " + response.getBody().prettyPrint());
			}
			
		}
		
		
		return response;
	}

}
