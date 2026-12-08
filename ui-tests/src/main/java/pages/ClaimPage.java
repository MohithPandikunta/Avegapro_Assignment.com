package pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for the OrangeHRM Claim (Expense Claim) module.
 */
public class ClaimPage extends BasePage {

    private final By claimMenuLink = By.xpath("//span[normalize-space()='Claim']/ancestor::a");
    private final By submitClaimTab = By.xpath("//a[normalize-space()='Submit Claim']");
    private final By pageHeading = By.cssSelector("h6.oxd-text--h6");
    private final By selectDropdowns = By.cssSelector("div.oxd-select-text");
    private final By dropdownOptions = By.cssSelector("div[role='listbox'] div[role='option']");
    private final By remarksTextArea = By.cssSelector("textarea.oxd-textarea");
    private final By createButton = By.cssSelector("button[type='submit']");
    private final By fieldErrorMessages = By.cssSelector("span.oxd-input-field-error-message");
    private final By addExpenseButton = By.xpath("//h6[normalize-space()='Expenses']/following::button[normalize-space()='Add'][1]");
    private final By expenseModalHeader = By.xpath("//p[normalize-space()='Add Expense']");
    private final By expenseModalDropdown = By.cssSelector("div.oxd-dialog-sheet div.oxd-select-text");
    private final By expenseDateInput = By.cssSelector("div.oxd-dialog-sheet input[placeholder^='yyyy-']");
    private final By expenseAmountInput = By.xpath("//div[contains(@class,'oxd-dialog-sheet')]//label[normalize-space()='Amount']/following::input[1]");
    private final By saveExpenseButton = By.xpath("//div[contains(@class,'oxd-dialog-sheet')]//button[normalize-space()='Save']");
    private final By submitClaimButton = By.xpath("//button[normalize-space()='Submit']");
    private final By toastMessage = By.cssSelector("div.oxd-toast-content p.oxd-text--toast-message");
    private final By expenseTableRows = By.cssSelector("div.oxd-table-body div.oxd-table-card");
    private final By loadingSpinner = By.cssSelector("div.oxd-loading-spinner");

    public ClaimPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public ClaimPage openSubmitClaimDirectly(String baseUrl) {
        driver.get(baseUrl + "/web/index.php/claim/submitClaim");
        return this;
    }

    public ClaimPage navigateToSubmitClaim() {
        click(claimMenuLink);
        click(submitClaimTab);
        waitForUrlContains("/claim/submitClaim");
        waitForVisible(createButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
        return this;
    }

    public String selectFirstAvailableEvent() {
        return selectFirstNonPlaceholderOption(0);
    }

    public String selectFirstAvailableCurrency() {
        return selectFirstNonPlaceholderOption(1);
    }

    public ClaimPage enterRemarks(String remarks) {
        type(remarksTextArea, remarks);
        return this;
    }

    public ClaimPage clickCreate() {
        click(createButton);
        return this;
    }

    public List<String> getValidationErrors() {
        return waitForAllVisible(fieldErrorMessages)
                .stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    public ClaimPage waitForClaimDetailsPage() {
        waitForUrlContains("/claim/submitClaim/id/");
        waitForVisible(addExpenseButton);
        return this;
    }

    public ClaimPage addExpense(LocalDate date, String amount) {
        click(addExpenseButton);
        waitForVisible(expenseModalHeader);

        // Select the first available Expense Type inside the modal
        waitForClickable(expenseModalDropdown).click();
        List<WebElement> options = waitForAllVisible(dropdownOptions);
        if (options.size() < 2) {
            List<String> optionTexts = options.stream().map(el -> el.getText().trim()).toList();
            throw new IllegalStateException("No expense types available in OrangeHRM demo environment: " + optionTexts);
        }
        options.get(1).click();

        WebElement dateField = waitForVisible(expenseDateInput);
        String placeholder = dateField.getDomAttribute("placeholder");
        DateTimeFormatter formatter = "yyyy-dd-mm".equalsIgnoreCase(placeholder)
                ? DateTimeFormatter.ofPattern("yyyy-dd-MM")
                : DateTimeFormatter.ofPattern("yyyy-MM-dd");
        type(expenseDateInput, date.format(formatter));
        type(expenseAmountInput, amount);
        click(saveExpenseButton);
        waitForVisible(toastMessage);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(expenseModalHeader));
        return this;
    }

    public ClaimPage submitClaim() {
        click(submitClaimButton);
        waitForVisible(toastMessage);
        return this;
    }

    public String getToastMessage() {
        return getText(toastMessage);
    }

    public int getExpenseRowCount() {
        return waitForAllVisible(expenseTableRows).size();
    }

    public String getSectionHeading() {
        return getText(pageHeading);
    }

    private String selectFirstNonPlaceholderOption(int dropdownIndex) {
        List<WebElement> dropdowns = waitForAllVisible(selectDropdowns);
        // Retry opening if async API options are still loading
        wait.until(d -> {
            dropdowns.get(dropdownIndex).click();
            List<WebElement> opts = d.findElements(dropdownOptions);
            if (opts.size() >= 2) {
                return true;
            }
            dropdowns.get(dropdownIndex).click();
            return false;
        });
        List<WebElement> options = waitForAllVisible(dropdownOptions);
        WebElement chosen = options.get(1);
        String chosenText = chosen.getText().trim();
        chosen.click();
        return chosenText;
    }
}
