package listners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;

import com.aventstack.extentreports.*;

import utils.ExtentManager;
import utils.ScreenshotUtil;
import driver.DriverFactory;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();


    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }


    @Override
    public void onTestSuccess(ITestResult result) {

        test.get().pass("Test Passed");
    }


    @Override
    public void onTestFailure(ITestResult result) {

        test.get().fail(result.getThrowable());

        try {

            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(
                            DriverFactory.getDriver(),
                            result.getMethod().getMethodName());

            test.get().addScreenCaptureFromPath(screenshotPath);

        } catch (Exception e) {

            test.get().fail("Screenshot capture failed: " + e.getMessage());
        }
    }


    @Override
    public void onTestSkipped(ITestResult result) {

        test.get().skip(result.getThrowable());
    }


    @Override
    public void onStart(ITestContext context) {

        System.out.println("Test Suite Started");
    }


    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
        System.out.println("Test Suite Finished");
    }
}