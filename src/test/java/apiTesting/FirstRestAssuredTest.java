package apiTesting;
import static io.restassured.RestAssured.given;

public class FirstRestAssuredTest {

	public static void main(String args[]) {
//		given()
//		.when().get("https://jsonplaceholder.typicode.com/posts/1")
//		.then().statusCode(200)
//		.log().all();
		
		given()
		.when().get("https://fake-json-api.mock.beeceptor.com/users/2")
		.then().statusCode(200)
		.log().all();
	}
	
	
}
