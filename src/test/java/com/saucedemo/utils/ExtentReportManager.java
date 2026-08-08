package com.saucedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ExtentReportManager — singleton wrapper around ExtentReports.
 * <p>
 * Creates one HTML report per test run at:
 *   {@code test-output/ExtentReport_<timestamp>.html}
 * <p>
 * Usage from a TestNG listener:
 * <pre>
 *   ExtentTest test = ExtentReportManager.createTest("TC-001", "Valid Login");
 *   test.pass("Login successful");
 *   ExtentReportManager.flush(); // called in onFinish()
 * </pre>
 */
public class ExtentReportManager {

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    private static final String REPORT_DIR  = "test-output/";
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    // Prevent instantiation
    private ExtentReportManager() {}

    /**
     * Initialise the report (call once in suite @BeforeSuite or onStart listener).
     */
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            String timestamp  = LocalDateTime.now().format(FMT);
            String reportPath = REPORT_DIR + "ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("SauceDemo Test Report");
            spark.config().setReportName("Full-Stack Test Automation — SauceDemo");
            spark.config().setEncoding("UTF-8");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "SauceDemo");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Base URL",    "https://www.saucedemo.com/");
            extent.setSystemInfo("Browser",
                    System.getProperty("browser", "chrome"));
            extent.setSystemInfo("Java Version",
                    System.getProperty("java.version"));
        }
        return extent;
    }

    /** Create a new test entry in the report. Thread-safe. */
    public static ExtentTest createTest(String testName, String description) {
        ExtentTest test = getInstance().createTest(testName, description);
        testThread.set(test);
        return test;
    }

    /** Get the current thread's test instance. */
    public static ExtentTest getTest() {
        return testThread.get();
    }

    /** Write the report to disk. Call in suite onFinish. */
    public static void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
