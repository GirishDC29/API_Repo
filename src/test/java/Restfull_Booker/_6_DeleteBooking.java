package Restfull_Booker;

import io.restassured.RestAssured;

public class _6_DeleteBooking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given().contentType("application/json").auth().preemptive().basic("admin", "password123").
		when().delete("https://restful-booker.herokuapp.com/booking/4672").then().statusCode(201).log().all();

	}

}
