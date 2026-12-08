package pageObject;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for OrangeHRM Claim Configuration (Events and Expense Types).
 */
public class ClaimConfigPage extends BasePage {

    private final By claimMenuLink = By.xpath("//span[normalize-space()='Claim']/ancestor::a");
    private final By configurationTab = By
            .xpath("//span[contains(@class,'oxd-topbar-body-nav-tab-item') and normalize-space()='Configuration']");
    private final By eventsMenuItem = By
            .xpath("//ul[contains(@class,'oxd-dropdown-menu')]//a[normalize-space()='Events']");
    private final By expenseTypesMenuItem = By
            .xpath("//ul[contains(@class,'oxd-dropdown-menu')]//a[normalize-space()='Expense Types']");
    private final By addButton = By.xpath("//button[normalize-space()='Add']");
    private final By nameInput = By.cssSelector("form.oxd-form input.oxd-input");
    private final By activeCheckbox = By.cssSelector("form.oxd-form input[type='checkbox']");
    private final By activeSwitch = By.cssSelector("form.oxd-form span.oxd-switch-input");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By activeRowBadge = By
            .xpath("//div[contains(@class,'oxd-table-card')]//div[normalize-space()='Active']");
    private final By loadingSpinner = By.cssSelector("div.oxd-loading-spinner");
    private final By toastMessage = By.cssSelector("div.oxd-toast-content p.oxd-text--toast-message");

    public ClaimConfigPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public void ensureActiveEventExists(String eventName) {
        openConfigurationPage(eventsMenuItem);
        if (driver.findElements(activeRowBadge).isEmpty()) {
            createActiveRecord(eventName);
        }
    }

    public void ensureActiveExpenseTypeExists(String expenseTypeName) {
        openConfigurationPage(expenseTypesMenuItem);
        if (driver.findElements(activeRowBadge).isEmpty()) {
            createActiveRecord(expenseTypeName);
        }
    }

    private void createActiveRecord(String name) {
        click(addButton);
        waitForVisible(nameInput);
        type(nameInput, name);

        List<WebElement> checkboxes = driver.findElements(activeCheckbox);
        if (!checkboxes.isEmpty() && !checkboxes.get(0).isSelected()) {
            click(activeSwitch);
        }

        click(saveButton);
        waitForVisible(toastMessage);
    }

    private void openConfigurationPage(By menuItem) {
        click(claimMenuLink);
        click(configurationTab);
        click(menuItem);
        waitForVisible(addButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingSpinner));
    }
}
