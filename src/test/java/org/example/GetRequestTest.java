package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetRequestTest {

    @Test
    void getRequest() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("https://postman-echo.com/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.'accept-encoding'", equalTo("gzip, br"))
                .body("headers.'user-agent'", startsWith("Apache-HttpClient/"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.'x-forwarded-proto'", equalTo("https"))
                .body("url", equalTo("https://postman-echo.com/get?foo1=bar1&foo2=bar2"))
                .body("args.size()", equalTo(2));
    }
}
