package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void validLogin() {
        new LoginPage(driver).login("standard_user", "secret_sauce");
        Assert.assertEquals(new InventoryPage(driver).getTitle(), "Products");
    }

    @DataProvider
    public Object[][] invalidLogins() {
        return new Object[][] {
            {"locked_out_user", "secret_sauce", "locked out"},
            {"standard_user", "wrong_password", "do not match"},
            {"", "secret_sauce", "Username is required"},
            {"standard_user", "", "Password is required"}
        };
    }

    @Test(dataProvider = "invalidLogins")
    public void invalidLogin(String user, String password, String expected) {
        LoginPage page = new LoginPage(driver);
        page.login(user, password);
        Assert.assertTrue(page.getError().contains(expected));
    }
}
