#Author       :  Yash
#Scenario     :  GET Request for booking ID got after creating new booking
#Application  :  Box
Feature: API Chaining for retrieving booking by bookingId created after posting new booking

  @apichaining
  Scenario: API chaining for booking id
    Given user has base url "https://restful-booker.herokuapp.com"
    When user configure header "Content-Type" with value "application/json"
    And user create new booking with following payload and attaches to the request body:
      | firstname | lastname     | totalprice | depositpaid | additionalneeds | checkin    | checkout   |
      | yash      | technologies |       1000 | true        | breakfast       | 2024-03-25 | 2024-03-30 |
		 And preforms POST action for endpoint "/booking" 
		 Then verify statuscode is 200
		 And verify booking API response body  at "booking.firstname" is equal to "string" value "yash"
		 And verify booking API response body  at "booking.totalprice" is equal to "int" value "1000"
		 And verify booking API response body  at "booking.bookingdates.checkin" is equal to "string" value "2024-03-25"
		 When user gets the booking ID from the response
		 When user configure header "Content-Type" with value "application/json"
		 And user sets the path parameter "bookingID" with value "value" for endpoint "/booking"
		 And performs GET request  for endpoint "/booking" and parameter "bookingID"
		 Then verify statuscode is 200
		 And verify booking API response body  at "firstname" is equal to "string" value "yash"
		 And verify booking API response body  at "lastname" is equal to "string" value "technologies"
		 And log complete response
		 
		 
		 