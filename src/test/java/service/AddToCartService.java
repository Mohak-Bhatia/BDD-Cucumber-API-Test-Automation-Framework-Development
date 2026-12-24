package service;

import builders.RequestBuilder;
import builders.ResponseValidator;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import pojo.AddToCartDataBuild;
import propertiesFetcher.FetchResources;

public class AddToCartService {

	public static Response AddToCart(String userId, String productId, String productAddedBy, String productCategory,
			String productDescription, String productFor, String productImage, String productName, Integer productPrice,
			String productRating, Boolean productStatus, String productSubCategory, String productTotalOrders,
			Integer productVersion) {

		Response response = (Response) RestAssured.given().spec(RequestBuilder.BuildRequest())
				.body(AddToCartDataBuild.AddProductToCart(userId, productId, productAddedBy, productCategory,
						productDescription, productFor, productImage, productName, productPrice, productRating,
						productStatus, productSubCategory, productTotalOrders, productVersion))
				.post(FetchResources.getAddToCartResource());
		ResponseValidator.setLastResponse(response);
		return response;
	}

}
