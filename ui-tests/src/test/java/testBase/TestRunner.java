package testBase;

import java.util.List;
import org.testng.TestNG;

/**
 * Java main() entry point to execute the TestNG suite (testng.xml) directly.
 */
public class TestRunner {

    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestSuites(List.of("testng.xml"));
        testng.run();
    }
}
