package org.API;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class Get {
  @Test
  public void responsecheck() {
	  
	  RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
	  
	  Response response = RestAssured.get("/booking");	 
	  
	  int responsecode = response.getStatusCode();
	  
	  System.out.println(responsecode);
	  
	  String contexttype = response.getContentType();
	  
	  System.out.println(contexttype);
	  
	  Assert.assertEquals(responsecode, 200);
	  Assert.assertEquals(contexttype, "application/json; charset=utf-8");
	  
	  ResponseBody body = response.getBody();
	  
	  String Bodymessage = body.asString();
	  
	  System.out.println(Bodymessage);
	  
  }
  
  
  @Test
  public void Single() {
	  
	  RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
	  
	  Response response = RestAssured.get("/booking/3");	 
	  
	  int responsecode = response.getStatusCode();
	  
	  System.out.println(responsecode);
	  
	  String contexttype = response.getContentType();
	  
	  System.out.println(contexttype);
	  
	  Assert.assertEquals(responsecode, 200);
	  Assert.assertEquals(contexttype, "application/json; charset=utf-8");
	  
	  ResponseBody body = response.getBody();
	  
	  String Bodymessage = body.asString();
	  
	  JsonPath jpath = response.jsonPath();
	  
	  String firstname = jpath.getString("firstname");
	  
	  System.out.println(firstname);
	  
	  Assert.assertEquals(firstname, "Jim");
	  
	  List<Object> allvalues = jpath.getList(contexttype);
	  
	  System.out.println(jpath);
	  
  }
}
