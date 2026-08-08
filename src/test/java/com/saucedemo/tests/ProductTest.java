package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.TestConstants;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

/**
 * ProductTest — covers TC-006, TC-007, TC-008 from the manual test case document.
 *
 * Demonstrates:
 *  - @BeforeMethod pre-login so each test starts on Products page
 *  - Sorting verification (A-Z, Z-A, Price Low-High)
 *  - List ordering assertions
 */
public class ProductTest extends BaseTest {

    private ProductsPage productsPage;

    // Each test in this class needs to start on the Products page
    @BeforeMethod(alwaysRun = true)
    public void loginBeforeEachTest() {
        productsPage = new LoginPage(driver)
                .open()
                .login(TestConstants.USER_STANDARD, TestConstants.PASSWORD_VALID);
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Pre-condition failed: could not reach Products page");
    }

    // ── TC-006 — Sort A→Z ─────────────────────────────────────────────────────
    @Test(description = "TC-006: Products sorted alphabetically A to Z",
          priority = 1, groups = {"products", "sorting"})
    public void TC006_sortAZ_firstProductShouldBeBackpack() {
        productsPage.sortBy("az");
        List<String> names = productsPage.getProductNames();

        Assert.assertFalse(names.isEmpty(), "Product list should not be empty");
        Assert.assertEquals(names.get(0), TestConstants.PRODUCT_BACKPACK,
                "First product A-Z should be Sauce Labs Backpack");

        // Verify list is alphabetically sorted
        List<String> sorted = names.stream().sorted().toList();
        Assert.assertEquals(names, sorted, "Products not in A-Z order");
    }

    // ── TC-007 — Sort Z→A ─────────────────────────────────────────────────────
    @Test(description = "TC-007: Products sorted alphabetically Z to A",
          priority = 2, groups = {"products", "sorting"})
    public void TC007_sortZA_firstProductShouldBeRedShirt() {
        productsPage.sortBy("za");
        List<String> names = productsPage.getProductNames();

        Assert.assertFalse(names.isEmpty(), "Product list should not be empty");
        Assert.assertEquals(names.get(0), TestConstants.PRODUCT_RED_SHIRT,
                "First product Z-A should be Test.allTheThings() T-Shirt (Red)");

        // Verify reverse-alphabetical order
        List<String> reverseSorted = names.stream().sorted((a, b) -> b.compareTo(a)).toList();
        Assert.assertEquals(names, reverseSorted, "Products not in Z-A order");
    }

    // ── TC-008 — Sort Price Low→High ──────────────────────────────────────────
    @Test(description = "TC-008: Products sorted by price ascending (lowest first)",
          priority = 3, groups = {"products", "sorting"})
    public void TC008_sortPriceLowHigh_pricesShouldAscend() {
        productsPage.sortBy("lohi");
        List<Double> prices = productsPage.getProductPrices();

        Assert.assertFalse(prices.isEmpty(), "Price list should not be empty");

        // Verify each price is <= the next price
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    String.format("Price at index %d ($%.2f) is not <= price at index %d ($%.2f)",
                            i, prices.get(i), i + 1, prices.get(i + 1)));
        }
    }
}
