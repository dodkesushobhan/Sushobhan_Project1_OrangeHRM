package apiTesting;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.http.ContentType;


public class PostApiTest {

    public static void main(String args[]) {
        baseURI = "https://jsonplaceholder.typicode.com";

        String requestBody = """
                {
                    "title": "QA Automation",
                    "body": "Testing POST API",
                    "userId": 1
                }
                """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("QA Automation"))
            .body("userId", equalTo(1))
            .log().all();
    }
}
