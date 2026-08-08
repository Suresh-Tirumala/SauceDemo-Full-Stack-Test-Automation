package com.saucedemo.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ScreenshotUtils — captures a browser screenshot and saves it to
 * {@code test-output/screenshots/} with a timestamped filename.
 *
 * Called from the TestNG listener on test failure, and can also be
 * called manually mid-test for evidence capture.
 */
public class ScreenshotUtils {

    private static final String SCREENSHOT_DIR = "test-output/screenshots/";
    private static final DateTimeFormatter TIMESTAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    // Prevent instantiation
    private ScreenshotUtils() {}

    /**
     * Takes a screenshot and saves it to the screenshots folder.
     *
     * @param driver    Active WebDriver instance
     * @param testName  Used as part of the filename
     * @return Absolute path to the saved screenshot, or empty string on failure
     */
    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            // Ensure output directory exists
            Path dir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);

            // Capture screenshot bytes
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // Build filename: TestName_20240101_123456_789.png
            String timestamp  = LocalDateTime.now().format(TIMESTAMP);
            String safeName   = testName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            String fileName   = safeName + "_" + timestamp + ".png";
            Path   targetPath = dir.resolve(fileName);

            Files.copy(screenshot.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("[ScreenshotUtils] Screenshot saved: " + targetPath.toAbsolutePath());
            return targetPath.toAbsolutePath().toString();

        } catch (IOException e) {
            System.err.println("[ScreenshotUtils] Failed to save screenshot: " + e.getMessage());
            return "";
        }
    }
}
