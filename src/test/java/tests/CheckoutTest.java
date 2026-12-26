package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CheckoutTest extends BaseTest {
    private CheckoutPage checkout;

    @BeforeMethod
    public void goToCheckout() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addBackpack();
        inventory.openCart();
        checkout = new CheckoutPage(driver);
        checkout.startCheckout();
    }

    @Test
    public void completeOrder() {
        checkout.enterDetails("Test", "User", "411001");
        checkout.finish();
        Assert.assertEquals(checkout.getSuccessMessage(), "Thank you for your order!");
    }

    @Test
    public void firstNameRequired() {
        checkout.enterDetails("", "User", "411001");
        Assert.assertTrue(checkout.getError().contains("First Name is required"));
    }
}
