package com.pack.chapter6;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pojos.Booking;
import com.pojos.BookingDates;
import com.utils.ReadExcel;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class PostExcelRowData {
	
	public static final ObjectMapper MAPPER = new ObjectMapper();
//	public static int bookingId;
	
	public static void main(String[] args) throws IOException, Exception {
		ReadExcel util = new ReadExcel("PostData.xlsx", "postdata");
		PostExcelRowData obj = new PostExcelRowData();
		
		List<HashMap<Object,Object>> dl = util.getAllRowListInMap();
		for(int count =0; count<dl.size(); count++) {
			HashMap<Object,Object> map = dl.get(count);
			String checkinValue = (String) map.get("checkin");
			String checkoutalue = (String) map.get("checkout");
			Date date1=new SimpleDateFormat("dd/MM/yyyy").parse(checkinValue);
			Date date2=new SimpleDateFormat("dd/MM/yyyy").parse(checkoutalue);
			BookingDates bookingDates = new BookingDates(date1,date2);
			
			String firstname = (String) map.get("firstname");
			String lastname = (String) map.get("lastname");
			double totalprice = Double.parseDouble((String) map.get("totalprice"));
//			boolean depositpaid = (Boolean) map.get("depositpaid");
			String additionalneeds = (String) map.get("additionalneeds");
			
			Booking booking = new Booking(firstname, lastname, additionalneeds, (int)totalprice, true, bookingDates);
			
			String requestBody = MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(booking);
//			System.out.println(requestBody);
			
			Response response = obj.postBooking(requestBody);
			
			int bookingId = obj.getBookingId(response);
			
			obj.getBookingDetailsFromId(bookingId);
			
			
			System.out.println("*******************************************");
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
