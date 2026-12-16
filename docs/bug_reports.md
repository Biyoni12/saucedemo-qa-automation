# Bug Reports: SauceDemo

Bugs found during manual testing of https://www.saucedemo.com.
Environment: Microsoft Edge 159.0.4402.55 (64-bit), Windows 11. Test date: 15 Dec 2026. Tested with the built-in test users listed on the login page (password `secret_sauce`).
Test steps and results for all users are in `manual_test_execution.md`.

## Summary

| ID | Title | User | Severity |
|---|---|---|---|
| BUG-001 | Last Name typing overwrites First Name, checkout cannot continue | problem_user | High |
| BUG-002 | Order cannot be completed: Finish fails or logs the user out | error_user | High |
| BUG-003 | Product name opens the wrong product page | problem_user | Medium |
| BUG-004 | Add to cart works on only 3 of 6 products and Remove does not work | problem_user, error_user | Medium |
| BUG-005 | Product prices are wrong and change on every page view | visual_user | Medium |

Smaller failures are listed under [Other failures](#other-failures).

---

### BUG-001: Last Name typing overwrites First Name, checkout cannot continue
- Environment: Microsoft Edge 159.0.4402.55, saucedemo.com, user: problem_user
- Steps to reproduce:
  1. Log in as `problem_user` / `secret_sauce`.
  2. Add an item to the cart (for example the Backpack), open the cart and click Checkout.
  3. Type a First Name, then start typing a Last Name.
  4. Type a Postal Code and click Continue.
- Expected result: Each field keeps what was typed and the Overview page opens.
- Actual result: While the Last Name is typed, the letters go into the First Name field and replace its text. Only the last letter typed stays there (First Name shows "r") and Last Name stays empty. Postal Code keeps its text. Continue shows "Error: Last Name is required", so the Overview page cannot be reached and the order cannot be completed.
- Severity: High (a main task, completing an order, is blocked)
- Repeatable: Yes (2 of 2 tries; on the second try First Name showed "user" and Last Name was still empty)
- Screenshots:
  - First Name shows only the last letter typed:
    ![BUG-001 First Name shows only the last letter typed](screenshots/bugs/bug-001-problem-user-1-first-name-overwritten.png)
  - Error: Last Name is required:
    ![BUG-001 Error: Last Name is required](screenshots/bugs/bug-001-problem-user-2-last-name-required-error.png)

---

### BUG-002: Order cannot be completed: Finish fails or logs the user out
- Environment: Microsoft Edge 159.0.4402.55, saucedemo.com, user: error_user
- Steps to reproduce:
  1. Log in as `error_user` / `secret_sauce`.
  2. Add items to the cart, open the cart and click Checkout.
  3. Type a First Name and Postal Code (Last Name cannot be typed, see "Other failures") and click Continue.
  4. On the Overview page, click Finish.
- Expected result: The "Checkout: Complete!" page opens with "Thank you for your order!" and the cart badge is empty.
- Actual result: The order was not completed in any of 3 attempts. Attempt 1: the Login page opened with the error "Epic sadface: You can only access '/checkout-complete.html' when you are logged in", although the user was logged in. Attempts 2 and 3: the Finish button did nothing.
- Severity: High (the user cannot finish an order)
- Repeatable: Yes (the order failed in 3 of 3 attempts, but the failure was different in attempt 1)
- Screenshots:
  - Overview page before clicking Finish:
    ![BUG-002 Overview page before clicking Finish](screenshots/bugs/bug-002-error-user-1-overview-before-finish.png)
  - Finish opens the Login page with an error:
    ![BUG-002 Finish opens the Login page with an error](screenshots/bugs/bug-002-error-user-2-finish-redirects-to-login.png)

---

### BUG-003: Product name opens the wrong product page
- Environment: Microsoft Edge 159.0.4402.55, saucedemo.com, user: problem_user
- Steps to reproduce:
  1. Log in as `problem_user` / `secret_sauce`.
  2. On the Products page, click "Sauce Labs Backpack".
  3. Go back and click "Sauce Labs Fleece Jacket".
- Expected result: Each click opens the detail page of the product that was clicked.
- Actual result: Clicking Sauce Labs Backpack opened the Sauce Labs Fleece Jacket page ($49.99). Clicking Sauce Labs Fleece Jacket opened a page titled "ITEM NOT FOUND" with the dog picture, the text "We're sorry, but your call could not be completed as dialled..." and the price "$√-1".
- Severity: Medium (the user can go back and continue, but cannot view the right product)
- Repeatable: Not recorded
- Screenshots:
  - Backpack opens the Fleece Jacket page:
    ![BUG-003 Backpack opens the Fleece Jacket page](screenshots/bugs/bug-003-problem-user-1-backpack-opens-fleece-jacket.png)
  - Fleece Jacket opens ITEM NOT FOUND:
    ![BUG-003 Fleece Jacket opens ITEM NOT FOUND](screenshots/bugs/bug-003-problem-user-2-fleece-jacket-item-not-found.png)

---

### BUG-004: Add to cart works on only 3 of 6 products and Remove does not work
- Environment: Microsoft Edge 159.0.4402.55, saucedemo.com, users: problem_user and error_user (same result for both)
- Steps to reproduce:
  1. Log in as `problem_user` (or `error_user`) / `secret_sauce`.
  2. On the Products page (sorted Name A to Z), click Add to cart on each of the 6 products one by one.
  3. Click Remove on the items that were added.
- Expected result: Every button changes to Remove and the cart badge counts 1 to 6. Remove changes the button back to Add to cart and lowers the badge.
- Actual result: Only the Backpack, Bike Light and Onesie buttons changed to Remove. The other 3 Add to cart buttons (Bolt T-Shirt, Fleece Jacket, Test.allTheThings() T-Shirt) did nothing. The badge showed 1, 2, 3 correctly for the 3 items added. Clicking Remove did not change the button back to Add to cart, and the badge stayed at 3 (for `error_user`, Remove did not work on any item after several tries).
- Severity: Medium (the user can still buy the 3 items that can be added, but cannot add the others or remove any)
- Repeatable: Not recorded (Remove was tried several times for `error_user`)
- Screenshots:
  - problem_user: only 3 Add to cart buttons work:
    ![BUG-004 problem_user: only 3 Add to cart buttons work](screenshots/bugs/bug-004-problem-user-1-add-to-cart-only-3-work.png)
  - problem_user: Remove does not change the button back:
    ![BUG-004 problem_user: Remove does not change the button back](screenshots/bugs/bug-004-problem-user-2-remove-does-not-work.png)
  - error_user: only 3 Add to cart buttons work:
    ![BUG-004 error_user: only 3 Add to cart buttons work](screenshots/bugs/bug-004-error-user-add-to-cart-only-3-work.png)

---

### BUG-005: Product prices are wrong and change on every page view
- Environment: Microsoft Edge 159.0.4402.55, saucedemo.com, user: visual_user
- Steps to reproduce:
  1. Log in as `visual_user` / `secret_sauce` and look at the prices on the Products page.
  2. Choose a different sort option (for example Price low to high) and look at the prices again.
  3. Add items and open the cart. Compare the cart prices with the Products page.
- Expected result: Prices match `standard_user` ($29.99, $9.99, $15.99, $49.99, $7.99, $15.99), stay the same on every view, and match the cart.
- Actual result: The Products page shows different prices: Backpack $77.36, Bike Light $97.39, Bolt T-Shirt $64.57, Fleece Jacket $32.39, Onesie $12.04, Test.allTheThings() T-Shirt $17.37. The prices change after every sort and do not follow the sort order (for example Price low to high showed $20.71, $45.84, $22.46, $55.56, $82.89, $24.88). The cart shows the correct prices, which differ from the Products page.
- Severity: Medium (the order flow still works, but the customer cannot trust the displayed prices)
- Repeatable: Yes (the prices were different on every page view)
- Screenshots:
  - Products page with wrong prices:
    ![BUG-005 Products page with wrong prices](screenshots/bugs/bug-005-visual-user-1-products-page-wrong-prices.png)
  - Prices change after sorting Name (Z to A):
    ![BUG-005 Prices change after sorting Name (Z to A)](screenshots/bugs/bug-005-visual-user-2-sort-name-z-to-a-prices-change.png)
  - Price (low to high) is not in price order:
    ![BUG-005 Price (low to high) is not in price order](screenshots/bugs/bug-005-visual-user-3-sort-price-low-to-high-wrong-order.png)
  - Cart shows the correct prices:
    ![BUG-005 Cart shows the correct prices](screenshots/bugs/bug-005-visual-user-4-cart-correct-prices.png)

---

## Other failures

Failures found during testing that are not written up as full reports above. Screenshots for each step are in `screenshots/users/<user>/` (same files by test case in `screenshots/test-cases/`). See [screenshots/README.md](screenshots/README.md).

| User | Where | What happened | Severity |
|---|---|---|---|
| problem_user | Products page | All 6 products show the same picture (a dog with a tennis ball). Names, descriptions and prices are correct. | Medium |
| problem_user | Sorting | After choosing a sort option, the list order did not change and the dropdown still showed "Name (A to Z)". | Medium |
| error_user | Sorting | A message "Sorting is broken! This error has been reported to Backtrace." appeared and the list did not change. | Medium |
| error_user | Checkout form | The Last Name field cannot be typed into, and Continue still works with Last Name empty. `problem_user` shows "Error: Last Name is required" in the same case, so the two users behave differently. | Medium |
| performance_glitch_user | Login | Login took about 5 seconds (`standard_user`: instant). | Low |
| performance_glitch_user | Sorting | The list took about 4.8 seconds to update (4.80 to 4.87 seconds measured). | Low |
| performance_glitch_user | Continue Shopping (cart page), Back Home (order complete page) | Both buttons worked but were slow. The time was not measured. | Low |
| visual_user | Products page | The Backpack shows the dog picture. After sorting, the dog picture appears on whichever product is first in the list. | Low |
| visual_user | Products page | The cart icon sits lower, just above the sort dropdown. The Bolt T-Shirt and Fleece Jacket names are not aligned like the others. The Add to cart button of the last product is larger and shifted to the right. | Low |
| visual_user | Cart page | The green Checkout button is at the top right corner of the page instead of the bottom right. | Low |

## Not reported

With `standard_user`, a postal code of only two digits (`23`) was accepted and the Overview page opened. No postal code rule is documented for this practice site, so this is not reported as a bug.

---

## Severity guide
- **High:** a user cannot finish a main task (for example cannot complete an order).
- **Medium:** a feature works wrongly but the user can still continue (for example wrong sorting).
- **Low:** a cosmetic or minor problem (for example misaligned text).