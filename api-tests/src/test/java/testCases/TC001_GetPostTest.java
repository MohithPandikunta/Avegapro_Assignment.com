package testCases;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import testBase.BaseApiClass;

/**
 * Positive API Test: GET /posts/1 returns 200 OK with valid fields and JSON schema.
 */
public class TC001_GetPostTest extends BaseApiClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "GET /posts/1 returns 200 OK and matches JSON schema")
    public void verifyGetPostById() {
        given()
                .accept(ContentType.JSON)
        .when()
                .get("/posts/1")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", notNullValue())
                .body("body", notNullValue())
                .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }
}
