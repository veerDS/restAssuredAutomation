package com.pack.chapter4;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pojos.Booking;
import com.pojos.BookingDates;
import com.utils.FileNameConstants;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
//import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class PostAPIRequestUsingPojos {


	 public static void main(String[] args) throws ParseException {

		try {
			//
			String jsonSchema = FileUtils.readFileToString(new File(FileNameConstants.JSON_SCHEMA),"UTF-8");
			
			String sDate1= "25/03/2025";
			String sDate2= "30/03/2025";
			Date date1=new SimpleDateFormat("dd/MM/yyyy").parse(sDate1);
			Date date2=new SimpleDateFormat("dd/MM/yyyy").parse(sDate2);
			
//			BookingDates bookingDates = new BookingDates(date1, date2);
			BookingDates bookingDates = new BookingDates();
			bookingDates.setCheckin(date1);
			bookingDates.setCheckout(date2);
			
//			Booking booking = new Booking("yashians", "@pune", "breakfast", 1000, true, bookingDates);
			Booking booking = new Booking();
			
			booking.setFirstname("veer");
			booking.setLastname("shinde");
			booking.setAdditionalneeds("lunch");
			booking.setTotalprice(1000);
			booking.setDepositpaid(false);
			booking.setBookingdates(bookingDates);
			
			System.out.println(booking);
			

			//serialization
			ObjectMapper objectMapper = new ObjectMapper();
			String requestBody = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
			System.out.println(requestBody);

			
			Booking bookingDetails=	objectMapper.readValue(requestBody, Booking.class);
			Date dat=bookingDetails.getBookingdates().getCheckin();
			System.out.println(dat);
			
			// de-serialization
//			Booking bookingDetails = objectMapper.readValue(requestBody, Booking.class);
//			System.out.println(bookingDetails.getFirstname());
//			System.out.println(bookingDetails.getTotalprice());
//			System.out.println(bookingDetails.getBookingdates().getCheckin());
//			System.out.println(bookingDetails.getBookingdates().getCheckout());
			/*
			Response response =
			RestAssured
				.given()
					.contentType(ContentType.JSON)
					.body(requestBody)
					.baseUri("https://restful-booker.herokuapp.com/booking")
				.when()
					.post()
				.then()
					.assertThat()
					.statusCode(200)
				.extract()
					.response();
			
			int bookingId = response.path("bookingid");
			
			//System.out.println(jsonSchema);
			Response response1 =
			RestAssured
				.given()
					.contentType(ContentType.JSON)
					.baseUri("https://restful-booker.herokuapp.com/booking")
				.when()
					.get("/{bookingId}",bookingId)
				.then()
					.assertThat()
					.statusCode(200)
					.body(JsonSchemaValidator.matchesJsonSchema(jsonSchema))
					.log().all()
				.extract()
					.response();
			
			// de-serializationA
			Booking bookingDetails1 = objectMapper.readValue(response1.asString(), Booking.class);
			System.out.println(bookingDetails1.getFirstname());
			System.out.println(bookingDetails1.getTotalprice());
			System.out.println(bookingDetails1.getBookingdates().getCheckin());
			System.out.println(bookingDetails1.getBookingdates().getCheckout());
			
			
*/
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
	}

}
