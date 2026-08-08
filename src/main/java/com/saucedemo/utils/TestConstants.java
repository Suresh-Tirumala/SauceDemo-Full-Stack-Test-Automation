package com.saucedemo.utils;

/**
 * TestConstants — single source of truth for URLs, credentials, and
 * any magic strings used across the test suite.
 *
 * Keeping constants here means one change propagates everywhere.
 */
public final class TestConstants {

    // Prevent instantiation
    private TestConstants() {}

    // ── Application URLs ──────────────────────────────────────────────────────
    public static final String BASE_URL        = "https://www.saucedemo.com/";
    public static final String INVENTORY_URL   = BASE_URL + "inventory.html";
    public static final String CART_URL        = BASE_URL + "cart.html";
    public static final String CHECKOUT_ONE    = BASE_URL + "checkout-step-one.html";
    public static final String CHECKOUT_TWO    = BASE_URL + "checkout-step-two.html";
    public static final String CHECKOUT_DONE   = BASE_URL + "checkout-complete.html";

    // ── Standard Credentials (published on the SauceDemo login page) ──────────
    /** Standard user — full access, no issues. */
    public static final String USER_STANDARD       = "standard_user";

    /** Locked-out user — login should be rejected. */
    public static final String USER_LOCKED_OUT     = "locked_out_user";

    /** Problem user — images are broken, used for UI defect detection. */
    public static final String USER_PROBLEM        = "problem_user";

    /** Performance-glitch user — pages load slowly, used for timing tests. */
    public static final String USER_PERF_GLITCH    = "performance_glitch_user";

    /** The shared password for all demo accounts. */
    public static final String PASSWORD_VALID      = "secret_sauce";

    /** An intentionally wrong password for negative tests. */
    public static final String PASSWORD_WRONG      = "wrong_password_123";

    // ── Product Names (as displayed on the inventory page) ───────────────────
    public static final String PRODUCT_BACKPACK    = "Sauce Labs Backpack";
    public static final String PRODUCT_BIKE_LIGHT  = "Sauce Labs Bike Light";
    public static final String PRODUCT_BOLT_SHIRT  = "Sauce Labs Bolt T-Shirt";
    public static final String PRODUCT_FLEECE      = "Sauce Labs Fleece Jacket";
    public static final String PRODUCT_ONESIE      = "Sauce Labs Onesie";
    public static final String PRODUCT_RED_SHIRT   = "Test.allTheThings() T-Shirt (Red)";

    // ── Expected Error Messages ───────────────────────────────────────────────
    public static final String ERR_LOCKED_OUT =
            "Epic sadface: Sorry, this user has been locked out.";
    public static final String ERR_WRONG_CREDENTIALS =
            "Epic sadface: Username and password do not match any user in this service";
    public static final String ERR_USERNAME_REQUIRED =
            "Epic sadface: Username is required";
    public static final String ERR_PASSWORD_REQUIRED =
            "Epic sadface: Password is required";
    public static final String ERR_FIRST_NAME_REQUIRED =
            "Error: First Name is required";
    public static final String ERR_LAST_NAME_REQUIRED =
            "Error: Last Name is required";
    public static final String ERR_ZIP_REQUIRED =
            "Error: Postal Code is required";

    // ── Checkout — sample customer data ──────────────────────────────────────
    public static final String CHECKOUT_FIRST_NAME = "John";
    public static final String CHECKOUT_LAST_NAME  = "Doe";
    public static final String CHECKOUT_ZIP_CODE   = "10001";

    // ── Timeouts (seconds) ────────────────────────────────────────────────────
    public static final int IMPLICIT_WAIT    = 0;   // Always use explicit waits
    public static final int EXPLICIT_WAIT    = 10;
    public static final int PAGE_LOAD_WAIT   = 30;
}
