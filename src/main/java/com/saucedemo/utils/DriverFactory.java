package com.saucedemo.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * DriverFactory — creates and configures WebDriver instances.
 * <p>
 * Browser type is controlled by the system property {@code browser}
 * (default: chrome).  Set headless mode with {@code headless=true}.
 * <p>
 * Usage:
 * <pre>
 *   WebDriver driver = DriverFactory.createDriver();
 *   // ... tests ...
 *   driver.quit();
 * </pre>
 * Or override via Maven: {@code mvn test -Dbrowser=firefox -Dheadless=true}
 */
public class DriverFactory {

    // Prevent instantiation
    private DriverFactory() {}

    /**
     * Creates a WebDriver based on the {@code browser} system property.
     * WebDriverManager automatically downloads the matching driver binary.
     */
    public static WebDriver createDriver() {
        String browser  = System.getProperty("browser", "chrome").toLowerCase().trim();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        return switch (browser) {
            case "firefox" -> createFirefoxDriver(headless);
            case "chrome"  -> createChromeDriver(headless);
            default -> {
                System.out.println("[DriverFactory] Unknown browser '" + browser
                        + "', falling back to Chrome.");
                yield createChromeDriver(headless);
            }
        };
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
            "--no-sandbox",
            "--disable-dev-shm-usage",
            "--window-size=1920,1080",
            "--disable-extensions",
            "--disable-gpu"
        );
        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        if (headless) {
            options.addArguments("--headless");
        }
        options.addArguments("--width=1920", "--height=1080");
        return new FirefoxDriver(options);
    }
}
