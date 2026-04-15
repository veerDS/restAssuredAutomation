#Author       :  Yash
#Scenario     :  End to End API Testing from create booking, modify booking to delete booking
#Application  :  Box
Feature: End to End API Testing

	Background:
	 Given user loads the postAPIRequestBody, tokenAPIRequestBody, patchAPIRequestBody files

  @e2etesting
  Scenario: End to End Testing
    When user does POST request to create new booking
    Then user takes bookingID from booking response
    When user does POST request to generate new token
    Then user stores tokenID from response
    When user does PATCH request to modify the booking
    And user does DELETE request to delete the created booking 
   