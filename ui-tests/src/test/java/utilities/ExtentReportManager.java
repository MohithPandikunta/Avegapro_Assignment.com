package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseClass;

/**
 * Generates an ExtentReports dark-theme Spark HTML report under target/extent-reports/.
 */
public class ExtentReportManager implements ITestListener {

    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        Path reportPath = Paths.get("target", "extent-reports", "ExtentReport.html");
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toFile());
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("OrangeHRM UI Automation Report");
        spark.config().setReportName("OrangeHRM Login Functional Testing");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Application", "OrangeHRM Demo");
        extent.setSystemInfo("Module", "Login & Authentication");
        extent.setSystemInfo("Framework", "Selenium + TestNG");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        String browser = result.getTestContext().getCurrentXmlTest().getParameter("browser");
        String prefix = (browser != null && !browser.isBlank()) ? "[" + browser + "] " : "";
        String testName = prefix + result.getTestClass().getName() + "." + result.getMethod().getMethodName();
        ExtentTest test = extent.createTest(testName, result.getMethod().getDescription());
        if (browser != null && !browser.isBlank()) {
            test.assignCategory(browser);
        }
        String[] groups = result.getMethod().getGroups();
        if (groups != null && groups.length > 0) {
            test.assignCategory(groups);
        }
        CURRENT_TEST.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        CURRENT_TEST.get().log(
                Status.PASS,
                result.getMethod().getMethodName() + " got successfully executed"
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest test = CURRENT_TEST.get();
        test.log(Status.FAIL, result.getMethod().getMethodName() + " failed");
        if (result.getThrowable() != null) {
            test.log(Status.INFO, result.getThrowable());
        }

        Object instance = result.getInstance();
        if (instance instanceof BaseClass baseClass) {
            WebDriver driver = baseClass.getDriver();
            if (driver instanceof TakesScreenshot screenshotDriver) {
                try {
                    String base64 = screenshotDriver.getScreenshotAs(OutputType.BASE64);
                    test.fail("Failure screenshot", MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
                } catch (Exception ignored) {
                    // Browser window may already be closed
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        CURRENT_TEST.get().log(
                Status.SKIP,
                result.getMethod().getMethodName() + " was skipped"
        );
    }

    @Override
    public void onFinish(ITestContext context) {
        if (extent != null) {
            extent.flush();
        }
        CURRENT_TEST.remove();
    }
}
