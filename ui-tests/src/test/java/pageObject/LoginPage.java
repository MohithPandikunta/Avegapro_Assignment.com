package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the OrangeHRM Login page.
 */
public class LoginPage extends BasePage {

    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By invalidCredentialsAlert = By.cssSelector("div.oxd-alert-content--error p");
    private final By dashboardHeader = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");

    public LoginPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "/web/index.php/auth/login");
        waitForVisible(usernameInput);
        return this;
    }

    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
        waitForVisible(dashboardHeader);
    }

    public void attemptInvalidLogin(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);
    }

    public boolean isLoginFormDisplayed() {
        return isDisplayed(usernameInput) && isDisplayed(passwordInput) && isDisplayed(loginButton);
    }

    public String getInvalidCredentialsMessage() {
        return getText(invalidCredentialsAlert);
    }

    public String getHeaderTitle() {
        return getText(dashboardHeader);
    }
}
