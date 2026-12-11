package pageObject;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ClaimPage extends BasePage {

    @FindBy(css = "div.oxd-select-text")
    private List<WebElement> claimDropdowns;

    @FindBy(css = "div[role='listbox'] div[role='option']")
    private List<WebElement> dropdownOptions;

    @FindBy(css = "textarea.oxd-textarea")
    private WebElement remarksInput;

    @FindBy(css = "button[type='submit']")
    private WebElement createButton;

    @FindBy(css = "span.oxd-input-field-error-message")
    private List<WebElement> fieldErrors;

    @FindBy(css = "div.orangehrm-action-header button")
    private WebElement addExpenseButton;

    @FindBy(css = "div.oxd-dialog-sheet")
    private WebElement expenseModal;

    @FindBy(css = "div.oxd-dialog-sheet div.oxd-select-text")
    private WebElement expenseTypeDropdown;

    @FindBy(css = "div.oxd-dialog-sheet input[placeholder^='yyyy-']")
    private WebElement expenseDateInput;

    @FindBy(xpath = "(//div[contains(@class,'oxd-dialog-sheet')]//input)[2]")
    private WebElement expenseAmountInput;

    @FindBy(css = "div.oxd-dialog-sheet button[type='submit']")
    private WebElement saveExpenseButton;

    @FindBy(css = "button.oxd-button--secondary")
    private WebElement submitClaimButton;

    @FindBy(css = "div.oxd-table-body div.oxd-table-card")
    private List<WebElement> expenseRows;

    @FindBy(css = "div.oxd-toast-content p.oxd-text--toast-message")
    private WebElement toastMessage;

    @FindBy(css = "div.oxd-loading-spinner")
    private List<WebElement> loadingSpinners;

    @FindBy(css = "li.oxd-topbar-body-nav-tab.--parent")
    private WebElement configurationTab;

    @FindBy(css = "ul.oxd-dropdown-menu a")
    private List<WebElement> topBarMenuLinks;

    @FindBy(css = "div.orangehrm-header-container button")
    private WebElement configAddButton;

    @FindBy(css = "form.oxd-form input.oxd-input")
    private WebElement configNameInput;

    @FindBy(css = "form.oxd-form input[type='checkbox']")
    private List<WebElement> configActiveCheckboxes;

    @FindBy(css = "form.oxd-form span.oxd-switch-input")
    private WebElement configActiveSwitch;

    public ClaimPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public void openSubmitClaim(String baseUrl) {
        driver.get(baseUrl + "/web/index.php/claim/submitClaim");
        wait.until(ExpectedConditions.visibilityOf(createButton));
        wait.until(ExpectedConditions.invisibilityOfAllElements(loadingSpinners));
    }

    public void createClaim(String remarks) {
        wait.until(ExpectedConditions.visibilityOfAllElements(claimDropdowns));
        if (!trySelectFirstOption(claimDropdowns.get(0))) {
            String claimFormUrl = driver.getCurrentUrl();
            createActiveConfigRecord(0, "QA Travel Event " + (System.currentTimeMillis() % 10000));
            driver.get(claimFormUrl);
            wait.until(ExpectedConditions.visibilityOf(createButton));
            wait.until(ExpectedConditions.invisibilityOfAllElements(loadingSpinners));
            wait.until(ExpectedConditions.visibilityOfAllElements(claimDropdowns));
            selectFirstOption(claimDropdowns.get(0));
        }
        selectFirstOption(claimDropdowns.get(1));
        wait.until(ExpectedConditions.visibilityOf(remarksInput)).sendKeys(remarks);
        wait.until(ExpectedConditions.elementToBeClickable(createButton)).click();
        wait.until(ExpectedConditions.urlContains("/claim/submitClaim/id/"));
    }

    public void clickCreateWithoutInputs() {
        wait.until(ExpectedConditions.elementToBeClickable(createButton)).click();
    }

    public int getFieldErrorCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(fieldErrors));
        return fieldErrors.size();
    }

    public boolean areFieldErrorsNonBlank() {
        wait.until(ExpectedConditions.visibilityOfAllElements(fieldErrors));
        for (WebElement err : fieldErrors) {
            if (err.getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public void addExpense(String amount) {
        wait.until(ExpectedConditions.elementToBeClickable(addExpenseButton)).click();
        wait.until(ExpectedConditions.visibilityOf(expenseModal));

        if (!trySelectFirstOption(expenseTypeDropdown)) {
            String claimDetailUrl = driver.getCurrentUrl();
            driver.navigate().refresh();
            createActiveConfigRecord(1, "QA Travel Expense " + (System.currentTimeMillis() % 10000));
            driver.get(claimDetailUrl);
            wait.until(ExpectedConditions.elementToBeClickable(addExpenseButton)).click();
            wait.until(ExpectedConditions.visibilityOf(expenseModal));
            selectFirstOption(expenseTypeDropdown);
        }

        wait.until(ExpectedConditions.visibilityOf(expenseDateInput));
        String placeholder = expenseDateInput.getDomAttribute("placeholder");
        DateTimeFormatter formatter = "yyyy-dd-mm".equalsIgnoreCase(placeholder)
                ? DateTimeFormatter.ofPattern("yyyy-dd-MM")
                : DateTimeFormatter.ofPattern("yyyy-MM-dd");
        expenseDateInput.sendKeys(LocalDate.now().format(formatter));

        expenseAmountInput.sendKeys(amount);
        wait.until(ExpectedConditions.elementToBeClickable(saveExpenseButton)).click();
        wait.until(ExpectedConditions.visibilityOf(toastMessage));
        wait.until(ExpectedConditions.invisibilityOf(expenseModal));
    }

    public int getExpenseRowCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(expenseRows));
        return expenseRows.size();
    }

    public void submitClaim() {
        wait.until(ExpectedConditions.elementToBeClickable(submitClaimButton)).click();
        wait.until(ExpectedConditions.visibilityOf(toastMessage));
    }

    public String getToastMessage() {
        return wait.until(ExpectedConditions.visibilityOf(toastMessage)).getText().trim();
    }

    private void selectFirstOption(WebElement dropdown) {
        String[] lastFound = { "empty" };
        if (!trySelectFirstOption(dropdown, lastFound)) {
            throw new IllegalStateException("No selectable options found in dropdown (found: " + lastFound[0] + ")");
        }
    }

    private boolean trySelectFirstOption(WebElement dropdown) {
        return trySelectFirstOption(dropdown, new String[] { "empty" });
    }

    private boolean trySelectFirstOption(WebElement dropdown, String[] lastFound) {
        WebDriverWait dropdownWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        dropdownWait.pollingEvery(Duration.ofSeconds(1));
        try {
            return dropdownWait.until(d -> {
                wait.until(ExpectedConditions.invisibilityOfAllElements(loadingSpinners));
                wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();
                wait.until(ExpectedConditions.visibilityOfAllElements(dropdownOptions));
                if (dropdownOptions.size() >= 2) {
                    dropdownOptions.get(1).click();
                    return true;
                }
                lastFound[0] = dropdownOptions.isEmpty() ? "empty" : dropdownOptions.get(0).getText().trim();
                dropdown.click();
                return false;
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    private void createActiveConfigRecord(int menuIndex, String name) {
        wait.until(ExpectedConditions.elementToBeClickable(configurationTab)).click();
        wait.until(ExpectedConditions.visibilityOfAllElements(topBarMenuLinks));
        topBarMenuLinks.get(menuIndex).click();
        wait.until(ExpectedConditions.visibilityOf(configAddButton));
        wait.until(ExpectedConditions.invisibilityOfAllElements(loadingSpinners));

        wait.until(ExpectedConditions.elementToBeClickable(configAddButton)).click();
        wait.until(ExpectedConditions.visibilityOf(configNameInput)).sendKeys(name);
        if (!configActiveCheckboxes.isEmpty() && !configActiveCheckboxes.get(0).isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(configActiveSwitch)).click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(createButton)).click();
        wait.until(ExpectedConditions.visibilityOf(toastMessage));
    }
}
