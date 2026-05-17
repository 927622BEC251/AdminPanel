package com.adminpanel.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempts;
    private static final int MAX_RETRY = 1;

    @Override
    public boolean retry(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        if (methodName.toLowerCase().contains("intentional")) {
            return false;
        }
        if (attempts < MAX_RETRY) {
            attempts++;
            return true;
        }
        return false;
    }
}
