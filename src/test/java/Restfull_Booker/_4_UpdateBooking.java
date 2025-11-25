package Restfull_Booker;

import io.restassured.RestAssured;

public class _4_UpdateBooking {

	public static void main(String[] args) {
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
				+ "}").contentType("application/json").auth().preemptive().basic("admin", "password123").
		when().put("https://restful-booker.herokuapp.com/booking/2568").then().statusCode(200).log().all();
		
	}

}
