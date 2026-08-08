package com.saucedemo.tests;

import com.saucedemo.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

/**
 * BaseTest — all test classes extend this.
 * <p>
 * Responsibilities:
 * <ul>
 *   <li>Create and quit the WebDriver via {@link DriverFactory}</li>
 *   <li>Configure global timeouts</li>
 *   <li>Expose {@code driver} so that {@code TestListener} can retrieve it
 *       via reflection for screenshot capture.</li>
 * </ul>
 */
public class BaseTest {

    // Accessible to TestListener via reflection — do NOT rename without
    // updating TestListener#getDriverFromTest().
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        driver = DriverFactory.createDriver();
        // Page-load timeout (hard ceiling for page navigation)
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        // Never use implicit waits alongside explicit waits — leads to
        // unpredictable timing. Keep implicitlyWait at 0.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
