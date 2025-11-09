package com.TelecomAPI;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.Utility.Extentreporter;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.restassured.response.Response;

public class ContactListAPI {
	public String Token1;
	public String useremail = "Madhura"+System.currentTimeMillis()+"@gmail.com";
	public String Token2;
	public String userId;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeSuite
    public void setupReport() {
        extent = Extentreporter.createInstance("reports/API_Test_Report.html");
    }
	
	
	
	
	
  @Test(priority = 1)
  public void TesttoAddNewUser() {
	  
	  test = extent.createTest("Test to add new user");
	  
	  HashMap<String,Object> jsondata = new HashMap<String,Object>();
	  
	  jsondata.put("firstName", "Madhu");
	  jsondata.put("lastName", "Keerthan");
	  jsondata.put("email", useremail);
	  jsondata.put("password", "test123");
	  
	  Response res = given()
			  .header("Content-Type","application/json")
	  			.body(jsondata)
			  .when().post("https://thinking-tester-contact-list.herokuapp.com/users") ;
	  int expCode = 201;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("Created"),"Status message is mismatched");
	  System.out.println("Status is Created!!!!!");
	  res.then().log().body();
	 Token1 = res.jsonPath().getString("token");
	 System.out.println("Token1 value is: "+Token1);	
	 test.log(Status.INFO, "Add new user");

     if (res.getStatusCode() == 201) {
         test.log(Status.PASS, "Status code is 201");
     } else {
         test.log(Status.FAIL, "Status code is not 201");
     }
	  
  }
  @Test(priority = 2)
  public void TesttoGetUserProfile() {
	  
	  test = extent.createTest("Test to get user profile");
	  
	  Response res =given()
	  	.header("Content_Type","application/json")
	  	.header("Authorization",Token1)
	  .when().get("https://thinking-tester-contact-list.herokuapp.com/users/me");
	  
	  res.then().log().status();
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body();
	  
	  test.log(Status.INFO, "Get user profile");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
 }
 
  @Test(priority = 3)
  public void TesttoUpdateUser() {
	  
	  test = extent.createTest("Test to update the user");
	  
	  HashMap<String,Object> jsondata = new HashMap<String,Object>();
	  
	  jsondata.put("firstName", "Madhuri");
	  jsondata.put("lastName", "Keerthan");
	  jsondata.put("email", useremail);
	  jsondata.put("password", "test123");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token1)
	  		  			.body(jsondata)
	  		  		.when().patch("https://thinking-tester-contact-list.herokuapp.com/users/me") ;
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body(); 
	  
	  
	  test.log(Status.INFO, "Update user");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
  }
  
  @Test(priority = 4)
  public void TesttoLoginUser() {
	  
	  test = extent.createTest("Test the login into user profile");
	  
	  HashMap<String,Object> jsondata = new HashMap<String,Object>();
	  
	  
	  jsondata.put("email", "testmadhu@gmail.com");
	  jsondata.put("password", "test123");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
	  		  			.body(jsondata)
	  		  		.when().post("https://thinking-tester-contact-list.herokuapp.com/users/login") ;
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body(); 
	  Token2 = res.jsonPath().getString("token");
	  System.out.println("Token1 value is: "+Token2);	
	  
	  test.log(Status.INFO, "Login user");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
	  
  }
  
  @Test(priority = 5)
  public void TesttoAddContact() {
	  
	  test = extent.createTest("Test to add contact");
	  
	  HashMap<String,Object> jsondata = new HashMap<String,Object>();
	  
	  
	  jsondata.put("firstName", "John");
	  jsondata.put("lastName", "Doe");
	  jsondata.put("birthdate", "1970-01-01");
	  jsondata.put("email", "jdoe@fake.com");
	  jsondata.put("phone", "8005555555");
	  jsondata.put("street1", "1 Main St.");
	  jsondata.put("street2", "Apartment A");
	  jsondata.put("city", "Anytown");
	  jsondata.put("stateProvince", "KS");
	  jsondata.put("postalCode", "12345");
	  jsondata.put("country", "USA");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token2)
	  		  			.body(jsondata)
	  		  		.when().post("https://thinking-tester-contact-list.herokuapp.com/contacts") ;
	  int expCode = 201;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("Created"),"Status message is mismatched");
	  System.out.println("Status is Created!!!!!");
	  res.then().log().body(); 	
	  userId = res.jsonPath().getString("_id");
	  System.out.println("User Id value is: "+userId);
	  
	  test.log(Status.INFO, "Add contact");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 201");
      } else {
          test.log(Status.FAIL, "Status code is not 201");
      }
	  
  }
  
  @Test(priority = 6)
  public void TesttogetContactList() {
	  
	  test = extent.createTest("Test to get contact list");

	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token2)
	  		  		.when().get("https://thinking-tester-contact-list.herokuapp.com/contacts") ;
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body(); 	
	  
	  test.log(Status.INFO, "Get contact list");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
	  
  }
  
  @Test(priority = 7)
  public void TesttogetContact() {
	  
	  test = extent.createTest("Test to get the added contact");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token2)
	  		  		.when().get("https://thinking-tester-contact-list.herokuapp.com/contacts/"+userId) ;
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body(); 	
	  
	  test.log(Status.INFO, "Get the added contact");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
	  
  }
  
  
  @Test(priority = 8)
  public void TesttoUpdateContact() {
	  
	  test = extent.createTest("Test to update the contact");
	  
	  HashMap<String,Object> jsondata = new HashMap<String,Object>();
	  
	  
	  jsondata.put("firstName", "Amy");
	  jsondata.put("lastName", "Miller");
	  jsondata.put("birthdate", "1992-02-02");
	  jsondata.put("email", "amiller@fake.com");
	  jsondata.put("phone", "8005554242");
	  jsondata.put("street1", "13 School St.");
	  jsondata.put("street2", "Apt. 5");
	  jsondata.put("city", "Washington");
	  jsondata.put("stateProvince", "QC");
	  jsondata.put("postalCode", "A1A1A1");
	  jsondata.put("country", "Canada");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token2)
	  		  			.body(jsondata)
	  		  		.when().put("https://thinking-tester-contact-list.herokuapp.com/contacts/"+userId) ;
	  int expCode = 201;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("Created"),"Status message is mismatched");
	  System.out.println("Status is Created!!!!!");
	  res.then().log().body(); 	
	  
	  test.log(Status.INFO, "Update Contact");

      if (res.getStatusCode() == 201) {
          test.log(Status.PASS, "Status code is 201");
      } else {
          test.log(Status.FAIL, "Status code is not 201");
      }
	  
  }
  
  @Test(priority = 9)
  public void TesttoPartialUpdate() {
	  
	  test = extent.createTest("Test to partially update the contact");
	  
	  HashMap<String,Object> jsondata = new HashMap<String,Object>();
	  
	  
	  jsondata.put("firstName", "Anna");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token2)
	  		  			.body(jsondata)
	  		  		.when().patch("https://thinking-tester-contact-list.herokuapp.com/contacts/"+userId) ;
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body(); 	
	  	  
	  test.log(Status.INFO, "partially Update contact");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
  }
  
  @Test(priority = 10)
  public void TesttoLogout() {
	  
	  test = extent.createTest("Test to logout");
	  
	  Response res = given()
			  			.header("Content-Type","application/json")
			  			.header("Authorization",Token2)
	  		  		.when().post("https://thinking-tester-contact-list.herokuapp.com/users/logout") ;
	  int expCode = 200;
	  int actCode = res.getStatusCode();
	  Assert.assertEquals(expCode, actCode);
	  System.out.println("Status is Matched..!");
	  Assert.assertTrue(res.getStatusLine().contains("OK"),"Status message is mismatched");
	  System.out.println("Status is OK!!!!!");
	  res.then().log().body(); 	
	  
	  test.log(Status.INFO, "To logout");

      if (res.getStatusCode() == 200) {
          test.log(Status.PASS, "Status code is 200");
      } else {
          test.log(Status.FAIL, "Status code is not 200");
      }
	  
  }
  
  @AfterSuite
  public void tearDown() {
      extent.flush();
  }
  

}
