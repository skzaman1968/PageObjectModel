package com.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.utils.ExtendManager;

public class TestListener implements ITestListener {

    private static ExtentReports extent = ExtendManager.getExtent();
    private ExtentTest test;

    @Override
    public void onStart(ITestContext context) {
        System.out.println("===== TEST SUITE STARTED =====");
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println("===== TEST SUITE FINISHED =====");

        System.out.println("PASSED TESTS : "
                + context.getPassedTests().size());

        System.out.println("FAILED TESTS : "
                + context.getFailedTests().size());

        System.out.println("SKIPPED TESTS : "
                + context.getSkippedTests().size());

        extent.flush(); // Generate Extent Report
    }

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getMethod().getMethodName());

        System.out.println("STARTED : "
                + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.log(Status.PASS, "Test Passed");

        System.out.println("PASSED : "
                + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, result.getThrowable());

        System.out.println("FAILED : "
                + result.getMethod().getMethodName());

        System.out.println("REASON : "
                + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.log(Status.SKIP, "Test Skipped");

        System.out.println("SKIPPED : "
                + result.getMethod().getMethodName());
    }
}