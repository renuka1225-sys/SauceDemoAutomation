package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends BaseTest {
    private InventoryPage inventory;

    @BeforeMethod
    public void login() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        inventory = new InventoryPage(driver);
    }

    @Test
    public void addOneProduct() {
        inventory.addBackpack();
        Assert.assertEquals(inventory.getCartCount(), "1");
    }

    @Test
    public void addTwoProducts() {
        inventory.addBackpack();
        inventory.addBikeLight();
        Assert.assertEquals(inventory.getCartCount(), "2");
    }

    @Test
    public void removeProduct() {
        inventory.addBackpack();
        inventory.removeBackpack();
        Assert.assertFalse(inventory.isCartBadgeShown());
    }
}
