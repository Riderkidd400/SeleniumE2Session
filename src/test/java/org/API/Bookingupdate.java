package org.API;

import java.io.File;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Bookingupdate {
  @Test
  public void updateuser() {
	  
	  File jsonfile = new File( "src//test//resources//testData//bookingdetails.json");
	  
	  RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
	  
	  Response response = RestAssured.given()
			  .accept("application/json")
			  .contentType("application/json")
			  .body(jsonfile).post("/booking");
	  
	  System.out.println(response.getStatusCode());
	  Assert.assertEquals(response.getStatusCode(), 200);
	  System.out.println(response.getBody().prettyPrint());
	  
	  JsonPath jpath = response.jsonPath();
	  
	  String firstname = jpath.get("booking.firstname");
	  
	  System.out.println(firstname);
	  
	  Assert.assertEquals(firstname, "ManiKandan");
	  
	  
	  
	  
	  
	  
	  
  }
}
