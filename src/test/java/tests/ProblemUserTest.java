package tests;

import base.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Automates BUG-004 (docs/bug_reports.md): with problem_user, Add to cart works on
 * only 3 of 6 products, so the cart badge shows 3 instead of 6. Test case TC16.
 *
 * The test is disabled because it fails on purpose: the defect is in the application,
 * not in the test. Maven (mvn test) skips it. Note that IntelliJ runs a single test
 * class even when it is disabled, so running this class alone shows the failure.
 * To see it fail with Maven, remove the @Disabled line.
 */
@Disabled("BUG-004: Add to cart works on only 3 of 6 products for problem_user (known defect)")
public class ProblemUserTest extends BaseTest {
    private InventoryPage inventory;

    @BeforeEach
    void loginFirst() {
        new LoginPage(driver).login("problem_user", "secret_sauce");
        inventory = new InventoryPage(driver);
    }

    @Test
    void addToCartWorksOnAllProducts() {
        int products = inventory.addEveryProductToCart();

        assertEquals(products, inventory.getCartCount(),
                "BUG-004: cart badge should match the number of products clicked");
    }
}