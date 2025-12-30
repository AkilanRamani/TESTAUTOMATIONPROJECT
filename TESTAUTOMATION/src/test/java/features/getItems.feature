Feature: Price Update CSA Info API

  # Scenario to validate the response of the price update CSA info endpoint
  Scenario: Validate the response of the Price Update CSA Info API
    Given I have the API endpoint "http://10.63.39.201:8181/RayMedi_HQ/rest/"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response body field "status" should be "success"
    And the response body field "message" should be "Change Selling Pending List details fetched successfully"
    And the response body field "data[0].itemName" should be "CHECKSP"
    And the response body field "data[0].oldMRP" should be "300"
    And the response body field "data[0].newMRP" should be "300"
    And the response body field "data[0].oldSP" should be "300"
    And the response body field "data[0].newSP" should be "290"
    And the response body field "data[0].outletName" should be "ARUN SUPERMARKET"
    And the response body field "data[0].changeId" should be "6496"
    And the response body field "data[0].effectiveFrom" should be "06/11/2024 06:11 PM"
    And the response Content Body should match an Expected Response Content "C:\Users\akilan-18633\Desktop\WorkSpace\TestAutomationFramework\data\expectedResponse.json"
    And the response body matches the expected schema "C:\Users\akilan-18633\Desktop\WorkSpace\TestAutomationFramework\data\schemavalidation.json"
