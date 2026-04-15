#Author       :  Yash
#Scenario     :  Login and Logout from Box app
#Application  :  Box
@Scenario
Feature: Most Simple GET Request


  @simpleget
  Scenario: Most Simple GET Request
    Given user has base url "https://reqres.in"
    And endpoint for getting user list is "/api/users?page=2"
    When user consumes the GET request
    Then status code is 200
    
 @simpleget2
  Scenario: Most Simple GET Request2
    Given user has base url "https://reqres.in"
    Then verify statuscode is 200 for "GET" request and endpoint "/api/users?page=2"
    And verify body at "data[1].id" is equal to "8" for endpoint "/api/users?page=2"
    And body at "data.id" has items "7" and "8" for endpoint "/api/users?page=2"
    And log all results for endpoint "/api/users?page=2"
    And verify response is of type AllUsers
