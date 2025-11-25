package spec_Builder;

import org.hamcrest.Matchers;
import org.junit.Before;
import org.testng.annotations.BeforeMethod;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder_reqres {
	@BeforeMethod
	public RequestSpecification request(String body,String type) {
		
		RequestSpecBuilder req=new RequestSpecBuilder();
		return req.setBody(body).setContentType(type).build();
		}
	
	public ResponseSpecification response(int code,String line,long time) {
		ResponseSpecBuilder res=new ResponseSpecBuilder();
		return res.expectStatusCode(code).expectStatusLine(line).expectResponseTime(Matchers.lessThanOrEqualTo(time)).build();
	}

}
