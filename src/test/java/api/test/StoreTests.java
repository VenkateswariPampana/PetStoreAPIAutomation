package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndpoints;
import api.playloads.Store;
import io.restassured.response.Response;

public class StoreTests {

	Faker faker;
	Store playload;
	
	@BeforeClass
	public void setUp() {
		faker = new Faker();
		playload = new Store();
		playload.setId(faker.idNumber().hashCode());
		playload.setPetId(faker.idNumber().hashCode());
		playload.setQuantity(faker.number().numberBetween(1, 10));
		playload.setShipDate("2025-11-12T12:00:50.987+0000");
		playload.setStatus("placed");
		playload.setComplete(true);
	}
	
	@Test(priority = 1)
	public void testPostStore() {
		Response response = StoreEndpoints.createStore(this.playload);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 2)
	public void testgetStore() {
		Response response = StoreEndpoints.readStore(this.playload.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 3)
	public void testUpdateStore() {
		playload.setQuantity(faker.number().numberBetween(1, 10));
		playload.setShipDate("025-11-12T02:00:50.987+0000");
		playload.setStatus("Unplaced");
		playload.setComplete(false);

		Response response = StoreEndpoints.updateStore(this.playload, this.playload.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 4)
	public void testDeleteStore() {
		Response response = StoreEndpoints.deleteStore(this.playload.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
}
