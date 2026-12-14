package tests;

import base.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InventoryTest extends BaseTest {
    private InventoryPage inventory;

    @BeforeEach
    void loginFirst() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        inventory = new InventoryPage(driver);
    }

    @Test
    void productsPageShowsSixItems() {
        assertEquals("Products", inventory.getTitle());
        assertEquals(6, inventory.getItemNames().size());
    }

    @Test
    void sortNameAToZ() {
        inventory.sortBy("Name (A to Z)");
        List<String> expected = new ArrayList<>(inventory.getItemNames());
        Collections.sort(expected);
        assertEquals(expected, inventory.getItemNames());
    }

    @Test
    void sortNameZToA() {
        inventory.sortBy("Name (Z to A)");
        List<String> expected = new ArrayList<>(inventory.getItemNames());
        expected.sort(Collections.reverseOrder());
        assertEquals(expected, inventory.getItemNames());
    }

    @Test
    void sortPriceLowToHigh() {
        inventory.sortBy("Price (low to high)");
        List<Double> expected = new ArrayList<>(inventory.getItemPrices());
        Collections.sort(expected);
        assertEquals(expected, inventory.getItemPrices());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 6})
    void cartBadgeMatchesItemsAdded(int count) {
        inventory.addItemsToCart(count);
        assertEquals(count, inventory.getCartCount());
    }
}