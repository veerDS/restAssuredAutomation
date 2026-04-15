#Author       :  Yash
#Scenario     :  Login and Logout from Box app
#Application  :  Box
@Scenario
Feature: Most Simple GET Request


  @simplepost
  Scenario: Most Simple POST Request
  Given user has base url "https://reqres.in"
  When user configure header "Content-Type,accept" with value "application/json"
  And user create new user and put payload with name "Ratesh" and job "Software Engineer"
  And preforms POST action for endpoint "/api/users"
  Then verify statuscode is 201
  
@simplepost2
  Scenario: Most Simple POST Request
  Given user has base url "https://reqres.in"
  When user configure header "Content-Type,accept" with value "application/json"
  And user create new user and put payload with name "Ratesh" and job "Software Engineer" with jackson api
  And preforms POST action for endpoint "/api/users" 
  Then verify statuscode is 201
  And verify response is of type user
  
