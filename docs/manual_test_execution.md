# Manual Test Execution: SauceDemo

Manual exploratory testing of https://www.saucedemo.com across all user types.
Failed steps found here are written up in `bug_reports.md`.

## Environment

| Item | Value |
|---|---|
| Application | https://www.saucedemo.com |
| Browser | Microsoft Edge 159.0.4402.55 (64-bit) |
| OS | Windows 11 |
| Test date | 15 Dec 2026 |
| Tester | Biyoni Pietersz |
| Password (all users) | secret_sauce |

## Result summary

| User | Steps passed | Steps failed | Steps blocked | Main finding |
|---|---|---|---|---|
| standard_user | 11 | 0 | 0 | Baseline works as expected |
| locked_out_user | 1 | 0 | 0 | Login is refused with a locked-out message |
| problem_user | 3 | 6 | 2 | Wrong images, no sorting, 3 of 6 buttons work, wrong product page, Last Name overwrites First Name |
| performance_glitch_user | 9 | 4 | 0 | Everything works, but login and sorting take about 5 seconds |
| error_user | 6 | 5 | 0 | Sorting error, 3 of 6 buttons work, Last Name cannot be typed, Finish fails |
| visual_user | 3 | 3 | 0 | Wrong prices that change on every view, dog picture on the first product, layout problems on the Products and Cart pages (Products, sorting and Cart pages failed; Checkout form, Overview and Complete pages passed) |

## How to use this document

1. Test one user at a time. Log out (menu at top left, then Logout) before the next user.
2. Run the common flow (below) for every user. Do the extra checks listed for that user.
3. Fill in **Actual result** and **Status** (Pass / Fail) for each step. Write what you really see, not what you expect.
4. For every Fail: take a screenshot (Win+Shift+S) into `docs/screenshots/users/<user>/` (file name `<step>_FAIL_<what it shows>_<test case>.png`) and a copy into the folder of that test case in `docs/screenshots/test-cases/` and repeat the steps once to confirm it happens every time.
5. At the end, pick the 3 to 5 clearest, repeatable failures and write them up in `bug_reports.md`.

## Common flow (run for every user)

| Step | Action | Expected (as for standard_user) |
|---|---|---|
| A | Log in with the user and `secret_sauce` | Products page opens |
| B | Look at the 6 product images, names and prices | Each product has its own matching image, name and price |
| C | Sort by Name (Z to A), then Price (low to high), then Price (high to low) | List order changes correctly each time |
| D | Click Add to cart on 3 items | Button changes to Remove, cart badge shows 1, 2, 3 |
| E | Click Remove on 1 item | Button changes back to Add to cart, badge shows 2 |
| F | Click a product name to open its detail page | Detail page shows the same product that was clicked |
| G | Open the cart, click Checkout | Checkout form opens with the cart items listed |
| H | Type First Name, Last Name and Postal Code, then click Continue | Each field keeps what was typed, Overview page opens |
| I | Check the Overview page: items, item total, tax, total | Items match the cart, total = item total + tax |
| J | Click Finish | Checkout: Complete page, "Thank you for your order!", cart badge empty |
| K | Log out | Login page opens |

Also try the checkout form with one field left empty (each field in turn) and note the error message.

## Step to test case

Each step is a test case in `test_cases.xlsx`, and each test case has a screenshot folder in `screenshots/test-cases/` (see [screenshots/README.md](screenshots/README.md)).

| Step | Test case | Screenshot folder |
|---|---|---|
| A | TC01 (TC02 for locked_out_user) | `TC01-login-valid-credentials`, `TC02-login-locked-out-user` |
| B | TC07, TC14 | `TC07-products-page-six-products`, `TC14-product-images-names-prices` |
| C | TC09, TC10, TC15 | `TC09-sort-name-z-to-a`, `TC10-sort-price-low-to-high`, `TC15-sort-price-high-to-low` |
| D | TC16 | `TC16-add-3-products-to-cart` |
| E | TC17 | `TC17-remove-product` |
| F | TC18 | `TC18-product-detail-page` |
| G | TC19 | `TC19-cart-and-checkout-form` |
| H | TC20 | `TC20-checkout-form-input` |
| I | TC21 | `TC21-overview-totals` |
| J | TC22 | `TC22-finish-order` |
| K | TC23 | `TC23-logout` |
| Empty checkout field | TC26 | `TC26-empty-last-name` |
| Performance table | TC24 | `TC24-response-time` (no screenshots, stopwatch) |
| visual_user pages | TC25 | `TC25-layout-and-alignment` |

## Results by user

### 1. standard_user (baseline)

Screenshots: [`screenshots/users/standard_user/`](screenshots/users/standard_user/) (same files by test case: [screenshots index](screenshots/README.md#standard_user)).

Purpose: record how the site works when nothing is wrong. All other users are compared with this.

| Step | Actual result | Status |
|---|---|---|
| A | Entered `standard_user` and `secret_sauce`, clicked Login. The Products page opened. | Pass |
| B | 6 products shown in 2 columns, each with its own image, name, description and price: Backpack $29.99, Bike Light $9.99, Bolt T-Shirt $15.99, Fleece Jacket $49.99, Onesie $7.99, Test.allTheThings() T-Shirt (Red) $15.99. The images match the products. | Pass |
| C | Name (Z to A): Test.allTheThings() T-Shirt, Onesie, Fleece Jacket, Bolt T-Shirt, Bike Light, Backpack. Price (low to high): $7.99, $9.99, $15.99, $15.99, $29.99, $49.99. Price (high to low): $49.99, $29.99, $15.99, $15.99, $9.99, $7.99. The order changed correctly each time. | Pass |
| D | Added the Fleece Jacket, Test.allTheThings() T-Shirt (Red) and Onesie to the cart. Each button changed to Remove and the cart badge showed 1, 2, 3. | Pass |
| E | Clicked Remove on the Onesie. The button changed back to Add to cart and the badge showed 2. | Pass |
| F | Clicked Test.allTheThings() T-Shirt (Red). The detail page showed the same product (name, image, description, $15.99) with a Remove button. The badge still showed 2. | Pass |
| G | Opened the cart. It listed the Fleece Jacket ($49.99) and Test.allTheThings() T-Shirt (Red) ($15.99), quantity 1 each. Clicked Checkout and the "Checkout: Your Information" form opened with First Name, Last Name and Zip/Postal Code. | Pass |
| H | Typed `test`, `user` and `23456`, then clicked Continue. Each field kept what was typed and the Overview page opened. | Pass |
| I | The Overview listed the same 2 items. Item total $65.98, tax $5.28, total $71.26. $49.99 + $15.99 = $65.98 and $65.98 + $5.28 = $71.26, so the totals are correct. | Pass |
| J | Clicked Finish. The "Checkout: Complete!" page showed "Thank you for your order!" and the cart badge was empty. "Generate PDF order" downloaded a receipt (`swag-labs-order-2026-12-15_08-18-50.pdf`). | Pass |
| K | Opened the menu and clicked Logout. The Login page opened with empty fields. | Pass |

Notes:
- Observation, not confirmed as a bug: with a postal code of only two digits (`23`), Continue still worked and the Overview page opened. The site shows no postal code message. No rule for postal codes is documented for this practice site, so this is recorded for information only. Real postal codes usually have 3 to 10 characters, so a real shop would normally check the length.
- Baseline observation for the other users: the product "Test.allTheThings() T-Shirt (Red)" is shown with a photo of a red long-sleeve sweatshirt. This is how it looks for `standard_user`, so it is not a defect.
- The extra check with one empty checkout field was not run for `standard_user`. It was run for `problem_user` and `error_user`.

### 2. locked_out_user

Screenshots: [`screenshots/users/locked_out_user/`](screenshots/users/locked_out_user/) (same files by test case: [screenshots index](screenshots/README.md#locked_out_user)).

Extra check: login must be refused (already automated as a login test).

| Step | Expected | Actual result | Status |
|---|---|---|---|
| A | Error message that the user is locked out, no login | Entered `locked_out_user` and `secret_sauce`, clicked Login. A red error banner appeared: "Epic sadface: Sorry, this user has been locked out." Both fields were marked with a red X. The Login page stayed open and the Products page did not open. | Pass |

Notes:
- The message contains "locked out", which is what the automated login test (TC02) checks for.

### 3. problem_user

Screenshots: [`screenshots/users/problem_user/`](screenshots/users/problem_user/) (same files by test case: [screenshots index](screenshots/README.md#problem_user)).

Focus: images, sorting, add/remove buttons, product detail page, checkout form fields.
"Button 1 to 6" means the products in reading order on the 2-column Products page (left to right, top to bottom), sorted Name (A to Z): 1 Backpack, 2 Bike Light, 3 Bolt T-Shirt, 4 Fleece Jacket, 5 Onesie, 6 Test.allTheThings() T-Shirt (Red).

| Step | Actual result | Status |
|---|---|---|
| A | Entered `problem_user` and `secret_sauce`, clicked Login. The Products page opened. | Pass |
| B (images match the products?) | No. All 6 products show the same picture (a dog with a tennis ball). The names, descriptions and prices are correct. For `standard_user` each product has its own image. | Fail |
| C (sorting works?) | No. After choosing a sort option, the list order did not change and the dropdown still showed "Name (A to Z)". | Fail |
| D (buttons and badge correct?) | Only buttons 1 (Backpack), 2 (Bike Light) and 5 (Onesie) changed to "Remove". The other 3 Add to cart buttons did nothing. The cart badge showed 1, 2, 3 correctly for the 3 items that were added. | Fail |
| E (Remove works?) | No. Clicking Remove on those 3 items did not change the button back to "Add to cart", and the badge stayed at 3. | Fail |
| F (right product opens?) | No. Clicking Sauce Labs Backpack opened the Sauce Labs Fleece Jacket page ($49.99). Clicking Sauce Labs Fleece Jacket opened a page titled "ITEM NOT FOUND" with the dog picture, the text "We're sorry, but your call could not be completed as dialled..." and the price "$√-1". | Fail |
| G | Opened the cart. It listed Backpack $29.99, Onesie $7.99 and Bike Light $9.99, the 3 items that were added. Clicked Checkout and the "Checkout: Your Information" form opened. | Pass |
| H (do all fields keep what you typed?) | No. First Name kept its text at first, but while typing the Last Name, the letters went into the First Name field and replaced its text. Only the last letter typed stayed there (First Name showed "r" and Last Name stayed empty). The Zip/Postal Code field kept what was typed (`234567`). | Fail |
| I | The Overview page could not be reached. Clicking Continue with Last Name empty showed "Error: Last Name is required". On the second try, First Name showed "user" and Last Name was still empty. | Blocked |
| J | Not possible, because Continue could not be completed. | Blocked |
| K | Opened the menu and clicked Logout. The Login page opened with empty fields. | Pass |

Notes:
- Steps I and J are marked Blocked, not Fail, because they could not be run. The cause is the Last Name problem in step H.
- Failed steps B, D, E, F and H are written up or listed in `bug_reports.md`.

### 4. performance_glitch_user

Screenshots: none (TC24, see [`screenshots/users/performance_glitch_user/`](screenshots/users/performance_glitch_user/)). This user was tested with a stopwatch, and the times are in the table below.

Focus: speed. Times were measured with a phone stopwatch.

| Measurement | standard_user (seconds) | performance_glitch_user (seconds) |
|---|---|---|
| Click Login until the Products page is visible | 0 | 5 |
| Change sorting until the list updates | 0 | 4.80 to 4.87 |
| Click Add to cart until the button changes | 0 | 0 |

| Step | Actual result | Status |
|---|---|---|
| A | Login worked but took about 5 seconds. `standard_user` was instant. | Fail |
| C | Sorting worked but took about 4.8 seconds to update the list. | Fail |
| Continue Shopping button (cart page) | Worked but was slow. The time was not measured. | Fail |
| Back Home button (order complete page) | Worked but was slow. The time was not measured. | Fail |
| B, D, E, F, G, H, I, J, K | Worked the same as for `standard_user`, with no failures or differences. | Pass |

Notes:
- No step gave a wrong result. The only difference is speed: login, sorting, Continue Shopping and Back Home are slow.
- Add to cart showed no delay (0 seconds).
- Slow responses are listed under "Other failures" in `bug_reports.md`.

### 5. error_user

Screenshots: [`screenshots/users/error_user/`](screenshots/users/error_user/) (same files by test case: [screenshots index](screenshots/README.md#error_user)).

Focus: buttons that do nothing or show errors, and checkout failures.
"Button 1 to 6" is numbered the same way as for `problem_user`.

| Step | Actual result | Status |
|---|---|---|
| A | Entered `error_user` and `secret_sauce`, clicked Login. The Products page opened. | Pass |
| B | 6 products with their own correct images, names and prices, the same as `standard_user`. | Pass |
| C | Sorting does not work. A browser message appeared: "Sorting is broken! This error has been reported to Backtrace." and the list did not change. | Fail |
| D (try all 6 Add to cart buttons one by one) | Only buttons 1 (Backpack), 2 (Bike Light) and 5 (Onesie) changed to "Remove". The other 3 buttons did nothing. | Fail |
| E (try Remove on several items) | Remove did not work on any item. Tried several times. | Fail |
| F | The detail page showed the product that was clicked. | Pass |
| G | The cart listed the added items and the checkout form opened. | Pass |
| H | The Last Name field could not be typed into (it stayed empty and showed only its "Last Name" placeholder). Continue still worked with Last Name empty, and the Overview page opened. First Name (`test`) and Zip/Postal Code (`5678`) kept their text. | Fail |
| I | The Overview listed Backpack $29.99, Bike Light $9.99 and Onesie $7.99. Item total $47.97, tax $3.84, total $51.81. $29.99 + $9.99 + $7.99 = $47.97 and $47.97 + $3.84 = $51.81, so the totals are correct. | Pass |
| J (does the order complete?) | No. Attempt 1: clicking Finish opened the Login page with the error "Epic sadface: You can only access '/checkout-complete.html' when you are logged in", although the user was logged in. Attempts 2 and 3: the Finish button did nothing. The order was not completed in any of the 3 attempts. | Fail |
| K | Logout worked. | Pass |

Notes:
- Missing check: step H shows that checkout accepts an empty Last Name. `problem_user` shows "Error: Last Name is required" when Last Name is empty, so `error_user` behaves differently. The empty-field check was not run for `standard_user`, so no baseline result is recorded.
- The error message in step J is partly cut off at the top of the banner in the screenshot.
- Failed steps D, E, H and J are written up or listed in `bug_reports.md`.

### 6. visual_user

Screenshots: [`screenshots/users/visual_user/`](screenshots/users/visual_user/) (same files by test case: [screenshots index](screenshots/README.md#visual_user)).

Focus: how the pages look, not whether they work. Each page is compared with `standard_user`.

| Page | What to compare | Actual result | Status |
|---|---|---|---|
| Products | images, names, prices, button position, cart icon | The Sauce Labs Backpack shows the dog picture instead of the backpack. The prices are wrong: Backpack $77.36, Bike Light $97.39, Bolt T-Shirt $64.57, Fleece Jacket $32.39, Onesie $12.04, Test.allTheThings() T-Shirt $17.37 (for `standard_user`: $29.99, $9.99, $15.99, $49.99, $7.99, $15.99). The cart icon sits lower, just above the sort dropdown. The Bolt T-Shirt and Fleece Jacket names are not aligned like the others. The Add to cart button of the last product is larger and shifted to the right. | Fail |
| Products (after adding items and sorting) | prices and order when sorting | The dog picture appeared on whichever product was first in the list each time (Backpack for A to Z, Test.allTheThings() T-Shirt for Z to A, Onesie for Price low to high, Fleece Jacket for Price high to low). The Backpack showed its own image again when it was not first. All 6 items were in the cart (badge 6). The prices changed after every sort and did not follow the sort order. Name (Z to A): $19.11, $66.63, $34.08, $91.84, $71.91, $50.55. Price (low to high): $20.71, $45.84, $22.46, $55.56, $82.89, $24.88. Price (high to low): $33.95, $47.2, $37.04, $61.64, $48.69, $73.93. | Fail |
| Cart | item layout, buttons, text | The cart listed 5 items (badge 5). The item names, descriptions and prices are correct ($15.99, $9.99, $49.99, $7.99, $15.99) but differ from the prices on the Products page. The green Checkout button is at the top right corner of the page instead of at the bottom right. | Fail |
| Checkout form | field alignment, text, buttons | The fields, text and buttons look the same as for `standard_user`. The typed text (`test`, `user`, `23456`) was kept. | Pass |
| Overview | item prices, totals, layout | The layout looks the same as for `standard_user`. The 2 items cost $15.99 each, item total $31.98, tax $2.56, total $34.54. The totals are correct. | Pass |
| Complete | image, text, buttons | The check mark, "Thank you for your order!" and the Back Home and Generate PDF order buttons look the same as for `standard_user`. | Pass |

Notes:
- Wrong prices on the Products page are written up as BUG-005 in `bug_reports.md`. The other visual problems are listed under "Other failures".
- The Products page screenshots show different prices each time, so the prices appear to change on every page view.