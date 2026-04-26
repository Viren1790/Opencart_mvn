package utilities;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;

import testCases.BaseTest;

public class TestListener implements ITestListener {

    ExtentReports extent = ExtentReportManager.getReportInstance();
    ExtentTest test;

    // Thread safe (important for parallel execution)
    ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        System.out.println("===== Test Execution Started =====");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getMethod().getMethodName());
        extentTest.set(test);

        extentTest.get().info("Test Started: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        extentTest.get().pass("Test Passed ✅");
    }


    @Override
    public void onTestFailure(ITestResult result) {

        extentTest.get().fail(result.getThrowable());

        Object testClass = result.getInstance();
        WebDriver driver = ((testCases.BaseTest) testClass).driver;

        try {
            String screenshotPath = ((testCases.BaseTest) testClass)
                    .captureScreen(result.getMethod().getMethodName());

            extentTest.get().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }

        extentTest.get().fail("Test Failed ❌");
    }
    
    @Override
    public void onFinish(ITestContext context) {
        extent.flush();   // this writes report to file
    }
}