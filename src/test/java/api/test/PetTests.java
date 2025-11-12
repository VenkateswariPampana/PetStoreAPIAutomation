package api.test;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetEndpoints;
import api.playloads.Pet;
import api.playloads.PetCategory;
import api.playloads.PetTag;
import io.restassured.response.Response;

public class PetTests {

	Faker faker;
	Pet playload;
	
	@BeforeClass
	public void setUp() {
		faker = new Faker();
		playload = new Pet();
		playload.setId(faker.idNumber().hashCode());
		
		PetCategory category = new PetCategory();
		category.setId(faker.idNumber().hashCode());
		category.setName(faker.animal().name());
		playload.setCategory(category);
		
		playload.setName(faker.dog().name());
		List<String> urlsList = new ArrayList<String>();
		urlsList.add("https://images.dog.ceo/breeds/labrador/n02099712_4352.jpg");
		urlsList.add("https://images.dog.ceo/breeds/husky/n02110185_1469.jpg");
		playload.setPhotoUrls(urlsList);
		
		PetTag tag = new PetTag();
		tag.setId(faker.idNumber().hashCode());
		tag.setName("Pretty");
		List<PetTag> tagsList = new ArrayList<PetTag>();
		tagsList.add(tag);
		playload.setTags(tagsList);
		playload.setStatus("available");
	}
	
	@Test(priority = 1)
	public void testPostPet() {
		Response response = PetEndpoints.createPet(this.playload);
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 2)
	public void testgetPet() {
		Response response = PetEndpoints.readPet(this.playload.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 3)
	public void testUpdatePet() {
		PetCategory category = new PetCategory();
		category.setId(faker.idNumber().hashCode());
		category.setName(faker.animal().name());
		playload.setCategory(category);	
		playload.setName(faker.dog().name());
		playload.setStatus("Unavailable");
		
		Response response = PetEndpoints.updatePet(this.playload, this.playload.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 4)
	public void testDeletePet() {
		Response response = PetEndpoints.deletePet(this.playload.getId());
		
		response.then().log().all();
		Assert.assertEquals(response.statusCode(), 200);
	}
}
