package testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

import io.restassured.http.ContentType;
import java.util.HashMap;
import java.util.Map;
import org.testng.annotations.Test;
import testBase.BaseApiClass;

/**
 * Positive API Test: POST /posts creates a new record and returns 201 Created.
 */
public class TC002_CreatePostTest extends BaseApiClass {

    @Test(groups = {"Regression", "Master"}, description = "POST /posts returns 201 Created with echoed fields")
    public void verifyCreatePost() {
        Map<String, Object> body = new HashMap<>();
        body.put("title", "Q4 Travel Expense Claim");
        body.put("body", "Flight and hotel reimbursement request");
        body.put("userId", 1);

        given()
                .contentType(ContentType.JSON)
                .body(body)
        .when()
                .post("/posts")
        .then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body("id", greaterThan(0))
                .body("userId", equalTo(1))
                .body("title", equalTo("Q4 Travel Expense Claim"))
                .body("body", equalTo("Flight and hotel reimbursement request"));
    }
}
