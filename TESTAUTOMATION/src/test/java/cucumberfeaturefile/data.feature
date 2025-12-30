Feature: Sample API Test

Scenario: Get user details
  Given the user is authenticated
  When the user sends a GET request to "/api/users/2"
  Then the status code is 200
  And the response contains "id" with value "2"
