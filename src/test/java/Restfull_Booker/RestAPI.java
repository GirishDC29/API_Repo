package Restfull_Booker;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class RestAPI {
	
	int bookingID= 2379;

	@Test(priority = 0)
	public void CreateBooking() 
	{
		
		RestAssured.given().body("{\r\n"
				+ "    \"firstname\" : \"Ramesh\",\r\n"
				+ "    \"lastname\" : \"suresh\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").
				when().post("https://restful-booker.herokuapp.com/booking").
				then().statusCode(200).log().all();
	}
	
	@Test(priority = 1)
	public void GetBookingIds() {
		// TODO Auto-generated method stub
		RestAssured.given().when().get("https://restful-booker.herokuapp.com/booking").
		then().statusCode(200).log().all();
	}

	@Test(priority = 2)
	public void GetBooking()
	{
	
		RestAssured.given().when().get("https://restful-booker.herokuapp.com/booking/1722").
		then().statusCode(200).log().all();
	}
	
	@Test(priority = 3)
	public void UpdateBooking() {
		// TODO Auto-generated method stub
		RestAssured.given().body("{\r\n"
				+ "    \"firstname\" : \"James\",\r\n"
				+ "    \"lastname\" : \"Brown\",\r\n"
				+ "    \"totalprice\" : 111,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2018-01-01\",\r\n"
				+ "        \"checkout\" : \"2019-01-01\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}").contentType("application/json").auth().preemptive().basic("admin", "password123").param("{bookingidbookingid}", bookingID).
		when().put("https://restful-booker.herokuapp.com/booking/{bookingid}").
		then().statusCode(200).log().all();
		
	}
	
	@Test(priority = 4)
	public void PartialUpdateBooking() {
		RestAssured.given().body("{\r\n"
				+ "    \"firstname\" : \"Lebron\",\r\n"
				+ "    \"lastname\" : \"James\"\r\n"
				+ "}").contentType("application/json").auth().preemptive().basic("admin", "password123").param("{bookingidbookingid}", bookingID).
		when().patch("https://restful-booker.herokuapp.com/booking/{bookingid}").
		then().statusCode(200).log().all();
	}
	
	@Test(priority = 5)
	public void DeleteBooking() {
		// TODO Auto-generated method stub
		RestAssured.given().contentType("application/json").auth().preemptive().basic("admin", "password123").param("{bookingidbookingid}", bookingID).
		when().delete("https://restful-booker.herokuapp.com/booking/{bookingid}").then().statusCode(201).log().all();

	}


}
