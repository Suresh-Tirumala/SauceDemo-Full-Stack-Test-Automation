# Manual Test Cases — SauceDemo E-Commerce

**Project:** Full-Stack Testing Simulation  
**Application Under Test:** https://www.saucedemo.com/  
**Prepared By:** QA Automation Engineer  
**Date:** 2026-08-08  
**Total Test Cases:** 15  

---

## Test Credentials (Published on Login Page)

| Username | Password | Type |
|---|---|---|
| `standard_user` | `secret_sauce` | Valid — full access |
| `locked_out_user` | `secret_sauce` | Invalid — blocked |
| `problem_user` | `secret_sauce` | Valid — broken UI |
| `performance_glitch_user` | `secret_sauce` | Valid — slow loads |

---

## TC-001 — Valid Login with Standard User

| Field | Details |
|---|---|
| **Test Case ID** | TC-001 |
| **Title** | Valid login with standard_user credentials |
| **Priority** | P1 — Critical |
| **Preconditions** | Browser is open; user is on https://www.saucedemo.com/ |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Enter `standard_user` in the Username field | Text appears in username field |
| 2 | Enter `secret_sauce` in the Password field | Password is masked |
| 3 | Click the **Login** button | User is redirected to `/inventory.html` |
| 4 | Observe the page header | Header reads **"Products"** |

**Expected Result:** User is successfully authenticated and lands on the Products page.  
**Actual Result:** *(to be filled during execution)*  
**Status:** ⬜ Not Run

---

## TC-002 — Login with Wrong Password

| Field | Details |
|---|---|
| **Test Case ID** | TC-002 |
| **Title** | Login rejected when password is incorrect |
| **Priority** | P1 — Critical |
| **Preconditions** | Browser is open; user is on login page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Enter `standard_user` in the Username field | Text accepted |
| 2 | Enter `wrong_password_123` in the Password field | Text accepted |
| 3 | Click the **Login** button | Page stays on login |
| 4 | Observe the error banner | Error message is displayed in red |

**Expected Result:** Error message reads: *"Epic sadface: Username and password do not match any user in this service"*  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-003 — Login with Locked-Out User

| Field | Details |
|---|---|
| **Test Case ID** | TC-003 |
| **Title** | Locked-out user cannot log in |
| **Priority** | P1 — Critical |
| **Preconditions** | Browser is open; user is on login page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Enter `locked_out_user` in the Username field | Text accepted |
| 2 | Enter `secret_sauce` in the Password field | Password masked |
| 3 | Click the **Login** button | Login blocked |
| 4 | Read the error message | Specific locked-out message appears |

**Expected Result:** Error message reads: *"Epic sadface: Sorry, this user has been locked out."*  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-004 — Login with Empty Username

| Field | Details |
|---|---|
| **Test Case ID** | TC-004 |
| **Title** | Login blocked when username field is empty |
| **Priority** | P2 — High |
| **Preconditions** | Browser is open; user is on login page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Leave the Username field empty | — |
| 2 | Enter `secret_sauce` in the Password field | Text accepted |
| 3 | Click the **Login** button | Validation fires |
| 4 | Read the error message | Username required message |

**Expected Result:** Error message reads: *"Epic sadface: Username is required"*  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-005 — Login with Empty Password

| Field | Details |
|---|---|
| **Test Case ID** | TC-005 |
| **Title** | Login blocked when password field is empty |
| **Priority** | P2 — High |
| **Preconditions** | Browser is open; user is on login page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Enter `standard_user` in the Username field | Text accepted |
| 2 | Leave the Password field empty | — |
| 3 | Click the **Login** button | Validation fires |
| 4 | Read the error message | Password required message |

**Expected Result:** Error message reads: *"Epic sadface: Password is required"*  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-006 — Product Sorting A→Z

| Field | Details |
|---|---|
| **Test Case ID** | TC-006 |
| **Title** | Products sorted alphabetically A to Z by default |
| **Priority** | P2 — High |
| **Preconditions** | User is logged in as `standard_user`; on Products page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Open the sort dropdown | Dropdown shows sort options |
| 2 | Select **"Name (A to Z)"** | Page re-orders products |
| 3 | Read the product names top to bottom | Names are in ascending alphabetical order |

**Expected Result:** First product = *"Sauce Labs Backpack"*; Last product = *"Test.allTheThings() T-Shirt (Red)"*  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-007 — Product Sorting Z→A

| Field | Details |
|---|---|
| **Test Case ID** | TC-007 |
| **Title** | Products sorted alphabetically Z to A |
| **Priority** | P3 — Medium |
| **Preconditions** | User is logged in; on Products page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Open the sort dropdown | Dropdown visible |
| 2 | Select **"Name (Z to A)"** | Products re-order |
| 3 | Read product names | Names in descending alphabetical order |

**Expected Result:** First product = *"Test.allTheThings() T-Shirt (Red)"*  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-008 — Product Sorting Price Low→High

| Field | Details |
|---|---|
| **Test Case ID** | TC-008 |
| **Title** | Products sorted by price ascending |
| **Priority** | P3 — Medium |
| **Preconditions** | User is logged in; on Products page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Open the sort dropdown | Options visible |
| 2 | Select **"Price (low to high)"** | Products re-order by price |
| 3 | Compare first and last prices | Prices ascend left to right / top to bottom |

**Expected Result:** Cheapest product appears first; most expensive appears last  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-009 — Add Single Item to Cart

| Field | Details |
|---|---|
| **Test Case ID** | TC-009 |
| **Title** | Single product can be added to the cart |
| **Priority** | P1 — Critical |
| **Preconditions** | User is logged in; on Products page; cart is empty |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Locate **"Sauce Labs Backpack"** in the product list | Product card visible |
| 2 | Click **"Add to cart"** button on that product | Button text changes to **"Remove"** |
| 3 | Observe the cart icon in the header | Badge shows **"1"** |
| 4 | Click the cart icon | Cart page opens |
| 5 | Verify the product name in the cart | **"Sauce Labs Backpack"** appears in cart |

**Expected Result:** Cart contains exactly 1 item — Sauce Labs Backpack  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-010 — Add Multiple Items to Cart

| Field | Details |
|---|---|
| **Test Case ID** | TC-010 |
| **Title** | Multiple products can be added to the cart |
| **Priority** | P1 — Critical |
| **Preconditions** | User is logged in; on Products page; cart is empty |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Click **"Add to cart"** on **"Sauce Labs Backpack"** | Badge shows 1 |
| 2 | Click **"Add to cart"** on **"Sauce Labs Bike Light"** | Badge shows 2 |
| 3 | Click **"Add to cart"** on **"Sauce Labs Bolt T-Shirt"** | Badge shows 3 |
| 4 | Navigate to the Cart page | Cart opens |
| 5 | Verify all 3 products are listed | All 3 items visible |

**Expected Result:** Cart contains exactly 3 items matching the added products  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-011 — Remove Item from Cart

| Field | Details |
|---|---|
| **Test Case ID** | TC-011 |
| **Title** | Item can be removed from the cart page |
| **Priority** | P1 — Critical |
| **Preconditions** | User is logged in; cart contains "Sauce Labs Backpack" |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Navigate to Cart page | Cart shows the item |
| 2 | Click **"Remove"** next to **"Sauce Labs Backpack"** | Item disappears from list |
| 3 | Observe the cart badge in header | Badge disappears (cart empty) |
| 4 | Verify cart is empty | No items shown in cart |

**Expected Result:** Cart is empty after removal; badge is gone  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-012 — Successful Checkout with Valid Info

| Field | Details |
|---|---|
| **Test Case ID** | TC-012 |
| **Title** | Complete checkout flow with valid customer information |
| **Priority** | P1 — Critical |
| **Preconditions** | User is logged in with at least 1 item in cart |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Navigate to Cart page | Cart shows item(s) |
| 2 | Click **"Checkout"** | Step One form appears |
| 3 | Enter First Name: `John` | Accepted |
| 4 | Enter Last Name: `Doe` | Accepted |
| 5 | Enter Zip/Postal Code: `10001` | Accepted |
| 6 | Click **"Continue"** | Step Two (overview) page appears |
| 7 | Verify item total, tax, and total | Amounts are calculated and displayed |
| 8 | Click **"Finish"** | Confirmation page appears |
| 9 | Read the confirmation header | "Thank you for your order!" |

**Expected Result:** Order is placed; page shows *"Thank you for your order!"* with pony express image  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-013 — Checkout with Missing First Name

| Field | Details |
|---|---|
| **Test Case ID** | TC-013 |
| **Title** | Checkout blocked when First Name is missing |
| **Priority** | P2 — High |
| **Preconditions** | User is logged in; item in cart; on Checkout Step One page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Leave **First Name** field empty | — |
| 2 | Enter `Doe` in Last Name | Accepted |
| 3 | Enter `10001` in Zip Code | Accepted |
| 4 | Click **"Continue"** | Error fires |
| 5 | Read the error message | First Name required |

**Expected Result:** Error reads: *"Error: First Name is required"*; stays on Step One  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-014 — Checkout with Missing Last Name

| Field | Details |
|---|---|
| **Test Case ID** | TC-014 |
| **Title** | Checkout blocked when Last Name is missing |
| **Priority** | P2 — High |
| **Preconditions** | User is logged in; item in cart; on Checkout Step One page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Enter `John` in First Name | Accepted |
| 2 | Leave **Last Name** field empty | — |
| 3 | Enter `10001` in Zip Code | Accepted |
| 4 | Click **"Continue"** | Error fires |
| 5 | Read error message | Last Name required |

**Expected Result:** Error reads: *"Error: Last Name is required"*; stays on Step One  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## TC-015 — Checkout with Missing Zip Code

| Field | Details |
|---|---|
| **Test Case ID** | TC-015 |
| **Title** | Checkout blocked when Postal Code is missing |
| **Priority** | P2 — High |
| **Preconditions** | User is logged in; item in cart; on Checkout Step One page |

**Steps:**

| # | Step | Expected Result |
|---|---|---|
| 1 | Enter `John` in First Name | Accepted |
| 2 | Enter `Doe` in Last Name | Accepted |
| 3 | Leave **Zip/Postal Code** field empty | — |
| 4 | Click **"Continue"** | Error fires |
| 5 | Read error message | Postal code required |

**Expected Result:** Error reads: *"Error: Postal Code is required"*; stays on Step One  
**Actual Result:** *(to be filled)*  
**Status:** ⬜ Not Run

---

## Summary Table

| TC ID | Title | Priority | Category | Status |
|---|---|---|---|---|
| TC-001 | Valid login — standard_user | P1 | Authentication | ⬜ |
| TC-002 | Login — wrong password | P1 | Authentication | ⬜ |
| TC-003 | Login — locked-out user | P1 | Authentication | ⬜ |
| TC-004 | Login — empty username | P2 | Authentication | ⬜ |
| TC-005 | Login — empty password | P2 | Authentication | ⬜ |
| TC-006 | Sort products A→Z | P2 | Product Catalog | ⬜ |
| TC-007 | Sort products Z→A | P3 | Product Catalog | ⬜ |
| TC-008 | Sort products Price Low→High | P3 | Product Catalog | ⬜ |
| TC-009 | Add single item to cart | P1 | Cart | ⬜ |
| TC-010 | Add multiple items to cart | P1 | Cart | ⬜ |
| TC-011 | Remove item from cart | P1 | Cart | ⬜ |
| TC-012 | Full checkout — valid info | P1 | Checkout | ⬜ |
| TC-013 | Checkout — missing first name | P2 | Checkout | ⬜ |
| TC-014 | Checkout — missing last name | P2 | Checkout | ⬜ |
| TC-015 | Checkout — missing zip code | P2 | Checkout | ⬜ |

---

*This document maps 1:1 to the automated test cases in Stage 4. TC-001 through TC-005 are covered by the DataProvider-driven LoginTest; TC-006/TC-007/TC-008 by ProductTest; TC-009/TC-010/TC-011 by CartTest; TC-012 through TC-015 by CheckoutTest.*
