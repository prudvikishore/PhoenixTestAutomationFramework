package com.api.tests;

import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import com.api.pojo.UserCredentials;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPITest {

	@Test
	public void LoginAPitest() {
		
		UserCredentials credentials = new UserCredentials("iamfd","password");
		
		   given()
		         .baseUri("http://64.227.160.186:9000/v1/")
		         .and()
		         .contentType(ContentType.JSON)
		         .and()
		         .accept(ContentType.JSON)
		         .and()
		         .body(credentials)
		         .and()
		         .log().uri()
		         .log().headers()
		         .log().body()
		  .when()
		         .post("/login")
		  .then()
		         .statusCode(200)
		         .and()
		         .time(lessThan(1000L))
		         .and()
		         .body("message", equalTo("Success"))
		         .and()
		         .body("data.token", notNullValue())
		         .and()
		         .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LoginResponseSchema.json"))
		         .and()
		         .log().all();
		         
		         
	}
}
