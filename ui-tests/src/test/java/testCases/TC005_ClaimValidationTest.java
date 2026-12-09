package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.ClaimPage;
import pageObject.DashboardPage;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.ConfigReader;

/**
 * TC-10 (Negative): Verify validation errors when creating a claim without Event and Currency.
 */
public class TC005_ClaimValidationTest extends BaseClass {

    @Test(groups = {"Regression", "Master"}, description = "TC-10: Verify validation errors when Event and Currency are missing")
    public void verifyMissingClaimFieldsShowErrors() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        loginPage.open(baseUrl);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
        new DashboardPage(driver, waitSeconds).isDashboardDisplayed();

        ClaimPage claimPage = new ClaimPage(driver, waitSeconds);
        claimPage.openSubmitClaim(baseUrl);
        claimPage.clickCreateWithoutInputs();

        Assert.assertEquals(claimPage.getFieldErrorCount(), 2, "Expected errors for both Event and Currency");
        Assert.assertTrue(claimPage.areFieldErrorsNonBlank(), "Validation messages should not be blank");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/claim/submitClaim"), "User should stay on Submit Claim page");
    }
}
