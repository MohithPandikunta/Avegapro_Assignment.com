package tests;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.anEmptyMap;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyOrNullString;

import config.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import java.util.Map;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * Automated REST API tests against JSONPlaceholder using RestAssured + TestNG.
 */
public class ApiTests {

    @BeforeClass(alwaysRun = true)
    public void configureBaseUri() {
        RestAssured.baseURI = ApiConfig.getBaseUrl();
    }

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "GET /posts/1 returns 200 OK with valid fields and JSON schema")
    public void testGetPostByIdSuccessAndSchema() {
        given()
                .accept(ContentType.JSON)
        .when()
                .get("/posts/1")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", not(emptyOrNullString()))
                .body("body", not(emptyOrNullString()))
                .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Test(groups = {"Regression", "Master"}, description = "POST /posts creates a new record and returns 201 with echoed payload")
    public void testCreatePostReturns201WithExpectedFields() {
        Map<String, Object> payload = Map.of(
                "title", "Q4 Travel Expense Claim",
                "body", "Flight and hotel reimbursement request for client audit",
                "userId", 1
        );

        given()
                .contentType(ContentType.JSON)
                .body(payload)
        .when()
                .post("/posts")
        .then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body("id", instanceOf(Integer.class))
                .body("id", greaterThan(0))
                .body("userId", equalTo(1))
                .body("title", equalTo("Q4 Travel Expense Claim"))
                .body("body", equalTo("Flight and hotel reimbursement request for client audit"));
    }

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "GET /posts/99999 returns 404 Not Found for non-existent resource")
    public void testGetNonExistentPostReturns404() {
        given()
                .accept(ContentType.JSON)
        .when()
                .get("/posts/99999")
        .then()
                .statusCode(404)
                .body("$", anEmptyMap());
    }
}
