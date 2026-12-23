package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.config.RestAssuredConfig.config;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.hamcrest.Matchers.*;

public class PostFormDataTest {

    @Test
    void postFormData() {
        given()
                .config(config().encoderConfig(
                        encoderConfig()
                                .appendDefaultContentCharsetToContentTypeIfUndefined(false)))
                .contentType("application/x-www-form-urlencoded")
                .body("foo1=bar1&foo2=bar2")
                .when()
                .post("https://postman-echo.com/post")
                .then()
                .statusCode(200)
                .body("args", anEmptyMap())
                .body("data", equalTo(""))
                .body("files", anEmptyMap())
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"))
                .body("json.foo1", equalTo("bar1"))
                .body("json.foo2", equalTo("bar2"))
                .body("headers.host", equalTo("postman-echo.com"))
                .body("headers.'accept-encoding'", equalTo("gzip, br"))
                .body("headers.'user-agent'", startsWith("Apache-HttpClient/"))
                .body("headers.accept", equalTo("*/*"))
                .body("headers.'x-forwarded-proto'", equalTo("https"))
                .body("headers.'content-type'", equalTo("application/x-www-form-urlencoded"))
                .body("url", equalTo("https://postman-echo.com/post"))
                .body("headers.'content-length'", equalTo("19"))
                .body("form.size()", equalTo(2))
                .body("json.size()", equalTo(2));
    }
}