package api.endpoints;

import static io.restassured.RestAssured.given;

import api.playloads.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndpoints {

	//store Endpoints
	public static Response createStore(Store payload) {
		Response response =
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.body(payload)
				.when()
					.post(Routes.post_store);
		return response;	
	}
	
	public static Response readStore(int orderId) {
		Response response =
				given()
					.pathParam("orderId", orderId)
				.when()
					.get(Routes.get_store);
		return response;	
	}
	
	public static Response updateStore(Store payload, int orderId) {
		Response response =
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.body(payload)
					.pathParam("orderId", orderId)
				.when()
					.get(Routes.update_store);
		return response;	
	}
	
	public static Response deleteStore(int orderId) {
		Response response =
				given()
					.pathParam("orderId", orderId)
				.when()
					.get(Routes.delete_store);
		return response;	
	}
}
