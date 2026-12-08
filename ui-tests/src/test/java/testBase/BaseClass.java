package testBase;

import java.time.Duration;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utilities.ConfigReader;

/**
 * Base class managing cross-browser WebDriver setup and teardown for UI tests.
 */
public abstract class BaseClass {

    protected WebDriver driver;
    protected String baseUrl;
    protected int waitSeconds;

    @Parameters({"browser"})
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("") String browserParam) {
        baseUrl = ConfigReader.get("baseUrl");
        waitSeconds = ConfigReader.getInt("explicitWaitSeconds");
        boolean headless = ConfigReader.getBoolean("headless");

        String cliBrowser = System.getProperty("cliBrowser");
        String browser = (cliBrowser != null && !cliBrowser.isBlank() && !cliBrowser.startsWith("${"))
                ? cliBrowser.trim()
                : (browserParam != null && !browserParam.isBlank() ? browserParam.trim() : ConfigReader.get("browser"));

        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }
                chromeOptions.addArguments("--window-size=1440,900", "--no-sandbox", "--disable-dev-shm-usage");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("-headless");
                }
                driver = new FirefoxDriver(firefoxOptions);
                driver.manage().window().setSize(new Dimension(1440, 900));
                break;

            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                }
                edgeOptions.addArguments("--window-size=1440,900");
                driver = new EdgeDriver(edgeOptions);
                break;

            case "safari":
                if (headless) {
                    throw new IllegalArgumentException("Safari does not support headless mode; set -Dheadless=false");
                }
                driver = new SafariDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    public WebDriver getDriver() {
        return driver;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
