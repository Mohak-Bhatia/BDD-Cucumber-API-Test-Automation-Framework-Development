package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import service.GetOrdersService;
import service.ResponseValidationService;

public class GetOrderHistoryStepDefinitions {
	
	@Given("User checks order history")
	public void user_checks_order_history() {
		GetOrdersService.GetOrdersDataForUser();
	}
	
	@Then("Validate the configured response for order history API.")
	public void validate_configured_order_history_response() {
		String statusCode = requiredEnvironmentVariable("ORDERHISTORY_EXPECTED_STATUS");
		String message = requiredEnvironmentVariable("ORDERHISTORY_EXPECTED_MESSAGE");
		ResponseValidationService.ValidateResponse(Integer.parseInt(statusCode.trim()), message);
	}

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing environment variable: " + name);
        }
        return value;
    }
}
