package Restfull_Booker;

import io.restassured.RestAssured;

public class _5_PartialUpdateBooking {
	public static void main(String[] args) {
		RestAssured.given().body("{\r\n"
				+ "    \"firstname\" : \"Lebron\",\r\n"
				+ "    \"lastname\" : \"James\"\r\n"
				+ "}").contentType("application/json").auth().preemptive().basic("admin", "password123").
		when().patch("https://restful-booker.herokuapp.com/booking/2568").then().statusCode(200).log().all();
	}

}
