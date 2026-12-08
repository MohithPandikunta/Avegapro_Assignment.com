package tests;

import config.ConfigReader;
import java.time.LocalDate;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ClaimConfigPage;
import pages.ClaimPage;
import pages.LoginPage;

/**
 * Automated UI tests covering core positive and negative scenarios from the Claim test plan.
 */
public class ClaimTests extends BaseTest {

    @Test(groups = {"Positive", "Claim"}, description = "TC-01: Create and submit an expense claim with valid event, currency, and positive amount")
    public void testSubmitValidExpenseClaim() {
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

    @Test(groups = {"Negative", "Claim"}, description = "TC-03: Verify Required validation errors when creating a claim with missing mandatory fields")
    public void testCreateClaimWithMissingMandatoryFieldsShowsErrors() {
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

    @Test(groups = {"Negative", "Security"}, description = "TC-05: Verify unauthenticated user accessing Submit Claim URL is redirected to Login")
    public void testUnauthorizedAccessRedirectsToLogin() {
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
