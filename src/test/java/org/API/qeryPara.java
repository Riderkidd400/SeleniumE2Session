package org.API;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class qeryPara {
  @Test
  public void qpara() {
	  
	  
	  RestAssured.baseURI = "https://petstore.swagger.io/#/pet";
	  
	  RequestSpecification request = RestAssured.given();
	  
	  Response response = request.queryParam("status", "available").get("/findPetsByStatus");
	  
	  String str = response.asString();
	  
	  System.out.println(response.getStatusCode());
	  System.out.println(str);
  }
}
