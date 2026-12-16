package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By title = By.cssSelector("[data-test='title']");
    private final By itemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By addButtons = By.cssSelector("button[data-test^='add-to-cart']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
    }

    public List<String> getItemNames() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemNames))
                .stream().map(WebElement::getText).toList();
    }

    public List<Double> getItemPrices() {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemPrices))
                .stream().map(e -> Double.parseDouble(e.getText().replace("$", ""))).toList();
    }

    public void sortBy(String visibleText) {
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)))
                .selectByVisibleText(visibleText);
    }

    public void addItemsToCart(int count) {
        for (int i = 1; i <= count; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(addButtons)).click();
            wait.withMessage("Cart badge did not reach " + i + " after click " + i)
                    .until(ExpectedConditions.textToBe(cartBadge, String.valueOf(i)));
        }
    }

    public int addEveryProductToCart() {
        List<String> ids = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addButtons))
                .stream().map(e -> e.getAttribute("data-test")).toList();
        for (String id : ids) {
            driver.findElement(By.cssSelector("[data-test='" + id + "']")).click();
        }
        return ids.size();
    }

    public int getCartCount() {
        List<WebElement> badges = driver.findElements(cartBadge);
        return badges.isEmpty() ? 0 : Integer.parseInt(badges.get(0).getText());
    }
}