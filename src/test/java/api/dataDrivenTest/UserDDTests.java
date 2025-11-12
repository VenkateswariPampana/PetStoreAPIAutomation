package api.dataDrivenTest;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.playloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class UserDDTests {

	Faker faker;
	User playload;
	Logger logger;
	
	@BeforeClass
	public void setUp() {
		logger = LogManager.getLogger(this.getClass());
	}
	
	@Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
	public void testPostUser(String id, String username, String firstname, String lastname, String email, String password, String phone) {
		logger.info("********************* Creating the User **************************");
		playload = new User();
		playload.setId(Integer.parseInt(id));
		playload.setUsername(username);
		playload.setFirstName(firstname);
		playload.setLastName(lastname);
		playload.setEmail(email);
		playload.setPassword(password);
		playload.setPhone(phone);
		
		Response response = UserEndpoints.createUser(this.playload);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("********************* User data is created **************************");
	}
	
	@Test(priority = 2, dataProvider = "Usernames", dataProviderClass = DataProviders.class)
	public void testgetUser(String username) {
		logger.info("********************* Reading the User Data **************************");
		Response response = UserEndpoints.readUser(username);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("********************* Read the User Data **************************");
	}
	
	@Test(priority = 3, dataProvider = "Usernames", dataProviderClass = DataProviders.class)
	public void testUpdateUser(String username) {
		logger.info("********************* updating the User **************************");
		faker = new Faker();
		playload.setEmail(faker.internet().emailAddress());
		playload.setPassword(faker.internet().password(5, 10));
		playload.setPhone(faker.phoneNumber().cellPhone());

		Response response = UserEndpoints.updateUser(this.playload, username);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("********************* User data is updated **************************");
	}
	
	@Test(priority = 4, dataProvider = "Usernames", dataProviderClass = DataProviders.class)
	public void testDeleteUser(String username) {
		logger.info("********************* Deleting the User **************************");
		Response response = UserEndpoints.deleteUser(username);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
		logger.info("********************* User is deleted **************************");
	}	
}
