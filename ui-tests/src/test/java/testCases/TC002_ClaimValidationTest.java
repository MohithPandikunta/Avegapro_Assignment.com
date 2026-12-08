package testCases;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.ClaimPage;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.ConfigReader;

/**
 * TC-03: Verify validation errors when creating a claim with missing mandatory fields.
 */
public class TC002_ClaimValidationTest extends BaseClass {

    @Test(groups = {"Regression", "Master"}, description = "TC-03: Verify Required validation errors when creating a claim with missing mandatory fields")
    public void verifyMissingMandatoryFieldsValidation() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds).open(baseUrl);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));

        ClaimPage claimPage = new ClaimPage(driver, waitSeconds).navigateToSubmitClaim();
        claimPage.clickCreate();

        List<String> errors = claimPage.getValidationErrors();
        Assert.assertEquals(errors.size(), 2, "Expected Required validation errors for both Event and Currency");
        Assert.assertTrue(errors.stream().allMatch(msg -> msg.equals("Required")),
                "Each mandatory dropdown should display 'Required', actual: " + errors);
        Assert.assertTrue(
                claimPage.getCurrentUrl().endsWith("/claim/submitClaim"),
                "User should remain on Submit Claim page when validation fails"
        );
    }
}
