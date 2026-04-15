#Author       :  Yash
#Scenario     :  Create Folder from API in Box app
#Application  :  Box
@all
Feature: Box POST Request


  @boxcreatefolder
  Scenario: Box Create Folder POST Request
  Given user has base url "https://api.box.com"
  When user configure OAuth2 with access token as "JgaPaADxrpq43GJnUgDoM9Y3qeWYEUQ8"
  And user create new folder and put payload with name "APINov3Folder" and parent has id "0"
  And preform POST action in box for endpoint "/2.0/folders"
  Then verify statuscode for box createFolder is 201
