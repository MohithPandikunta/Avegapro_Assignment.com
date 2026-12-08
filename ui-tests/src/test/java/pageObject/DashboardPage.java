package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object for OrangeHRM Dashboard page after login.
 */
public class DashboardPage extends BasePage {

    @FindBy(css = "h6.oxd-topbar-header-breadcrumb-module")
    private WebElement dashboardHeading;

    public DashboardPage(WebDriver driver, int waitSeconds) {
        super(driver, waitSeconds);
    }

    public boolean isDashboardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(dashboardHeading)).isDisplayed();
    }

    public String getHeadingText() {
        return wait.until(ExpectedConditions.visibilityOf(dashboardHeading)).getText().trim();
    }
}
