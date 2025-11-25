package spec_Builder;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RunnerClass {
	@Test
	public void create() {
	Spec_Builder_Class sc=new Spec_Builder_Class();
	RequestSpecification req=sc.request("{\r\n"
			+ "  \"city\": \"Hubli\",\r\n"
			+ "  \"country\": \"India\",\r\n"
			+ "  \"email\": \"khsjgggd@gmail.com\",\r\n"
			+ "  \"firstName\": \"Dhoni\",\r\n"
			+ "  \"gender\": \"MALE\",\r\n"
			+ "  \"lastName\": \"lkdnf\",\r\n"
			+ "  \"password\": \"stralksnding\",\r\n"
			+ "  \"phone\": 9856452890,\r\n"
			+ "  \"state\": \"Karnataka\",\r\n"
			+ "  \"zoneId\": \"ALPHA\"\r\n"
			+ "}","application/json");
	
	ResponseSpecification res=sc.response(201, "HTTP/1.1 201 ", 4000l, "data.role", "SHOPPER");
	
	RestAssured.given().spec(req).when().post("https://www.shoppersstack.com/shopping/shoppers").then().spec(res).log().all();
	}
	
	@Test
	public void login() {
		Spec_Builder_Class sc=new Spec_Builder_Class();
		RequestSpecification req=sc.request("{\r\n"
				+ "  \"email\": \"khsjgggd@gmail.com\",\r\n"
				+ "  \"password\": \"stralksnding\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}","application/json");
		
		ResponseSpecification res=sc.response(200, "HTTP/1.1 200 ", 4000l, "data.firstName", "Dhoni");

		
		RestAssured.given().spec(req).when().post("https://www.shoppersstack.com/shopping/users/login").then().spec(res).log().all();
	}
	
	@Test
	public void update() {
		Spec_Builder_Class s=new Spec_Builder_Class();
		RequestSpecification req=s.request("{\r\n"
				+ "  \"city\": \"Bengaluru\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"email\": \"khsjgggd@gmail.com\",\r\n"
				+ "  \"firstName\": \"Mahendra Singh\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"Dhoni\",\r\n"
				+ "  \"password\": \"stralksnding\",\r\n"
				+ "  \"phone\": 9856452890,\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}", "application/json");
		
		ResponseSpecification res=s.response(200, "HTTP/1.1 200 " , 4000l, "data.firstName", "");
	}
}
