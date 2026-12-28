package stepDefinitions;

import static org.junit.Assert.assertTrue;

import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import service.AddToCartService;
import service.RemoveFromCartService;
import service.ResponseValidationService;

public class CartStepDefinitions {

    @Given("User is logged in")
    public void user_is_logged_in() {
        assertTrue("Login must return an access token",
                Hooks.getAccessToken() != null && !Hooks.getAccessToken().trim().isEmpty());
        assertTrue("Login must return a userId",
                Hooks.getUserId() != null && !Hooks.getUserId().trim().isEmpty());
    }

    @When("User adds the following products to cart with expected status {int} and message {string}:")
    public void user_adds_products_to_cart(
            int expectedStatusCode,
            String expectedMessage,
            DataTable products) {

        for (Map<String, String> product : products.asMaps(String.class, String.class)) {
            AddToCartService.AddToCart(
                    Hooks.getUserId(),
                    product.get("productId"),
                    product.get("productAddedBy"),
                    product.get("productCategory"),
                    product.get("productDescription"),
                    product.get("productFor"),
                    product.get("productImage"),
                    product.get("productName"),
                    Integer.valueOf(product.get("productPrice")),
                    product.get("productRating"),
                    Boolean.valueOf(product.get("productStatus")),
                    product.get("productSubCategory"),
                    product.get("productTotalOrders"),
                    Integer.valueOf(product.get("productVersion")));

            ResponseValidationService.ValidateResponse(expectedStatusCode, expectedMessage, "addToCartSchema.json");
        }
    }

    @When("User removes item with {string}")
    public void user_removes_item_from_cart(String productId) {
        RemoveFromCartService.RemoveItemFromCart(productId);
    }

    @Then("Validate the {int} and {string} returned for remove from cart API.")
    public void validate_remove_from_cart_response(int statusCode, String message) {
        ResponseValidationService.ValidateResponse(statusCode, message, "removeFromCartSchema.json");
    }
}
