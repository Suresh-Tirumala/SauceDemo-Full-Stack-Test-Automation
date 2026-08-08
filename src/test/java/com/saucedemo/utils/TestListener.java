package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * TestListener — TestNG listener that bridges test results into ExtentReports.
 *
 * On failure: captures a screenshot and attaches it as a base64 image in the report.
 * On finish:  flushes the report to disk.
 */
public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {
        // Initialise report early so system info is written before any test runs
        ExtentReportManager.getInstance();
        System.out.println("═══ Test group starting: " + context.getName() + " ═══");
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getDescription();
        if (testName == null || testName.isBlank()) {
            testName = result.getTestClass().getRealClass().getSimpleName()
                    + "#" + result.getName();
        }
        ExtentTest extentTest = ExtentReportManager.createTest(testName,
                result.getMethod().getDescription());
        extentTest.assignCategory(result.getMethod().getGroups());
        System.out.println("▶  START : " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getTest().pass("Test passed");
        System.out.println("✔  PASS  : " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("✘  FAIL  : " + result.getName());

        WebDriver driver = getDriverFromTest(result);
        ExtentTest test  = ExtentReportManager.getTest();

        // Log the failure cause
        if (result.getThrowable() != null) {
            test.fail(result.getThrowable());
            System.out.println("   Reason : " + result.getThrowable().getMessage());
        }

        // Attach screenshot — guard against already-closed window (e.g. DataProvider teardown race)
        if (driver != null) {
            try {
                String screenshotPath = ScreenshotUtils.takeScreenshot(driver, result.getName());
                if (!screenshotPath.isEmpty()) {
                    byte[] imageBytes = Files.readAllBytes(Paths.get(screenshotPath));
                    String base64     = java.util.Base64.getEncoder().encodeToString(imageBytes);
                    test.fail("Screenshot on failure:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64,
                                    result.getName()).build());
                }
            } catch (Exception e) {
                test.warning("Could not capture screenshot (window may already be closed): " + e.getMessage());
                System.err.println("[TestListener] Screenshot skipped: " + e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().skip("Test skipped");
        System.out.println("⊘  SKIP  : " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentReportManager.flush();
        System.out.printf("%n═══ Test group complete: %s ═══%n", context.getName());
        System.out.printf("    Passed : %d  |  Failed : %d  |  Skipped : %d%n%n",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private WebDriver getDriverFromTest(ITestResult result) {
        try {
            Object instance = result.getInstance();
            Class<?> clazz  = instance.getClass();
            while (clazz != null) {
                try {
                    java.lang.reflect.Field f = clazz.getDeclaredField("driver");
                    f.setAccessible(true);
                    Object val = f.get(instance);
                    if (val instanceof WebDriver wd) return wd;
                } catch (NoSuchFieldException ignored) {}
                clazz = clazz.getSuperclass();
            }
        } catch (Exception e) {
            System.err.println("[TestListener] Could not get driver: " + e.getMessage());
        }
        return null;
    }
}
