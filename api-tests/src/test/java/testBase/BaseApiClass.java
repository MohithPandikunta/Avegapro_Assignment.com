package testBase;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import utilities.ConfigReader;

/**
 * Base class setting the REST API base URI from config.properties.
 */
public class BaseApiClass {

    @BeforeClass(alwaysRun = true)
    public void setUpApi() {
        RestAssured.baseURI = ConfigReader.getBaseUrl();
    }
}
