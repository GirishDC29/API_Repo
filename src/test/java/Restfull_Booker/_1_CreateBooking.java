package Restfull_Booker;

import PropertyFiles.Restful_Get__properties;
import io.restassured.RestAssured;

public class _1_CreateBooking {
	
	public static void main(String[] args) throws Exception 
	{
		
		Restful_Get__properties r=new Restful_Get__properties();
		String baseurl=r.Restful_Get("baseurl");
		String endpoint=r.Restful_Get("createBooking");
		System.out.println(baseurl);
		System.out.println(endpoint);
		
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
				when().post(baseurl+endpoint).then().statusCode(200).log().all();
	}
}
