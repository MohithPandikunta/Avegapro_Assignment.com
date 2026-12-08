package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.ClaimPage;
import pageObject.LoginPage;
import testBase.BaseClass;

/**
 * TC-05: Verify unauthenticated user accessing Submit Claim URL is redirected to Login.
 */
public class TC003_UnauthorizedClaimAccessTest extends BaseClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "TC-05: Verify unauthenticated user accessing Submit Claim URL is redirected to Login")
    public void verifyUnauthorizedAccessRedirectsToLogin() {
        ClaimPage claimPage = new ClaimPage(driver, waitSeconds).openSubmitClaimDirectly(baseUrl);
        claimPage.waitForUrlContains("/auth/login");

        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        Assert.assertTrue(
                loginPage.getCurrentUrl().contains("/auth/login"),
                "Unauthenticated access to Claim page must redirect to login URL"
        );
        Assert.assertTrue(
                loginPage.isLoginFormDisplayed(),
                "Login form inputs and submit button should be visible after redirect"
        );
    }
}
