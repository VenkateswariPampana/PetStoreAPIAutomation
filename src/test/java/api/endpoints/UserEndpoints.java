package api.endpoints;

import static io.restassured.RestAssured.given;

import api.playloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/**
 * Endpoints
 * Created this file to perform CRUD operation for user module
 */
public class UserEndpoints {

	//user Endpoints
	public static Response createUser(User payload) {
		Response response =
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.body(payload)
				.when()
					.post(Routes.post_user);
		return response;	
	}
	
	public static Response readUser(String username) {
		Response response =
				given()
					.pathParam("username", username)
				.when()
					.get(Routes.get_user);
		return response;	
	}
	
	public static Response updateUser(User payload, String username) {
		Response response =
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.body(payload)
					.pathParam("username", username)
				.when()
					.get(Routes.update_user);
		return response;	
	}
	
	public static Response deleteUser(String username) {
		Response response =
				given()
					.pathParam("username", username)
				.when()
					.get(Routes.delete_user);
		return response;	
	}
}
