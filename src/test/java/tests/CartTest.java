package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class CartTest extends BaseTest {

    @Test
    public void addingProductUpdatesCartBadge() {
        new LoginPage(driver).login(ConfigReader.get("user"), ConfigReader.get("pass"));
        InventoryPage inventory = new InventoryPage(driver);

        inventory.addToCart("Sauce Labs Backpack");

        Assert.assertEquals(inventory.getCartCount(), "1");
    }
}