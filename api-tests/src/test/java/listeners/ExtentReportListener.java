package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Generates an ExtentReports dark-theme Spark HTML report under target/extent-reports/.
 */
public class ExtentReportListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> CURRENT_TEST = new ThreadLocal<>();
    private ExtentReports extent;

    @Override
    public void onStart(ITestContext context) {
        Path reportPath = Paths.get("target", "extent-reports", "ExtentReport.html");
        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toFile());
        spark.config().setTheme(Theme.DARK);
        spark.config().setDocumentTitle("JSONPlaceholder API Automation Report");
        spark.config().setReportName("JSONPlaceholder REST API Testing");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("API", "JSONPlaceholder");
        extent.setSystemInfo("Framework", "RestAssured + TestNG");
        extent.setSystemInfo("OS", System.getProperty("os.name"));
        extent.setSystemInfo("Java Version", System.getProperty("java.version"));
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getTestClass().getName() + "." + result.getMethod().getMethodName();
        ExtentTest test = extent.createTest(testName, result.getMethod().getDescription());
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
