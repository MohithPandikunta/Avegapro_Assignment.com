package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.ClaimPage;
import pageObject.DashboardPage;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.ConfigReader;

/**
 * TC-08 (Positive): Submit a valid expense claim with a positive amount.
 */
public class TC004_SubmitClaimTest extends BaseClass {

    @Test(groups = { "Smoke", "Regression",
            "Master" }, description = "TC-08: Submit a valid expense claim with amount 125.50")
    public void verifySubmitValidExpenseClaim() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds);
        loginPage.open(baseUrl);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
        new DashboardPage(driver, waitSeconds).isDashboardDisplayed();

        ClaimPage claimPage = new ClaimPage(driver, waitSeconds);
        claimPage.openSubmitClaim(baseUrl);
        claimPage.createClaim("QA Expense Claim Verification");

        Assert.assertTrue(driver.getCurrentUrl().contains("/claim/submitClaim/id/"), "URL should contain claim ID");

        claimPage.addExpense("125.50");
        Assert.assertTrue(claimPage.getExpenseRowCount() >= 1, "Expense row should be added");

        claimPage.submitClaim();
        Assert.assertFalse(claimPage.getToastMessage().isBlank(), "Confirmation toast should be displayed");
    }
}
