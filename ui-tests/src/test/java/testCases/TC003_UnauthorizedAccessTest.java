package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.LoginPage;
import testBase.BaseClass;

/**
 * TC-05 (Negative): Verify unauthenticated user accessing protected Claim URL is redirected to Login.
 */
public class TC003_UnauthorizedAccessTest extends BaseClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "TC-05: Verify unauthorized direct URL access redirects to Login")
    public void verifyUnauthorizedAccessRedirectsToLogin() {
        driver.get(baseUrl + "/web/index.php/claim/submitClaim");

        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        loginPage.waitForUrlContains("/auth/login");

        Assert.assertTrue(loginPage.getCurrentUrl().contains("/auth/login"), "Must redirect to login page");
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Login form should be displayed after redirect");
    }
}
