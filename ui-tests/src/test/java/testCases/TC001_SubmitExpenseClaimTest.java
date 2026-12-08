package testCases;

import java.time.LocalDate;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.ClaimConfigPage;
import pageObject.ClaimPage;
import pageObject.LoginPage;
import testBase.BaseClass;
import utilities.ConfigReader;

/**
 * TC-01: Create and submit a valid expense claim with a positive expense amount.
 */
public class TC001_SubmitExpenseClaimTest extends BaseClass {

    @Test(groups = {"Smoke", "Regression", "Master"}, description = "TC-01: Create and submit an expense claim with valid event, currency, and positive amount")
    public void verifySubmitValidExpenseClaim() {
        LoginPage loginPage = new LoginPage(driver, waitSeconds).open(baseUrl);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
        Assert.assertEquals(loginPage.getHeaderTitle(), "Dashboard", "Expected Dashboard after login");

        // Ensure demo environment has at least one active Claim Event and Expense Type
        String suffix = String.valueOf(System.currentTimeMillis() % 100000);
        ClaimConfigPage configPage = new ClaimConfigPage(driver, waitSeconds);
        configPage.ensureActiveEventExists("QA Client Travel " + suffix);
        configPage.ensureActiveExpenseTypeExists("Travel Allowance " + suffix);

        ClaimPage claimPage = new ClaimPage(driver, waitSeconds).navigateToSubmitClaim();
        claimPage.selectFirstAvailableEvent();
        claimPage.selectFirstAvailableCurrency();
        claimPage.enterRemarks("Automated QA expense claim verification");
        claimPage.clickCreate();
        claimPage.waitForClaimDetailsPage();

        Assert.assertTrue(
                claimPage.getCurrentUrl().contains("/claim/submitClaim/id/"),
                "URL should include created claim ID"
        );

        claimPage.addExpense(LocalDate.now(), "125.50");
        Assert.assertTrue(
                claimPage.getExpenseRowCount() >= 1,
                "At least one expense row should appear after saving expense"
        );

        claimPage.submitClaim();
        String toast = claimPage.getToastMessage();
        Assert.assertFalse(toast.isBlank(), "Confirmation toast should be displayed after submitting claim");
    }
}
