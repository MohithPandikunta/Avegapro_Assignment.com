package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.LoginPage;
import testBase.BaseClass;

/**
 * TC-04 (Negative): Verify submitting blank Username and Password displays required field errors.
 */
public class TC003_EmptyLoginFieldsTest extends BaseClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "TC-04: Verify blank Username and Password show Required validation errors")
    public void verifyEmptyLoginFieldsShowRequiredErrors() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        loginPage.open(baseUrl);
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getFieldErrorCount(), 2, "Expected validation errors for both Username and Password");
        Assert.assertTrue(loginPage.areFieldErrorsNonBlank(), "Validation error messages should not be blank");
        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"), "User should stay on login page");
    }
}
