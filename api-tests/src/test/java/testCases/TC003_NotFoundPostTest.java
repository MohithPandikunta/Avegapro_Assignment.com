package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import testBase.BaseApiClass;

/**
 * Negative API Test: GET /posts/99999 returns 404 Not Found.
 */
public class TC003_NotFoundPostTest extends BaseApiClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "GET /posts/99999 returns 404 Not Found")
    public void verifyNonExistentPostReturns404() {
        given()
                .accept(ContentType.JSON)
        .when()
                .get("/posts/99999")
        .then()
                .statusCode(404)
                .body(equalTo("{}"));
    }
}
