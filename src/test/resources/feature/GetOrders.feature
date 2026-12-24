@GetOrderFeature
Feature: Get Order Functionality APIs

  @GetOrderForUser
  Scenario: Get Order History for the logged-in user
    Given User checks order history
    Then Validate the configured response for order history API.
