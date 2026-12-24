package service;

import builders.RequestBuilder;
import builders.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import propertiesFetcher.FetchResources;
import stepDefinitions.Hooks;

public class GetOrdersService {
	
	public static Response GetOrdersDataForUser() {
		Response response = (Response) RestAssured.given().spec(RequestBuilder.BuildRequest()).pathParam("userId", Hooks.getUserId()).get(FetchResources.getOrderHistoryResource());
		ResponseValidator.setLastResponse(response);
		return response;
	}
	
	

}
