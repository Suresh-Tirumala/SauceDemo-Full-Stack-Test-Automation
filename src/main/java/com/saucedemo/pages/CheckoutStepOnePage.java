package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for Checkout Step One — customer information form.
 * URL: https://www.saucedemo.com/checkout-step-one.html
 */
public class CheckoutStepOnePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ─────────────────────────────────────────────────────────────
    private final By firstNameField  = By.id("first-name");
    private final By lastNameField   = By.id("last-name");
    private final By zipCodeField    = By.id("postal-code");
    private final By continueButton  = By.id("continue");
    private final By cancelButton    = By.id("cancel");
    private final By errorMessage    = By.cssSelector("[data-test='error']");
    private final By pageTitle       = By.className("title");

    // ── Constructor ───────────────────────────────────────────────────────────
    public CheckoutStepOnePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Verification ──────────────────────────────────────────────────────────
    public boolean isOnCheckoutStepOne() {
        try {
            String title = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
            return title.equalsIgnoreCase("Checkout: Your Information");
        } catch (Exception e) {
            return false;
        }
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    /**
     * Type a value into a form field in a React-compatible way.
     * React intercepts native DOM events; we must fire the 'input' event
     * after setting the value with JS to trigger React's onChange handler.
     */
    private void typeIntoReactField(By locator, String value) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(locator));
        field.click();
        // Use JS to set value and dispatch React-compatible events
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript(
            "var el = arguments[0]; var val = arguments[1];" +
            "var nativeInputValueSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
            "nativeInputValueSetter.call(el, val);" +
            "el.dispatchEvent(new Event('input', {bubbles: true}));" +
            "el.dispatchEvent(new Event('change', {bubbles: true}));",
            field, value);
    }

    public CheckoutStepOnePage enterFirstName(String firstName) {
        typeIntoReactField(firstNameField, firstName);
        return this;
    }

    public CheckoutStepOnePage enterLastName(String lastName) {
        typeIntoReactField(lastNameField, lastName);
        return this;
    }

    public CheckoutStepOnePage enterZipCode(String zipCode) {
        typeIntoReactField(zipCodeField, zipCode);
        return this;
    }

    /**
     * Fill all three required fields at once.
     */
    public CheckoutStepOnePage fillCustomerInfo(String firstName, String lastName, String zipCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
        return this;
    }

    public CheckoutStepTwoPage clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        return new CheckoutStepTwoPage(driver);
    }

    /**
     * Use when validation error is expected — stays on Step One.
     */
    public CheckoutStepOnePage clickContinueExpectingError() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
        return this;
    }

    public CartPage clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
        return new CartPage(driver);
    }

    // ── Assertions / Getters ──────────────────────────────────────────────────
    public boolean isErrorDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}
