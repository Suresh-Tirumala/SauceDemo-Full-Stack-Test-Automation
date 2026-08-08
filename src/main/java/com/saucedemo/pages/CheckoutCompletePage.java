package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the Checkout Complete / Thank You page.
 * URL: https://www.saucedemo.com/checkout-complete.html
 */
public class CheckoutCompletePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ─────────────────────────────────────────────────────────────
    private final By pageTitle       = By.className("title");
    private final By confirmHeader   = By.className("complete-header");
    private final By confirmText     = By.className("complete-text");
    private final By backHomeButton  = By.id("back-to-products");
    private final By ponyExpressImg  = By.className("pony_express");

    // ── Constructor ───────────────────────────────────────────────────────────
    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Verification ──────────────────────────────────────────────────────────
    public boolean isOrderConfirmed() {
        try {
            // First wait for the Back to Products button — confirms page loaded
            wait.until(ExpectedConditions.elementToBeClickable(backHomeButton));
            // Then check the header text
            String header = wait.until(
                ExpectedConditions.visibilityOfElementLocated(confirmHeader)).getText();
            return header.contains("Thank you for your order");
        } catch (Exception e) {
            return false;
        }
    }

    public String getConfirmationHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmHeader)).getText();
    }

    public String getConfirmationText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmText)).getText();
    }

    public boolean isPonyExpressImageDisplayed() {
        try {
            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(ponyExpressImg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public ProductsPage backToProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(backHomeButton)).click();
        return new ProductsPage(driver);
    }
}
