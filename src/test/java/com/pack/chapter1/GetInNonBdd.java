package com.pack.chapter1;

import io.restassured.RestAssured;
import io.restassured.response.Response;


import org.junit.Assert;

public class GetInNonBdd {

	public static void main(String[] args) {
		Response response = RestAssured.get("https://restful-booker.herokuapp.com/booking");
		System.out.println(response.asPrettyString());
//		System.out.println("=======================================");
		System.out.println(response.asString());
//		System.out.println(response.getBody().asPrettyString());
		System.out.println(response.statusCode());
		Assert.assertTrue("Status Code is not correct", response.statusCode()==200);
		System.out.println("Total time taken is:-"+response.getTime()+" ms");
		System.out.println("Stattus Line is :-"+response.getStatusLine());
		System.out.println("Content Type header:- "+response.getHeader("content-type"));
	}
}
