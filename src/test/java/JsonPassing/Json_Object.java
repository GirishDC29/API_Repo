package JsonPassing;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import POJO.Create_user_Pojo;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Json_Object {
	
	@Test
	public void create() throws JsonProcessingException {
		Create_user_Pojo cp=new Create_user_Pojo();
		cp.setName("Virat");
		cp.setjob("Cricketer");
		
		
		ObjectMapper obj=new ObjectMapper();
		String jsonBody = obj.writeValueAsString(obj);
		
		Response  resp=RestAssured.given().header("x-api-key","reqres-free-v1").body(jsonBody).
				contentType("application/json").when().post("https://reqres.in/api/users").
				then().statusCode(201).extract().response(); // to fetch complete response
		
		 String body =resp.asPrettyString(); // to fetch the response body
		 System.out.println("\n"+body); // to fetch json body
		 
		 JsonPath j=new JsonPath(body); // to navigate inside the Json body
		 System.out.println(j.getString("job")); // to fetch the corresponding key value
		 String id=j.getString("id");
		 System.out.println(id);
	
	}
	
	@Test
	public void listUser() {
	Response  resp=RestAssured.given().header("x-api-key","reqres-free-v1").when().get("https://reqres.in/api/users?page=2").
			then().statusCode(200).extract().response();
	
	 String body =resp.asPrettyString(); 

  // System.out.println("\n"+body); 
	 
	 JsonPath j=new JsonPath(body);
	 System.out.println(j.getString("support.text"));
	 System.out.println("data[3].first_name");// inside array
	}
}
