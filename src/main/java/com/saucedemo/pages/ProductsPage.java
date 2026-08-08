package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object for the SauceDemo products/inventory page.
 * URL: https://www.saucedemo.com/inventory.html
 */
public class ProductsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ─────────────────────────────────────────────────────────────
    private final By pageTitle       = By.className("title");
    private final By sortDropdown    = By.className("product_sort_container");
    private final By productNames    = By.className("inventory_item_name");
    private final By productPrices   = By.className("inventory_item_price");
    private final By cartIcon        = By.className("shopping_cart_link");
    private final By cartBadge       = By.className("shopping_cart_badge");
    private final By burgerMenu      = By.id("react-burger-menu-btn");
    private final By logoutLink      = By.id("logout_sidebar_link");

    // ── Constructor ───────────────────────────────────────────────────────────
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ── Verification ──────────────────────────────────────────────────────────
    public boolean isOnProductsPage() {
        try {
            String title = wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
            return title.equalsIgnoreCase("Products");
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    // ── Sorting ───────────────────────────────────────────────────────────────
    /**
     * Sort options: "az", "za", "lohi", "hilo"
     */
    public ProductsPage sortBy(String sortOption) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        new Select(dropdown).selectByValue(sortOption);
        return this;
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames));
        return driver.findElements(productNames)
                     .stream()
                     .map(WebElement::getText)
                     .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productPrices));
        return driver.findElements(productPrices)
                     .stream()
                     .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                     .collect(Collectors.toList());
    }

    // ── Cart Actions ──────────────────────────────────────────────────────────
    /**
     * Adds a product to cart by its exact display name.
     */
    public ProductsPage addItemToCart(String productName) {
        // Build XPath to find "Add to cart" button next to the named product
        String xpath = "//div[text()='" + productName + "']"
                     + "/ancestor::div[@class='inventory_item']"
                     + "//button[contains(@id,'add-to-cart')]";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
        return this;
    }

    public ProductsPage removeItemFromCart(String productName) {
        String xpath = "//div[text()='" + productName + "']"
                     + "/ancestor::div[@class='inventory_item']"
                     + "//button[contains(@id,'remove')]";
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
        return this;
    }

    public int getCartCount() {
        try {
            return Integer.parseInt(
                wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge)).getText()
            );
        } catch (Exception e) {
            return 0;
        }
    }

    public CartPage goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        return new CartPage(driver);
    }

    // ── Navigation ────────────────────────────────────────────────────────────
    public LoginPage logout() {
        wait.until(ExpectedConditions.elementToBeClickable(burgerMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
        return new LoginPage(driver);
    }
}
