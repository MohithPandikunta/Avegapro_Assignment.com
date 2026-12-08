package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for OrangeHRM Login page.
 */
public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By errorAlert = By.cssSelector("div.oxd-alert-content--error p");

    public LoginPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/web/index.php/auth/login");
        isDisplayed(usernameInput);
    }

    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getErrorMessage() {
        return getText(errorAlert);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(usernameInput) && isDisplayed(passwordInput) && isDisplayed(loginButton);
    }
}
