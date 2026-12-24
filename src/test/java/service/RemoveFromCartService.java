package service;

import builders.RequestBuilder;
import builders.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import propertiesFetcher.FetchResources;
import stepDefinitions.Hooks;

public class RemoveFromCartService {
	
	public static Response RemoveItemFromCart(String ProductId) {
		Response response = (Response) RestAssured.given().spec(RequestBuilder.BuildRequest()).pathParam("productId", ProductId).pathParam("userId", Hooks.getUserId()).delete(FetchResources.getRemoveFromCartResource());
		ResponseValidator.setLastResponse(response);
		return response;
	}

}
