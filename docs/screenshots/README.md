# Screenshots index

Evidence for the SauceDemo QA project. One folder per test case (TC01 to TC26), so every test case in `test_cases.xlsx` has its own folder.

## How to find a screenshot

- **From the xlsx:** the "Evidence folder" column on the Test Cases and Test Execution sheets links to the folder.
- **From `manual_test_execution.md`:** open `users/<user>/`. The files start with the step letter (A to K), in the same order as the tables. The step to test case table is in that file.
- **From `bug_reports.md`:** the bug screenshots are in `bugs/` (BUG-001 to BUG-005).

## File names

`<user>_<RESULT>_<step>-<what it shows>.png`

- `<user>`: the SauceDemo user, or `automated` (JUnit run in IntelliJ) or `manual` (TC06, test_user).
- `<RESULT>`: PASS, FAIL or BLOCKED is the result of that user for that test case in the xlsx. INFO means a recorded observation, not a result.
- `<step>`: the step letter from `manual_test_execution.md` (A to K). visual_user pages have no letter.

The `users/` folder holds copies of the same files, grouped by user. The TC06 images are not in `users/` because they use `test_user`, not a SauceDemo user.

One screenshot can be the evidence for more than one test case (for example the automated LoginTest run covers TC01 to TC05), so it is copied into each folder.

Note: `visual_user_PASS_sort-name-z-to-a-prices-change.png` (TC09) is PASS because the names are in the right order. The wrong prices in the same picture are the failure BUG-005, tested under TC10 and TC15.

## By test case

| Test case | Title | Folder | Screenshots | Defects |
|---|---|---|---|---|
| TC01 | Log in with valid credentials | [`TC01-login-valid-credentials`](test-cases/TC01-login-valid-credentials/) | 4 | None |
| TC02 | Log in with a locked-out user | [`TC02-login-locked-out-user`](test-cases/TC02-login-locked-out-user/) | 3 | None |
| TC03 | Log in with a wrong password | [`TC03-login-wrong-password`](test-cases/TC03-login-wrong-password/) | 1 | None |
| TC04 | Log in with an empty username | [`TC04-login-empty-username`](test-cases/TC04-login-empty-username/) | 1 | None |
| TC05 | Log in with an empty password | [`TC05-login-empty-password`](test-cases/TC05-login-empty-password/) | 1 | None |
| TC06 | Log in with an invalid username and password | [`TC06-login-invalid-username-and-password`](test-cases/TC06-login-invalid-username-and-password/) | 2 | None |
| TC07 | Products page shows six products | [`TC07-products-page-six-products`](test-cases/TC07-products-page-six-products/) | 3 | None |
| TC08 | Sort products by name, A to Z | [`TC08-sort-name-a-to-z`](test-cases/TC08-sort-name-a-to-z/) | 1 | None |
| TC09 | Sort products by name, Z to A | [`TC09-sort-name-z-to-a`](test-cases/TC09-sort-name-z-to-a/) | 5 | OF-02 (problem_user); OF-03 (error_user) |
| TC10 | Sort products by price, low to high | [`TC10-sort-price-low-to-high`](test-cases/TC10-sort-price-low-to-high/) | 5 | OF-02 (problem_user); OF-03 (error_user); BUG-005 (visual_user) |
| TC11 | Cart badge with 0 items added | [`TC11-cart-badge-0-items`](test-cases/TC11-cart-badge-0-items/) | 1 | None |
| TC12 | Cart badge with 1 item added | [`TC12-cart-badge-1-item`](test-cases/TC12-cart-badge-1-item/) | 1 | None |
| TC13 | Cart badge with all 6 items added | [`TC13-cart-badge-6-items`](test-cases/TC13-cart-badge-6-items/) | 1 | None |
| TC14 | Product images, names and prices are correct | [`TC14-product-images-names-prices`](test-cases/TC14-product-images-names-prices/) | 4 | OF-01 (problem_user); BUG-005 and OF-08 (visual_user) |
| TC15 | Sort products by price, high to low | [`TC15-sort-price-high-to-low`](test-cases/TC15-sort-price-high-to-low/) | 4 | OF-02 (problem_user); OF-03 (error_user); BUG-005 (visual_user) |
| TC16 | Add 3 products to the cart | [`TC16-add-3-products-to-cart`](test-cases/TC16-add-3-products-to-cart/) | 6 | BUG-004 (problem_user, error_user) |
| TC17 | Remove a product on the Products page | [`TC17-remove-product`](test-cases/TC17-remove-product/) | 2 | BUG-004 (problem_user, error_user) |
| TC18 | Product name opens its own detail page | [`TC18-product-detail-page`](test-cases/TC18-product-detail-page/) | 3 | BUG-003 (problem_user) |
| TC19 | Cart lists the added items and Checkout opens the form | [`TC19-cart-and-checkout-form`](test-cases/TC19-cart-and-checkout-form/) | 4 | None |
| TC20 | Checkout form keeps what is typed and Continue opens the Overview | [`TC20-checkout-form-input`](test-cases/TC20-checkout-form-input/) | 6 | BUG-001 (problem_user); OF-04 (error_user) |
| TC21 | Overview shows the correct items and totals | [`TC21-overview-totals`](test-cases/TC21-overview-totals/) | 3 | Blocked by BUG-001 (problem_user) |
| TC22 | Finish completes the order | [`TC22-finish-order`](test-cases/TC22-finish-order/) | 4 | BUG-002 (error_user); problem_user is blocked by BUG-001 |
| TC23 | Log out returns to the Login page | [`TC23-logout`](test-cases/TC23-logout/) | 2 | None |
| TC24 | Pages respond in a normal time | [`TC24-response-time`](test-cases/TC24-response-time/) | none (see note in folder) | OF-05, OF-06, OF-07 (performance_glitch_user) |
| TC25 | Layout and alignment are the same on every page | [`TC25-layout-and-alignment`](test-cases/TC25-layout-and-alignment/) | 2 | OF-09, OF-10 (visual_user) |
| TC26 | Empty Last Name blocks Continue and shows an error | [`TC26-empty-last-name`](test-cases/TC26-empty-last-name/) | 2 | OF-04 (error_user) |

### Files in each folder

**TC01 Log in with valid credentials**

- [`automated_PASS_LoginTest-5-of-5-passed.png`](test-cases/TC01-login-valid-credentials/automated_PASS_LoginTest-5-of-5-passed.png)
- [`error_user_PASS_A-B-products-page.png`](test-cases/TC01-login-valid-credentials/error_user_PASS_A-B-products-page.png)
- [`problem_user_PASS_A-login.png`](test-cases/TC01-login-valid-credentials/problem_user_PASS_A-login.png)
- [`standard_user_PASS_A-login.png`](test-cases/TC01-login-valid-credentials/standard_user_PASS_A-login.png)

**TC02 Log in with a locked-out user**

- [`automated_PASS_LoginTest-5-of-5-passed.png`](test-cases/TC02-login-locked-out-user/automated_PASS_LoginTest-5-of-5-passed.png)
- [`locked_out_user_PASS_A-locked-out-error.png`](test-cases/TC02-login-locked-out-user/locked_out_user_PASS_A-locked-out-error.png)
- [`locked_out_user_PASS_A-login-entered.png`](test-cases/TC02-login-locked-out-user/locked_out_user_PASS_A-login-entered.png)

**TC03 Log in with a wrong password**

- [`automated_PASS_LoginTest-5-of-5-passed.png`](test-cases/TC03-login-wrong-password/automated_PASS_LoginTest-5-of-5-passed.png)

**TC04 Log in with an empty username**

- [`automated_PASS_LoginTest-5-of-5-passed.png`](test-cases/TC04-login-empty-username/automated_PASS_LoginTest-5-of-5-passed.png)

**TC05 Log in with an empty password**

- [`automated_PASS_LoginTest-5-of-5-passed.png`](test-cases/TC05-login-empty-password/automated_PASS_LoginTest-5-of-5-passed.png)

**TC06 Log in with an invalid username and password**

- [`manual_PASS_test_user_1-entered.png`](test-cases/TC06-login-invalid-username-and-password/manual_PASS_test_user_1-entered.png)
- [`manual_PASS_test_user_2-error.png`](test-cases/TC06-login-invalid-username-and-password/manual_PASS_test_user_2-error.png)

**TC07 Products page shows six products**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC07-products-page-six-products/automated_PASS_InventoryTest-7-of-7-passed.png)
- [`error_user_PASS_A-B-products-page.png`](test-cases/TC07-products-page-six-products/error_user_PASS_A-B-products-page.png)
- [`standard_user_PASS_B-products-page.png`](test-cases/TC07-products-page-six-products/standard_user_PASS_B-products-page.png)

**TC08 Sort products by name, A to Z**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC08-sort-name-a-to-z/automated_PASS_InventoryTest-7-of-7-passed.png)

**TC09 Sort products by name, Z to A**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC09-sort-name-z-to-a/automated_PASS_InventoryTest-7-of-7-passed.png)
- [`error_user_FAIL_C-sorting-broken-alert.png`](test-cases/TC09-sort-name-z-to-a/error_user_FAIL_C-sorting-broken-alert.png)
- [`problem_user_FAIL_C-sorting-does-nothing.png`](test-cases/TC09-sort-name-z-to-a/problem_user_FAIL_C-sorting-does-nothing.png)
- [`standard_user_PASS_C-sort-name-z-to-a.png`](test-cases/TC09-sort-name-z-to-a/standard_user_PASS_C-sort-name-z-to-a.png)
- [`visual_user_PASS_sort-name-z-to-a-prices-change.png`](test-cases/TC09-sort-name-z-to-a/visual_user_PASS_sort-name-z-to-a-prices-change.png)

**TC10 Sort products by price, low to high**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC10-sort-price-low-to-high/automated_PASS_InventoryTest-7-of-7-passed.png)
- [`error_user_FAIL_C-sorting-broken-alert.png`](test-cases/TC10-sort-price-low-to-high/error_user_FAIL_C-sorting-broken-alert.png)
- [`problem_user_FAIL_C-sorting-does-nothing.png`](test-cases/TC10-sort-price-low-to-high/problem_user_FAIL_C-sorting-does-nothing.png)
- [`standard_user_PASS_C-sort-price-low-to-high.png`](test-cases/TC10-sort-price-low-to-high/standard_user_PASS_C-sort-price-low-to-high.png)
- [`visual_user_FAIL_sort-price-low-to-high-wrong-order.png`](test-cases/TC10-sort-price-low-to-high/visual_user_FAIL_sort-price-low-to-high-wrong-order.png)

**TC11 Cart badge with 0 items added**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC11-cart-badge-0-items/automated_PASS_InventoryTest-7-of-7-passed.png)

**TC12 Cart badge with 1 item added**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC12-cart-badge-1-item/automated_PASS_InventoryTest-7-of-7-passed.png)

**TC13 Cart badge with all 6 items added**

- [`automated_PASS_InventoryTest-7-of-7-passed.png`](test-cases/TC13-cart-badge-6-items/automated_PASS_InventoryTest-7-of-7-passed.png)

**TC14 Product images, names and prices are correct**

- [`error_user_PASS_A-B-products-page.png`](test-cases/TC14-product-images-names-prices/error_user_PASS_A-B-products-page.png)
- [`problem_user_FAIL_B-all-products-same-image.png`](test-cases/TC14-product-images-names-prices/problem_user_FAIL_B-all-products-same-image.png)
- [`standard_user_PASS_B-products-page.png`](test-cases/TC14-product-images-names-prices/standard_user_PASS_B-products-page.png)
- [`visual_user_FAIL_products-page-wrong-prices.png`](test-cases/TC14-product-images-names-prices/visual_user_FAIL_products-page-wrong-prices.png)

**TC15 Sort products by price, high to low**

- [`error_user_FAIL_C-sorting-broken-alert.png`](test-cases/TC15-sort-price-high-to-low/error_user_FAIL_C-sorting-broken-alert.png)
- [`problem_user_FAIL_C-sorting-does-nothing.png`](test-cases/TC15-sort-price-high-to-low/problem_user_FAIL_C-sorting-does-nothing.png)
- [`standard_user_PASS_C-sort-price-high-to-low.png`](test-cases/TC15-sort-price-high-to-low/standard_user_PASS_C-sort-price-high-to-low.png)
- [`visual_user_FAIL_sort-price-high-to-low-wrong-order.png`](test-cases/TC15-sort-price-high-to-low/visual_user_FAIL_sort-price-high-to-low-wrong-order.png)

**TC16 Add 3 products to the cart**

- [`error_user_FAIL_D-add-to-cart-only-3-buttons-work.png`](test-cases/TC16-add-3-products-to-cart/error_user_FAIL_D-add-to-cart-only-3-buttons-work.png)
- [`problem_user_FAIL_D-add-to-cart-only-3-buttons-work.png`](test-cases/TC16-add-3-products-to-cart/problem_user_FAIL_D-add-to-cart-only-3-buttons-work.png)
- [`standard_user_PASS_D-add-to-cart-1-item.png`](test-cases/TC16-add-3-products-to-cart/standard_user_PASS_D-add-to-cart-1-item.png)
- [`standard_user_PASS_D-add-to-cart-2-items.png`](test-cases/TC16-add-3-products-to-cart/standard_user_PASS_D-add-to-cart-2-items.png)
- [`standard_user_PASS_D-add-to-cart-3-items.png`](test-cases/TC16-add-3-products-to-cart/standard_user_PASS_D-add-to-cart-3-items.png)
- [`visual_user_PASS_products-page-after-add-to-cart.png`](test-cases/TC16-add-3-products-to-cart/visual_user_PASS_products-page-after-add-to-cart.png)

**TC17 Remove a product on the Products page**

- [`problem_user_FAIL_E-remove-does-not-work.png`](test-cases/TC17-remove-product/problem_user_FAIL_E-remove-does-not-work.png)
- [`standard_user_PASS_E-remove-1-item.png`](test-cases/TC17-remove-product/standard_user_PASS_E-remove-1-item.png)

**TC18 Product name opens its own detail page**

- [`problem_user_FAIL_F-backpack-opens-fleece-jacket.png`](test-cases/TC18-product-detail-page/problem_user_FAIL_F-backpack-opens-fleece-jacket.png)
- [`problem_user_FAIL_F-fleece-jacket-item-not-found.png`](test-cases/TC18-product-detail-page/problem_user_FAIL_F-fleece-jacket-item-not-found.png)
- [`standard_user_PASS_F-product-detail.png`](test-cases/TC18-product-detail-page/standard_user_PASS_F-product-detail.png)

**TC19 Cart lists the added items and Checkout opens the form**

- [`problem_user_PASS_G-cart.png`](test-cases/TC19-cart-and-checkout-form/problem_user_PASS_G-cart.png)
- [`standard_user_PASS_G-cart.png`](test-cases/TC19-cart-and-checkout-form/standard_user_PASS_G-cart.png)
- [`standard_user_PASS_G-checkout-form-empty.png`](test-cases/TC19-cart-and-checkout-form/standard_user_PASS_G-checkout-form-empty.png)
- [`visual_user_PASS_cart-checkout-button-top-right.png`](test-cases/TC19-cart-and-checkout-form/visual_user_PASS_cart-checkout-button-top-right.png)

**TC20 Checkout form keeps what is typed and Continue opens the Overview**

- [`error_user_FAIL_H-last-name-cannot-be-typed.png`](test-cases/TC20-checkout-form-input/error_user_FAIL_H-last-name-cannot-be-typed.png)
- [`problem_user_FAIL_H-last-name-overwrites-first-name.png`](test-cases/TC20-checkout-form-input/problem_user_FAIL_H-last-name-overwrites-first-name.png)
- [`problem_user_FAIL_H-last-name-required-error.png`](test-cases/TC20-checkout-form-input/problem_user_FAIL_H-last-name-required-error.png)
- [`standard_user_INFO_H-checkout-form-two-digit-postal-code.png`](test-cases/TC20-checkout-form-input/standard_user_INFO_H-checkout-form-two-digit-postal-code.png)
- [`standard_user_PASS_H-checkout-form-filled.png`](test-cases/TC20-checkout-form-input/standard_user_PASS_H-checkout-form-filled.png)
- [`visual_user_PASS_checkout-form.png`](test-cases/TC20-checkout-form-input/visual_user_PASS_checkout-form.png)

**TC21 Overview shows the correct items and totals**

- [`error_user_PASS_I-overview.png`](test-cases/TC21-overview-totals/error_user_PASS_I-overview.png)
- [`standard_user_PASS_I-overview.png`](test-cases/TC21-overview-totals/standard_user_PASS_I-overview.png)
- [`visual_user_PASS_overview.png`](test-cases/TC21-overview-totals/visual_user_PASS_overview.png)

**TC22 Finish completes the order**

- [`error_user_FAIL_J-finish-redirects-to-login.png`](test-cases/TC22-finish-order/error_user_FAIL_J-finish-redirects-to-login.png)
- [`standard_user_PASS_J-order-complete-pdf-downloaded.png`](test-cases/TC22-finish-order/standard_user_PASS_J-order-complete-pdf-downloaded.png)
- [`standard_user_PASS_J-order-complete.png`](test-cases/TC22-finish-order/standard_user_PASS_J-order-complete.png)
- [`visual_user_PASS_order-complete.png`](test-cases/TC22-finish-order/visual_user_PASS_order-complete.png)

**TC23 Log out returns to the Login page**

- [`problem_user_PASS_K-logout.png`](test-cases/TC23-logout/problem_user_PASS_K-logout.png)
- [`standard_user_PASS_K-logout.png`](test-cases/TC23-logout/standard_user_PASS_K-logout.png)

**TC24 Pages respond in a normal time**

- no screenshots, see `_NOTE.txt`

**TC25 Layout and alignment are the same on every page**

- [`visual_user_FAIL_cart-checkout-button-top-right.png`](test-cases/TC25-layout-and-alignment/visual_user_FAIL_cart-checkout-button-top-right.png)
- [`visual_user_FAIL_products-page-wrong-prices.png`](test-cases/TC25-layout-and-alignment/visual_user_FAIL_products-page-wrong-prices.png)

**TC26 Empty Last Name blocks Continue and shows an error**

- [`error_user_FAIL_H-last-name-cannot-be-typed.png`](test-cases/TC26-empty-last-name/error_user_FAIL_H-last-name-cannot-be-typed.png)
- [`problem_user_PASS_H-last-name-required-error.png`](test-cases/TC26-empty-last-name/problem_user_PASS_H-last-name-required-error.png)
- see `_NOTE.txt`

## By user (`users/`)

`users/<user>/` has the same screenshots grouped by user, in the order of `manual_test_execution.md` (step A to K; visual_user pages P1 to P9).

File names: `<step>_<RESULT>_<what it shows>_<test cases>.png`. The test case numbers show which rows of `test_cases.xlsx` the screenshot is evidence for.

### standard_user

- [`A_PASS_login_TC01.png`](users/standard_user/A_PASS_login_TC01.png)
- [`B_PASS_products-page_TC07-TC14.png`](users/standard_user/B_PASS_products-page_TC07-TC14.png)
- [`C_PASS_sort-name-z-to-a_TC09.png`](users/standard_user/C_PASS_sort-name-z-to-a_TC09.png)
- [`C_PASS_sort-price-high-to-low_TC15.png`](users/standard_user/C_PASS_sort-price-high-to-low_TC15.png)
- [`C_PASS_sort-price-low-to-high_TC10.png`](users/standard_user/C_PASS_sort-price-low-to-high_TC10.png)
- [`D_PASS_add-to-cart-1-item_TC16.png`](users/standard_user/D_PASS_add-to-cart-1-item_TC16.png)
- [`D_PASS_add-to-cart-2-items_TC16.png`](users/standard_user/D_PASS_add-to-cart-2-items_TC16.png)
- [`D_PASS_add-to-cart-3-items_TC16.png`](users/standard_user/D_PASS_add-to-cart-3-items_TC16.png)
- [`E_PASS_remove-1-item_TC17.png`](users/standard_user/E_PASS_remove-1-item_TC17.png)
- [`F_PASS_product-detail_TC18.png`](users/standard_user/F_PASS_product-detail_TC18.png)
- [`G_PASS_cart_TC19.png`](users/standard_user/G_PASS_cart_TC19.png)
- [`G_PASS_checkout-form-empty_TC19.png`](users/standard_user/G_PASS_checkout-form-empty_TC19.png)
- [`H_PASS_checkout-form-filled_TC20.png`](users/standard_user/H_PASS_checkout-form-filled_TC20.png)
- [`H_INFO_checkout-form-two-digit-postal-code_TC20.png`](users/standard_user/H_INFO_checkout-form-two-digit-postal-code_TC20.png)
- [`I_PASS_overview_TC21.png`](users/standard_user/I_PASS_overview_TC21.png)
- [`J_PASS_order-complete_TC22.png`](users/standard_user/J_PASS_order-complete_TC22.png)
- [`J_PASS_order-complete-pdf-downloaded_TC22.png`](users/standard_user/J_PASS_order-complete-pdf-downloaded_TC22.png)
- [`K_PASS_logout_TC23.png`](users/standard_user/K_PASS_logout_TC23.png)

### locked_out_user

- [`A_PASS_locked-out-error_TC02.png`](users/locked_out_user/A_PASS_locked-out-error_TC02.png)
- [`A_PASS_login-entered_TC02.png`](users/locked_out_user/A_PASS_login-entered_TC02.png)

### problem_user

- [`A_PASS_login_TC01.png`](users/problem_user/A_PASS_login_TC01.png)
- [`B_FAIL_all-products-same-image_TC14.png`](users/problem_user/B_FAIL_all-products-same-image_TC14.png)
- [`C_FAIL_sorting-does-nothing_TC09-TC10-TC15.png`](users/problem_user/C_FAIL_sorting-does-nothing_TC09-TC10-TC15.png)
- [`D_FAIL_add-to-cart-only-3-buttons-work_TC16.png`](users/problem_user/D_FAIL_add-to-cart-only-3-buttons-work_TC16.png)
- [`E_FAIL_remove-does-not-work_TC17.png`](users/problem_user/E_FAIL_remove-does-not-work_TC17.png)
- [`F_FAIL_backpack-opens-fleece-jacket_TC18.png`](users/problem_user/F_FAIL_backpack-opens-fleece-jacket_TC18.png)
- [`F_FAIL_fleece-jacket-item-not-found_TC18.png`](users/problem_user/F_FAIL_fleece-jacket-item-not-found_TC18.png)
- [`G_PASS_cart_TC19.png`](users/problem_user/G_PASS_cart_TC19.png)
- [`H_FAIL_last-name-overwrites-first-name_TC20.png`](users/problem_user/H_FAIL_last-name-overwrites-first-name_TC20.png)
- [`H_FAIL_last-name-required-error_TC20-TC26.png`](users/problem_user/H_FAIL_last-name-required-error_TC20-TC26.png)
- [`K_PASS_logout_TC23.png`](users/problem_user/K_PASS_logout_TC23.png)

### performance_glitch_user

No screenshots. This user was tested with a stopwatch (TC24).

### error_user

- [`A-B_PASS_products-page_TC01-TC07-TC14.png`](users/error_user/A-B_PASS_products-page_TC01-TC07-TC14.png)
- [`C_FAIL_sorting-broken-alert_TC09-TC10-TC15.png`](users/error_user/C_FAIL_sorting-broken-alert_TC09-TC10-TC15.png)
- [`D_FAIL_add-to-cart-only-3-buttons-work_TC16.png`](users/error_user/D_FAIL_add-to-cart-only-3-buttons-work_TC16.png)
- [`H_FAIL_last-name-cannot-be-typed_TC20-TC26.png`](users/error_user/H_FAIL_last-name-cannot-be-typed_TC20-TC26.png)
- [`I_PASS_overview_TC21.png`](users/error_user/I_PASS_overview_TC21.png)
- [`J_FAIL_finish-redirects-to-login_TC22.png`](users/error_user/J_FAIL_finish-redirects-to-login_TC22.png)

### visual_user

- [`P1_FAIL_products-page-wrong-prices_TC14-TC25.png`](users/visual_user/P1_FAIL_products-page-wrong-prices_TC14-TC25.png)
- [`P2_PASS_products-page-after-add-to-cart_TC16.png`](users/visual_user/P2_PASS_products-page-after-add-to-cart_TC16.png)
- [`P3_PASS_sort-name-z-to-a-prices-change_TC09.png`](users/visual_user/P3_PASS_sort-name-z-to-a-prices-change_TC09.png)
- [`P4_FAIL_sort-price-low-to-high-wrong-order_TC10.png`](users/visual_user/P4_FAIL_sort-price-low-to-high-wrong-order_TC10.png)
- [`P5_FAIL_sort-price-high-to-low-wrong-order_TC15.png`](users/visual_user/P5_FAIL_sort-price-high-to-low-wrong-order_TC15.png)
- [`P6_FAIL_cart-checkout-button-top-right_TC19-TC25.png`](users/visual_user/P6_FAIL_cart-checkout-button-top-right_TC19-TC25.png)
- [`P7_PASS_checkout-form_TC20.png`](users/visual_user/P7_PASS_checkout-form_TC20.png)
- [`P8_PASS_overview_TC21.png`](users/visual_user/P8_PASS_overview_TC21.png)
- [`P9_PASS_order-complete_TC22.png`](users/visual_user/P9_PASS_order-complete_TC22.png)

## Bug reports

`bugs/` holds the screenshots used in `bug_reports.md`: `bug-001-*` to `bug-005-*`. They are the same evidence as the FAIL files above, named by bug.
