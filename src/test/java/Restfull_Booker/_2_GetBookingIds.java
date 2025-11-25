package Restfull_Booker;

import io.restassured.RestAssured;

public class _2_GetBookingIds {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.given().when().get("https://restful-booker.herokuapp.com/booking").then().statusCode(200).log().all();
	}

}
