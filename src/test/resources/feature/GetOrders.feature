@GetOrderFeature
Feature: Get Order Functionality APIs

  @GetOrderForUser
  Scenario: Get Order History for the logged-in user
    Given User checks order history
    Then Validate the <ResponseCode> and message returned by get order history API.
    
    Examples:
      | ResponseCode | 
      | 304          | 
      | 304          | 
    
