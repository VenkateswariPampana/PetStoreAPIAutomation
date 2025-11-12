package api.endpoints;

import static io.restassured.RestAssured.given;

import api.playloads.Pet;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PetEndpoints {

	//pet Endpoints
	public static Response createPet(Pet payload) {
		Response response =
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.body(payload)
				.when()
					.post(Routes.post_pet);
		return response;	
	}
	
	public static Response readPet(int petId) {
		Response response =
				given()
					.pathParam("petId", petId)
				.when()
					.get(Routes.get_pet);
		return response;	
	}
	
	public static Response updatePet(Pet payload, int petId) {
		Response response =
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.body(payload)
					.pathParam("petId", petId)
				.when()
					.get(Routes.update_pet);
		return response;	
	}
	
	public static Response deletePet(int petId) {
		Response response =
				given()
					.pathParam("petId", petId)
				.when()
					.get(Routes.delete_pet);
		return response;	
	}
}
