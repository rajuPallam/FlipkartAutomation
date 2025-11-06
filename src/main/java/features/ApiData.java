package features;
import static io.restassured.RestAssured.*;     
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
public class ApiData {
	public String Apidata() {
	Response res=given()
	.when()
	.get("https://jsonplaceholder.typicode.com/posts");
	String api=res.jsonPath().getString("[1].title");
	return api;
	
	}
}
