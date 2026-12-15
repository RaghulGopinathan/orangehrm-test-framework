package com.orangehrm.utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    int initialRetry=0;
    public static final int maxRetry = Integer.parseInt(ConfigReader.getProp().getProperty("retry_count"));

    @Override
    public boolean retry(ITestResult iTestResult) {
        if(initialRetry<maxRetry) {
            initialRetry++;
            return true;
        }
        else
            return false;

    }
}
