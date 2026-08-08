package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for Checkout Step Two — order summary / overview.
 * URL: https://www.saucedemo.com/checkout-step-two.html
 */
public class CheckoutStepTwoPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ─────────────────────────────────────────────────────────────
    private final By pageTitle       = By.className("title");
    private final By itemTotal       = By.className("summary_subtotal_label");
    private final By tax             = By.className("summary_tax_label");
    private final By totalAmount     = By.className("summary_total_label");
    private final By finishButton    = By.id("finish");
    private final By cancelButton    = By.id("cancel");

    // ── Constructor ───────────────────────────────────────────────────────────
    public CheckoutStepTwoPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Verification ──────────────────────────────────────────────────────────
    public boolean isOnCheckoutStepTwo() {
        try {
            String title = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
            return title.equalsIgnoreCase("Checkout: Overview");
        } catch (Exception e) {
            return false;
        }
    }

    public String getItemTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotal)).getText();
    }

    public String getTax() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(tax)).getText();
    }

    public String getTotalAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmount)).getText();
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public CheckoutCompletePage clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
        return new CheckoutCompletePage(driver);
    }

    public ProductsPage clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        return new ProductsPage(driver);
    }
}
