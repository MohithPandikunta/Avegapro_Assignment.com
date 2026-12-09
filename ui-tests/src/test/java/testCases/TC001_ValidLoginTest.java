package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.DashboardPage;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.ConfigReader;

/**
 * TC-01 (Positive): Verify login succeeds with valid Admin credentials.
 */


public class TC001_ValidLoginTest extends BaseClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "TC-01: Verify valid user login navigates to Dashboard")
    public void verifyValidLogin() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        loginPage.open(baseUrl);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));

        DashboardPage dashboardPage = new DashboardPage(driver, waitSeconds);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be visible after login");
        Assert.assertFalse(dashboardPage.getHeadingText().isBlank(), "Dashboard heading text should not be blank");
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard/index"), "URL should contain /dashboard/index");
    }
}
