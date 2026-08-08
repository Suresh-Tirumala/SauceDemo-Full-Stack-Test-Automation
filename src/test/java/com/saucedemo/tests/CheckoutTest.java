package com.saucedemo.tests;

import com.saucedemo.pages.*;
import com.saucedemo.utils.TestConstants;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * CheckoutTest — covers TC-012 through TC-015 from the manual test case document.
 *
 * Demonstrates:
 *  - Full end-to-end happy-path checkout flow (TC-012)
 *  - Validation error tests for missing form fields (TC-013, TC-014, TC-015)
 *  - Chained page object navigation through the full checkout funnel
 */
public class CheckoutTest extends BaseTest {

    private CheckoutStepOnePage checkoutStepOne;

    @BeforeMethod(alwaysRun = true)
    public void setupCartAndNavigateToCheckout() {
        // Pre-condition: logged in, 1 item in cart, on Checkout Step One
        ProductsPage productsPage = new LoginPage(driver)
                .open()
                .login(TestConstants.USER_STANDARD, TestConstants.PASSWORD_VALID);

        productsPage.addItemToCart(TestConstants.PRODUCT_BACKPACK);
        CartPage cartPage = productsPage.goToCart();
        checkoutStepOne = cartPage.proceedToCheckout();

        Assert.assertTrue(checkoutStepOne.isOnCheckoutStepOne(),
                "Pre-condition failed: could not reach Checkout Step One");
    }

    // ── TC-012 — Full checkout with valid info ─────────────────────────────────
    @Test(description = "TC-012: Complete checkout flow with valid customer information",
          priority = 1, groups = {"checkout", "smoke"})
    public void TC012_validCheckout_shouldShowOrderConfirmation() {
        CheckoutStepTwoPage stepTwo = checkoutStepOne
                .fillCustomerInfo(
                        TestConstants.CHECKOUT_FIRST_NAME,
                        TestConstants.CHECKOUT_LAST_NAME,
                        TestConstants.CHECKOUT_ZIP_CODE
                )
                .clickContinue();

        Assert.assertTrue(stepTwo.isOnCheckoutStepTwo(),
                "Should be on Checkout Overview (Step Two) page");

        // Verify pricing summary is populated
        Assert.assertFalse(stepTwo.getItemTotal().isEmpty(),
                "Item total should not be empty");
        Assert.assertFalse(stepTwo.getTax().isEmpty(),
                "Tax should not be empty");
        Assert.assertFalse(stepTwo.getTotalAmount().isEmpty(),
                "Total amount should not be empty");

        // Finish the order
        CheckoutCompletePage completePage = stepTwo.clickFinish();
        Assert.assertTrue(completePage.isOrderConfirmed(),
                "Order confirmation page should show 'Thank you for your order!'");
        Assert.assertTrue(completePage.isPonyExpressImageDisplayed(),
                "Pony Express delivery image should be visible on confirmation page");
    }

    // ── TC-013 — Missing first name ────────────────────────────────────────────
    @Test(description = "TC-013: Missing First Name shows 'First Name is required' error",
          priority = 2, groups = {"checkout", "validation"})
    public void TC013_missingFirstName_shouldShowFirstNameError() {
        checkoutStepOne
                .enterLastName(TestConstants.CHECKOUT_LAST_NAME)
                .enterZipCode(TestConstants.CHECKOUT_ZIP_CODE)
                .clickContinueExpectingError();

        Assert.assertTrue(checkoutStepOne.isErrorDisplayed(),
                "Error banner should appear when First Name is missing");
        Assert.assertEquals(checkoutStepOne.getErrorMessage(), TestConstants.ERR_FIRST_NAME_REQUIRED,
                "Error message mismatch for missing First Name");
    }

    // ── TC-014 — Missing last name ─────────────────────────────────────────────
    @Test(description = "TC-014: Missing Last Name shows 'Last Name is required' error",
          priority = 3, groups = {"checkout", "validation"})
    public void TC014_missingLastName_shouldShowLastNameError() {
        checkoutStepOne
                .enterFirstName(TestConstants.CHECKOUT_FIRST_NAME)
                .enterZipCode(TestConstants.CHECKOUT_ZIP_CODE)
                .clickContinueExpectingError();

        Assert.assertTrue(checkoutStepOne.isErrorDisplayed(),
                "Error banner should appear when Last Name is missing");
        Assert.assertEquals(checkoutStepOne.getErrorMessage(), TestConstants.ERR_LAST_NAME_REQUIRED,
                "Error message mismatch for missing Last Name");
    }

    // ── TC-015 — Missing zip code ──────────────────────────────────────────────
    @Test(description = "TC-015: Missing Zip Code shows 'Postal Code is required' error",
          priority = 4, groups = {"checkout", "validation"})
    public void TC015_missingZipCode_shouldShowZipCodeError() {
        checkoutStepOne
                .enterFirstName(TestConstants.CHECKOUT_FIRST_NAME)
                .enterLastName(TestConstants.CHECKOUT_LAST_NAME)
                .clickContinueExpectingError();

        Assert.assertTrue(checkoutStepOne.isErrorDisplayed(),
                "Error banner should appear when Zip Code is missing");
        Assert.assertEquals(checkoutStepOne.getErrorMessage(), TestConstants.ERR_ZIP_REQUIRED,
                "Error message mismatch for missing Zip Code");
    }
}
