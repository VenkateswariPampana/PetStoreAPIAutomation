package api.endpoints;

/**
 * Swagger URI https://petstore.swagger.io
 * Create User(POST) https://petstore.swagger.io/v2/user
 * Get User(GET) https://petstore.swagger.io/v2/user/{username}
 * Update User(PUT) https://petstore.swagger.io/v2/user/{username}
 * Delete user(DELETE) https://petstore.swagger.io/v2/user/{username}
 */
public class Routes {

	public static String BASE_URL = "https://petstore.swagger.io/v2";
	
	// pet module
	public static String post_pet = BASE_URL + "/pet";
	public static String get_pet = BASE_URL + "/pet/{petId}";
	public static String update_pet = BASE_URL + "/pet/{petId}";
	public static String delete_pet = BASE_URL + "/pet/{petId}";
		
	// user module
	public static String post_user = BASE_URL + "/user";
	public static String get_user = BASE_URL + "/user/{username}";
	public static String update_user = BASE_URL + "/user/{username}";
	public static String delete_user = BASE_URL + "/user/{username}";

	// store module
	public static String post_store = BASE_URL + "/store/order";
	public static String get_store = BASE_URL + "/store/order/{orderId}";
	public static String update_store = BASE_URL + "/store/order/{orderId}";
	public static String delete_store = BASE_URL + "/store/order/{orderId}";
	
}
