package org.API;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class getTags {
  @Test
  public void fetchthedata() {
	  
	  
 RestAssured.baseURI = "https://conduit-realworld-example-app.fly.dev/api";
	  
	  Response response = RestAssured.get("/tags");	 
	  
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
}
