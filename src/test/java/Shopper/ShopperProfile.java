package Shopper;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import POJO.Create_user_Shopper_;
import PropertyFiles.Get_properties;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ShopperProfile {
	
	String email;
	String mobile;
	String token;
	int userId;
	
	
		@Test(priority = 0)
		public void register_as_shopper() throws IOException {

			String r=RandomStringUtils.randomAlphanumeric(5); 
			String e="virat"+r+"@gmail.com";
			
			String m=RandomStringUtils.randomNumeric(9);
			String y="9"+m;
			mobile=y;
			
			Get_properties g=new Get_properties();
			String baseurl=g.Get("baseurl");
			String endpoint=g.Get("Register_Shopper_Endpoints");
			
			Create_user_Shopper_ cps=new Create_user_Shopper_();
			cps.setCity("Hubli");
			cps.setCountry("India");
			cps.setEmail(e);
			cps.setFirstName("Virat");
			cps.setGender("MALE");
			cps.setLastName("Kholi");
			cps.setPassword("Hello");
			cps.setPhone(mobile);
			cps.setState("Karnataka");
			cps.setZoneId("ALPHA");
			
			ObjectMapper obj=new ObjectMapper();
			String jsonBody=obj.writeValueAsString(cps);
			
			Response res = RestAssured.given().relaxedHTTPSValidation().body(jsonBody).
			contentType(ContentType.JSON).when().post(baseurl+endpoint).
			then().statusCode(201).and().time(Matchers.lessThanOrEqualTo(3000l)).extract().response();
			
			String body=res.asPrettyString();
			System.out.println(body);
			
			JsonPath j=new JsonPath(body);
			email=j.getString("data.email");
//			System.out.println(email);
			
			userId=j.get("data.userId");
//			System.out.println(userId);
			
			System.out.println("Created "+"\n");
		}
		
		@Test(priority = 1)//,dependsOnMethods = "register_as_shopper")
		public void Shopper_login() {
			
//			System.out.println(userId);
//			System.err.println(email);
			
			Response res= RestAssured.given().relaxedHTTPSValidation().body("{\r\n"
					+ "  \"email\": \""+email+"\",\r\n"
					+ "  \"password\": \"Hello\",\r\n"
					+ "  \"role\": \"SHOPPER\"\r\n"
					+ "}").contentType(ContentType.JSON).
					when().post("https://www.shoppersstack.com/shopping/users/login").then().statusCode(200).body("data.email", Matchers.equalTo(email)).extract().response();

			JsonPath j=new JsonPath(res.asPrettyString());
			
			token=j.getString("data.jwtToken");
//			System.out.println(token);
			System.out.println("Logged In");
		}
	
		@Test(priority = 2)//,dependsOnMethods = "Shopper_login")
		public void Find_Shopper_data_by_shopperId() {
			
//			System.out.println(token);
//			System.out.println(userId);
	
			RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).pathParam("shopperId", userId).
					when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}").then().statusCode(200).and().body("data.email", Matchers.equalTo(email)).log().all();
		}
		
		@Test(priority = 3)//,dependsOnMethods = "Find_Shopper_data_by_shopperId")
		public void Update_the_shopper_Details() {
			RestAssured.given().relaxedHTTPSValidation().auth().oauth2(token).pathParam("shopperId", userId).body("{\r\n"
					+ "  \"city\": \"Hubli\",\r\n"
					+ "  \"country\": \"India\",\r\n"
					+ "  \"email\": \""+email+"\",\r\n"
					+ "  \"firstName\": \"virat\",\r\n"
					+ "  \"gender\": \"MALE\",\r\n"
					+ "  \"lastName\": \"Kohli\",\r\n"
					+ "  \"password\": \"akjdsh\",\r\n"
					+ "  \"phone\": "+mobile+",\r\n"
					+ "  \"state\": \"Karnataka\",\r\n"
					+ "  \"zoneId\": \"ALPHA\"\r\n"
					+ "}").contentType(ContentType.JSON).
					when().patch("https://www.shoppersstack.com/shopping/shoppers/{shopperId}").then().statusCode(200).log().all();
		}
}
