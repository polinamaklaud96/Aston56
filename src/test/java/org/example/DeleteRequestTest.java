package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DeleteRequestTest {

    @Test
    void deleteRequest() {
        String requestBody = "This is expected to be sent back as part of response body.";

        given()
                .contentType("text/plain")
                .body(requestBody)
                .when()
                .delete("https://postman-echo.com/delete")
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
                .body("url", equalTo("https://postman-echo.com/delete"))
                .body("headers.'content-length'", equalTo("58"));
    }
}