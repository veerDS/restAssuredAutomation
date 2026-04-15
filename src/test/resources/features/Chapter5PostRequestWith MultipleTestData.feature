#Author       :  Yash
#Scenario     :  POST request with multiple Test Data
#Application  :  Box
Feature: create  new booking with multiple test data

  @multiPost
  Scenario Outline: Create multiple new bookings
    Given user has base url "https://restful-booker.herokuapp.com"
    When user configure header "Content-Type" with value "application/json"
    And user create new booking with following payload and attaches to the request body:
      | firstname   | lastname   | totalprice   | depositpaid   | additionalneeds   | checkin   | checkout   |
      | <firstname> | <lastname> | <totalprice> | <depositpaid> | <additionalneeds> | <checkin> | <checkout> |
    And preforms POST action for endpoint "/booking"
    Then verify statuscode is 200
    And verify booking API response body  at "booking.firstname" is equal to "string" value "<firstname>"
    And verify booking API response body  at "booking.totalprice" is equal to "int" value "<totalprice>"
    And verify booking API response body  at "booking.bookingdates.checkin" is equal to "string" value "<checkin>"

    Examples: 
      | firstname | lastname     | totalprice | depositpaid | additionalneeds | checkin    | checkout   |
      | yash      | technologies |       1000 | true        | breakfast       | 2024-03-25 | 2024-03-30 |
      | google    | group        |       1500 | true        | lunch           | 2025-04-25 | 2025-04-30 |
      | apple     | inc          |       2000 | true        | dinner          | 2026-05-25 | 2026-05-30 |
