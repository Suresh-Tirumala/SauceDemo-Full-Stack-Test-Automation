package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the SauceDemo cart page.
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ─────────────────────────────────────────────────────────────
    private final By pageTitle        = By.className("title");
    private final By cartItems        = By.className("cart_item");
    private final By cartItemNames    = By.className("inventory_item_name");
    private final By checkoutButton   = By.id("checkout");
    private final By continueShopBtn  = By.id("continue-shopping");

    // ── Constructor ───────────────────────────────────────────────────────────
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Verification ──────────────────────────────────────────────────────────
    public boolean isOnCartPage() {
        try {
            String title = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
            return title.equalsIgnoreCase("Your Cart");
        } catch (Exception e) {
            return false;
        }
    }

    public int getCartItemCount() {
        // Use findElements (not wait) so empty cart returns 0 instead of timing out
        try {
            Thread.sleep(500); // brief settle for DOM update after removal
        } catch (InterruptedException ignored) {}
        return driver.findElements(cartItems).size();
    }

    public List<String> getCartItemNames() {
        // findElements returns empty list (not exception) when cart is empty
        return driver.findElements(cartItemNames)
                     .stream()
                     .map(WebElement::getText)
                     .collect(Collectors.toList());
    }

    public boolean isItemInCart(String productName) {
        return getCartItemNames().contains(productName);
    }

    // ── Actions ───────────────────────────────────────────────────────────────
    public CartPage removeItem(String productName) {
        String xpath = "//div[text()='" + productName + "']"
                     + "/ancestor::div[@class='cart_item']"
                     + "//button[contains(@id,'remove')]";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
        return this;
    }

    public CheckoutStepOnePage proceedToCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
        return new CheckoutStepOnePage(driver);
    }

    public ProductsPage continueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShopBtn)).click();
        return new ProductsPage(driver);
    }
}
