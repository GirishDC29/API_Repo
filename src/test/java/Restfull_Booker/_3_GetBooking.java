package Restfull_Booker;

import io.restassured.RestAssured;

public class _3_GetBooking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//indirect we can add path
	//	RestAssured.given().pathParam("id", 1493).when().get("https://restful-booker.herokuapp.com/booking/:id").then().statusCode(200).log().all();		
	
		//direst we can add path here
		RestAssured.given().when().get("https://restful-booker.herokuapp.com/booking/2568").then().statusCode(200).log().all();
	}

}
