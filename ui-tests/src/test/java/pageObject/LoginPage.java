package pageObject;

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
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorAlert)).getText().trim();
    }

    public void waitForLoginPage() {
        wait.until(ExpectedConditions.urlContains("/auth/login"));
    }

    public boolean isLoginFormDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(usernameInput)).isDisplayed()
                && passwordInput.isDisplayed()
                && loginButton.isDisplayed();
    }
}
