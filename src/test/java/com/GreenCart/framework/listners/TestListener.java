package com.GreenCart.framework.listners;

import com.GreenCart.framework.driver.DriverManager;
import com.GreenCart.framework.utils.ScreenshotUtils;
import com.GreenCart.framework.utils.ThreadBufferAppender;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;
import java.io.PrintWriter;
import java.io.StringWriter;

public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    static {
        ThreadBufferAppender.install();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ThreadBufferAppender.startCapture();
        log.info("START: {}", result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("PASS: {}", result.getName());
        ThreadBufferAppender.stopCapture();   // discard: passing tests get no log
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("FAIL: {} - {}", result.getName(), result.getThrowable());

        Throwable error = result.getThrowable();
        if (error != null) {
            Allure.addAttachment("Stack trace", "text/plain", stackTraceOf(error), ".txt");
        }

        byte[] image = ScreenshotUtils.takeBytes(DriverManager.get());
        if (image != null) {
            Allure.addAttachment("Failure screenshot", new ByteArrayInputStream(image));
        }

        String logText = ThreadBufferAppender.stopCapture();
        if (!logText.isEmpty()) {
            Allure.addAttachment("Log for failed test", "text/plain", logText, ".log");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.info("SKIP: {}", result.getName());
        ThreadBufferAppender.stopCapture();
    }

    @Override
    public void onStart(ITestContext context) {
    }

    @Override
    public void onFinish(ITestContext context) {
    }

    private String stackTraceOf(Throwable throwable) {
        StringWriter sw = new StringWriter();
        throwable.printStackTrace(new PrintWriter(sw));
        return sw.toString();
    }

}