package com.saucedemo.tests;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.TestConstants;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CartTest — covers TC-009, TC-010, TC-011 from the manual test case document.
 *
 * Demonstrates:
 *  - Adding single and multiple items to cart
 *  - Verifying cart badge count
 *  - Removing items and verifying empty cart state
 */
public class CartTest extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true)
    public void loginBeforeEachTest() {
        productsPage = new LoginPage(driver)
                .open()
                .login(TestConstants.USER_STANDARD, TestConstants.PASSWORD_VALID);
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Pre-condition failed: could not reach Products page");
    }

    // ── TC-009 — Add single item ───────────────────────────────────────────────
    @Test(description = "TC-009: Add single item to cart — badge shows 1, item in cart",
          priority = 1, groups = {"cart"})
    public void TC009_addSingleItem_cartShouldContainOneItem() {
        productsPage.addItemToCart(TestConstants.PRODUCT_BACKPACK);

        // Badge should show 1
        Assert.assertEquals(productsPage.getCartCount(), 1,
                "Cart badge should show 1 after adding one item");

        // Navigate to cart and verify item is there
        CartPage cartPage = productsPage.goToCart();
        Assert.assertTrue(cartPage.isOnCartPage(), "Should be on Cart page");
        Assert.assertTrue(cartPage.isItemInCart(TestConstants.PRODUCT_BACKPACK),
                "Cart should contain Sauce Labs Backpack");
        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart should have exactly 1 item");
    }

    // ── TC-010 — Add multiple items ───────────────────────────────────────────
    @Test(description = "TC-010: Add three items to cart — badge shows 3, all items in cart",
          priority = 2, groups = {"cart"})
    public void TC010_addMultipleItems_cartShouldContainAllItems() {
        productsPage.addItemToCart(TestConstants.PRODUCT_BACKPACK);
        productsPage.addItemToCart(TestConstants.PRODUCT_BIKE_LIGHT);
        productsPage.addItemToCart(TestConstants.PRODUCT_BOLT_SHIRT);

        // Badge should show 3
        Assert.assertEquals(productsPage.getCartCount(), 3,
                "Cart badge should show 3 after adding three items");

        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 3,
                "Cart should contain exactly 3 items");
        Assert.assertTrue(cartPage.isItemInCart(TestConstants.PRODUCT_BACKPACK),
                "Cart missing: Sauce Labs Backpack");
        Assert.assertTrue(cartPage.isItemInCart(TestConstants.PRODUCT_BIKE_LIGHT),
                "Cart missing: Sauce Labs Bike Light");
        Assert.assertTrue(cartPage.isItemInCart(TestConstants.PRODUCT_BOLT_SHIRT),
                "Cart missing: Sauce Labs Bolt T-Shirt");
    }

    // ── TC-011 — Remove item from cart ────────────────────────────────────────
    @Test(description = "TC-011: Remove item from cart — cart becomes empty",
          priority = 3, groups = {"cart"})
    public void TC011_removeItem_cartShouldBeEmpty() {
        // Add then go to cart
        productsPage.addItemToCart(TestConstants.PRODUCT_BACKPACK);
        CartPage cartPage = productsPage.goToCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Pre-condition: cart should have 1 item before removal");

        // Remove the item
        cartPage.removeItem(TestConstants.PRODUCT_BACKPACK);

        // Cart should now be empty
        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty after removing the only item");
        Assert.assertFalse(cartPage.isItemInCart(TestConstants.PRODUCT_BACKPACK),
                "Removed item should no longer be in cart");
    }
}
