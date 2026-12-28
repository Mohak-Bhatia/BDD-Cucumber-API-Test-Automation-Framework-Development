package service;

import builders.ResponseBuilder;
import builders.ResponseValidator;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class ResponseValidationService {
	 
	public static void ValidateResponse(int StatusCode, String message, String schemaName) {
		
		Response response = ResponseValidator.getLastResponse();
        if (response == null) {
            throw new AssertionError("No response found. Ensure an API call was made before validation.");
        }
        response.then().spec(ResponseBuilder.BuildResponse(StatusCode, message)).body(matchesJsonSchemaInClasspath(
                "schemas/" + schemaName
        ));
		
	}

}
