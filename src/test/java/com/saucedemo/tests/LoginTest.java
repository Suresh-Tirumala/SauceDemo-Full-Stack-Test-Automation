package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.TestConstants;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.InputStreamReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * LoginTest — covers TC-001 through TC-005 from the manual test case document.
 *
 * Demonstrates:
 *  - @DataProvider reading from a CSV file (TC-001 to TC-005)
 *  - Positive path assertion (land on Products page)
 *  - Negative path assertion (correct error message shown)
 */
public class LoginTest extends BaseTest {

    // ── DataProvider — reads login_credentials.csv from test resources ─────────
    @DataProvider(name = "loginCredentials")
    public Object[][] loginCredentials() throws Exception {
        List<Object[]> data = new ArrayList<>();

        InputStream is = getClass().getClassLoader()
                .getResourceAsStream("testdata/login_credentials.csv");

        try (CSVReader reader = new CSVReader(new InputStreamReader(is))) {
            List<String[]> rows = reader.readAll();
            // Skip header row (index 0)
            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                // columns: username, password, expectedResult
                data.add(new Object[]{row[0], row[1], row[2]});
            }
        }
        return data.toArray(new Object[0][]);
    }

    // ── TC-001 — Valid login ───────────────────────────────────────────────────
    @Test(description = "TC-001: Valid login with standard_user lands on Products page",
          priority = 1, groups = {"smoke", "auth"})
    public void TC001_validLogin_shouldLandOnProductsPage() {
        LoginPage loginPage = new LoginPage(driver).open();
        ProductsPage productsPage = loginPage.login(
                TestConstants.USER_STANDARD,
                TestConstants.PASSWORD_VALID
        );
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Expected Products page title after valid login");
        Assert.assertEquals(driver.getCurrentUrl(), TestConstants.INVENTORY_URL,
                "URL should be /inventory.html after login");
    }

    // ── TC-002 — Wrong password ────────────────────────────────────────────────
    @Test(description = "TC-002: Wrong password shows correct error message",
          priority = 2, groups = {"auth"})
    public void TC002_wrongPassword_shouldShowErrorMessage() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginExpectingFailure(TestConstants.USER_STANDARD, TestConstants.PASSWORD_WRONG);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error banner should be visible for wrong password");
        Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_WRONG_CREDENTIALS,
                "Error message text mismatch for wrong password");
    }

    // ── TC-003 — Locked-out user ───────────────────────────────────────────────
    @Test(description = "TC-003: Locked-out user is rejected with specific message",
          priority = 3, groups = {"auth"})
    public void TC003_lockedOutUser_shouldShowLockedOutMessage() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginExpectingFailure(TestConstants.USER_LOCKED_OUT, TestConstants.PASSWORD_VALID);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error banner should be visible for locked-out user");
        Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_LOCKED_OUT,
                "Error message text mismatch for locked-out user");
    }

    // ── TC-004 — Empty username ────────────────────────────────────────────────
    @Test(description = "TC-004: Empty username field shows 'Username is required' error",
          priority = 4, groups = {"auth"})
    public void TC004_emptyUsername_shouldShowUsernameRequiredError() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginExpectingFailure("", TestConstants.PASSWORD_VALID);

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error banner should appear when username is empty");
        Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_USERNAME_REQUIRED,
                "Expected 'Username is required' error");
    }

    // ── TC-005 — Empty password ────────────────────────────────────────────────
    @Test(description = "TC-005: Empty password field shows 'Password is required' error",
          priority = 5, groups = {"auth"})
    public void TC005_emptyPassword_shouldShowPasswordRequiredError() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.loginExpectingFailure(TestConstants.USER_STANDARD, "");

        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error banner should appear when password is empty");
        Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_PASSWORD_REQUIRED,
                "Expected 'Password is required' error");
    }

    // ── Data-Driven Test — TC-001 to TC-005 via CSV DataProvider ──────────────
    @Test(dataProvider = "loginCredentials",
          description = "Data-driven: login with multiple credential pairs from CSV",
          priority = 6, groups = {"auth", "data-driven"})
    public void dataDriverLogin_multipleCredentials(String username, String password, String expectedResult) {
        LoginPage loginPage = new LoginPage(driver).open();

        switch (expectedResult) {
            case "SUCCESS" -> {
                ProductsPage productsPage = loginPage.login(username, password);
                Assert.assertTrue(productsPage.isOnProductsPage(),
                        "Expected Products page for user: " + username);
            }
            case "LOCKED_OUT" -> {
                loginPage.loginExpectingFailure(username, password);
                Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_LOCKED_OUT,
                        "Locked-out error mismatch for user: " + username);
            }
            case "INVALID_CREDENTIALS" -> {
                loginPage.loginExpectingFailure(username, password);
                Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_WRONG_CREDENTIALS,
                        "Wrong credentials error mismatch for user: " + username);
            }
            case "USERNAME_REQUIRED" -> {
                loginPage.loginExpectingFailure(username, password);
                Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_USERNAME_REQUIRED,
                        "Username required error mismatch");
            }
            case "PASSWORD_REQUIRED" -> {
                loginPage.loginExpectingFailure(username, password);
                Assert.assertEquals(loginPage.getErrorMessage(), TestConstants.ERR_PASSWORD_REQUIRED,
                        "Password required error mismatch");
            }
            default -> Assert.fail("Unknown expectedResult in CSV: " + expectedResult);
        }
    }
}
