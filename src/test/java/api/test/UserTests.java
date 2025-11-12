package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.playloads.User;
import io.restassured.response.Response;

public class UserTests {

	Faker faker;
	User playload;
	
	@BeforeClass
	public void setUp() {
		faker = new Faker();
		playload = new User();
		playload.setId(faker.idNumber().hashCode());
		playload.setUsername(faker.name().username());
		playload.setFirstName(faker.name().firstName());
		playload.setLastName(faker.name().lastName());
		playload.setEmail(faker.internet().emailAddress());
		playload.setPassword(faker.internet().password(5, 10));
		playload.setPhone(faker.phoneNumber().cellPhone());
	}
	
	@Test(priority = 1)
	public void testPostUser() {
		Response response = UserEndpoints.createUser(this.playload);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 2)
	public void testgetUser() {
		Response response = UserEndpoints.readUser(this.playload.getUsername());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 3)
	public void testUpdateUser() {
		playload.setEmail(faker.internet().emailAddress());
		playload.setPassword(faker.internet().password(5, 10));
		playload.setPhone(faker.phoneNumber().cellPhone());

		Response response = UserEndpoints.updateUser(this.playload, this.playload.getUsername());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 4)
	public void testDeleteUser() {
		Response response = UserEndpoints.deleteUser(this.playload.getUsername());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	
}
