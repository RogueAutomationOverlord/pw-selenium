package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.ElementActions;

public class InventoryPage {
    private final ElementActions actions;

    private final By title = By.cssSelector("[data-test='title']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");

    public InventoryPage(WebDriver driver) {
        this.actions = new ElementActions(driver);
    }

    public String getTitle() {
        return actions.getText(title);
    }

    public void addToCart(String productName) {
        By addButton = By.xpath("//div[@data-test='inventory-item'][.//*[text()='"
                + productName + "']]//button");
        actions.click(addButton);
    }

    public String getCartCount() {
        return actions.getText(cartBadge);
    }
}