package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for OrangeHRM Dashboard page after login.
 */
public class DashboardPage extends BasePage {

    private final By dashboardHeading = By.cssSelector("h6.oxd-topbar-header-breadcrumb-module");

    public DashboardPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeading);
    }

    public String getHeadingText() {
        return getText(dashboardHeading);
    }
}
