package listener;

import base.BaseTest;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {

    private final ExtentReports extent = ExtentManager.getInstance();
    private final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest currentTest = test.get();
        currentTest.log(Status.FAIL, result.getThrowable());

        try {
            Object testClass = result.getInstance();
            if (testClass instanceof BaseTest) {
                BaseTest baseTest = (BaseTest) testClass;
                String screenshot = ScreenshotUtil.capture(baseTest.getDriver(), result.getMethod().getMethodName());
                currentTest.addScreenCaptureFromPath(screenshot);
            }
        } catch (RuntimeException e) {
            currentTest.warning("Screenshot was not captured: " + e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip(result.getThrowable());
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        test.remove();
    }
}
