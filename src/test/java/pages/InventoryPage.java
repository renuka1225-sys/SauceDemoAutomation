package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    public InventoryPage(WebDriver driver) { super(driver); }

    public String getTitle() { return text(By.className("title")); }

    public void addBackpack() { click(By.id("add-to-cart-sauce-labs-backpack")); }

    public void addBikeLight() { click(By.id("add-to-cart-sauce-labs-bike-light")); }

    public void removeBackpack() { click(By.id("remove-sauce-labs-backpack")); }

    public String getCartCount() { return text(By.className("shopping_cart_badge")); }

    public boolean isCartBadgeShown() {
        return !driver.findElements(By.className("shopping_cart_badge")).isEmpty();
    }

    public void openCart() { click(By.className("shopping_cart_link")); }
}
