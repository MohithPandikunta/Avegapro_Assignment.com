package pageObject;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for OrangeHRM Login page.
 */
public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = "div.oxd-alert-content--error p")
    private WebElement errorAlert;

    @FindBy(css = "span.oxd-input-field-error-message")
    private List<WebElement> fieldErrorMessages;

    public LoginPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/web/index.php/auth/login");
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
    }

    public void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(usernameInput)).sendKeys(username);
        passwordInput.sendKeys(password);
        clickLogin();
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorAlert)).getText().trim();
    }

    public int getFieldErrorCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(fieldErrorMessages));
        return fieldErrorMessages.size();
    }

    public boolean areFieldErrorsNonBlank() {
        wait.until(ExpectedConditions.visibilityOfAllElements(fieldErrorMessages));
        for (WebElement msg : fieldErrorMessages) {
            if (msg.getText().trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
