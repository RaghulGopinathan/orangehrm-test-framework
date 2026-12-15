package com.orangehrm.listeners;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;
import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class TestListener implements ITestListener, IAnnotationTransformer {

    @Override //Now this retry analyzer is common to all test methods
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.startTest(getTestName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if(!result.getTestClass().getName().toLowerCase().contains("api"))
        {
            ExtentManager.logPass(BaseClass.getDriver(),"Test passed successfully!","Screenshot:");
        }
        else
        {
            ExtentManager.logPassAPI("Test passed successfully!");
        }

    }

    @Override
    public void onTestFailure(ITestResult result) {
        if(!result.getTestClass().getName().toLowerCase().contains("api"))
        {
            ExtentManager.logFail(BaseClass.getDriver(),"Test Failed!","Screenshot:");
        }
        else
        {
            ExtentManager.logFailAPI("Test Failed!");
        }

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentManager.logSkip("Test Skipped!");
    }

    @Override
    public void onStart(ITestContext context) {
        ExtentManager.getExtentReports();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentManager.endTest();
    }


    public String getTestName(ITestResult result)
    {
        return result.getMethod().getMethodName();
    }
}
