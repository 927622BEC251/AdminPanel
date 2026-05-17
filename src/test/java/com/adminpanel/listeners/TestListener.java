package com.adminpanel.listeners;

import com.adminpanel.utils.ScreenshotUtil;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = ExtentReportManager.getReport()
                .createTest(result.getMethod().getMethodName())
                .assignCategory(result.getTestClass().getRealClass().getSimpleName());
        TEST.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().log(Status.PASS, "Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String screenshotPath = ScreenshotUtil.capture(result.getMethod().getMethodName());
        TEST.get().log(Status.FAIL, result.getThrowable());
        try {
            TEST.get().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception exception) {
            TEST.get().warning("Screenshot captured but could not be attached: " + screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        TEST.get().log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flush();
        TEST.remove();
    }
}
