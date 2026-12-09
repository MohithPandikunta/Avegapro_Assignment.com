package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.ConfigReader;

/**
 * TC-03 (Negative): Verify invalid password displays an error message.
 */

public class TC002_InvalidLoginTest extends BaseClass {

    @Test(groups = {"Regression", "Master"}, description = "TC-03: Verify invalid credentials show error message")
    public void verifyInvalidLoginShowsError() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        loginPage.open(baseUrl);
        loginPage.login(ConfigReader.get("username"), "wrongPassword123");

        Assert.assertFalse(loginPage.getErrorMessage().isBlank(), "Invalid login error alert should be displayed");
        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"), "User should stay on login page");
    }
}
