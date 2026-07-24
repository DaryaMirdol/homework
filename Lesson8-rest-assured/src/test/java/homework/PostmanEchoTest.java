package homework;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostmanEchoTest {

    // ТЕСТ 1: GET REQUEST
    @Test
    public void testGetRequest() {
        given()
            .contentType("application/json")
        .when()
            .get("https://postman-echo.com/get")
        .then()
            .statusCode(200)
            .body("args", notNullValue())
            .body("headers", notNullValue())
            .body("url", containsString("postman-echo.com/get"));
    }
    
    // ТЕСТ 2: POST REQUEST (RAW JSON)
    @Test
    public void testPostRequestWithJson() {
        String requestBody = "{\"foo1\": \"bar1\", \"foo2\": \"bar2\", \"foo3\": \"bar3\"}";
        
        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .post("https://postman-echo.com/post")
        .then()
            .statusCode(200)
            .body("data.foo1", equalTo("bar1"))
            .body("data.foo2", equalTo("bar2"))
            .body("data.foo3", equalTo("bar3"))
            .body("url", containsString("postman-echo.com/post"));
    }

    // ТЕСТ 4: PUT REQUEST
    @Test
    public void testPutRequest() {
        String requestBody = "{\"foo1\": \"bar1\"}";
        
        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .put("https://postman-echo.com/put")
        .then()
            .statusCode(200)
            .body("data.foo1", equalTo("bar1"))
            .body("url", containsString("postman-echo.com/put"));
    }

    // ТЕСТ 5: PATCH REQUEST
    @Test
    public void testPatchRequest() {
        String requestBody = "{\"foo1\": \"bar1\"}";
        
        given()
            .contentType("application/json")
            .body(requestBody)
        .when()
            .patch("https://postman-echo.com/patch")
        .then()
            .statusCode(200)
            .body("data.foo1", equalTo("bar1"))
            .body("url", containsString("postman-echo.com/patch"));
    }

    // ТЕСТ 6: DELETE REQUEST
    @Test
    public void testDeleteRequest() {
        given()
            .contentType("application/json")
        .when()
            .delete("https://postman-echo.com/delete")
        .then()
            .statusCode(200)
            .body("args", notNullValue())
            .body("headers", notNullValue())
            .body("url", containsString("postman-echo.com/delete"));
    }
}