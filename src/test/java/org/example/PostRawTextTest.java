package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PostRawTextTest {

    @Test
    void postRawText() {
        String requestBody = "{\n    \"test\": \"value\"\n}";

        given()
                .contentType("text/plain")
                .body(requestBody)
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .statusCode(200)
                .body("args", anEmptyMap())
                .body("data", equalTo(requestBody))
                .body("files", anEmptyMap())
                .body("form", anEmptyMap())
                .body("$", hasKey("json"))
                .body("json", nullValue())
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.'accept-encoding'", equalTo("gzip, br"))
                .body("headers.'user-agent'", startsWith("Apache-HttpClient/"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.'x-forwarded-proto'", equalTo("https"))
                .body("headers.'content-type'", startsWith("text/plain"))
                .body("url", equalTo("https://postman-echo.com/post"))
                .body("headers.'content-length'", equalTo("23"));
    }
}