package com.pack.chapter6;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pojos.Booking;
import com.pojos.BookingDates;
import com.pojos.PostWithExcelPojo;
import com.utils.ReadExcel;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;



public class ExcelReadTest3 {
	
	public static final ObjectMapper MAPPER = new ObjectMapper();

	public static void main(String[] args) throws IOException {
		ExcelReadTest3 test = new ExcelReadTest3();
		
		ReadExcel util = new ReadExcel("PostData.xlsx", "postdata", PostWithExcelPojo.class);
		System.out.println(util.getRowCount()+"******************"+util.getColumnCount());

		List<PostWithExcelPojo> list = (List<PostWithExcelPojo>) util.getCompleteObjectDataFromSheet();
		
		
		System.out.println(list);
		System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
		
		for(PostWithExcelPojo obj : list) {
			BookingDates bookingDates = new BookingDates(obj.checkin,obj.checkout);
			Booking booking = new Booking(obj.firstname, obj.lastname, obj.additionalneeds, obj.totalprice, obj.depositpaid, bookingDates);
			String requestBody = MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
//			System.out.println(requestBody);
			
			Response response = test.postBooking(requestBody);
			
			int bookingId = test.getBookingId(response);
			
			test.getBookingDetailsFromId(bookingId);
		}
		
		
	}
	public Response postBooking(String requestBody) {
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
						.log().all()
					.extract()
						.response();
				
			return response;	
	}
	
	public int getBookingId(Response response) {
		int bookingId = response.path("bookingid");
		return bookingId;
	}
	
	public void getBookingDetailsFromId(int id) {
		Response response1 =
				RestAssured
					.given()
						.contentType(ContentType.JSON)
						.baseUri("https://restful-booker.herokuapp.com/booking")
					.when()
						.get("/{bookingId}",id)
					.then()
						.assertThat()
						.statusCode(200)
						.log().all()
					.extract()
						.response();
	}
}
