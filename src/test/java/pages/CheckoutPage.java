package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {
    public CheckoutPage(WebDriver driver) { super(driver); }

    public void startCheckout() { click(By.id("checkout")); }

    public void enterDetails(String first, String last, String zip) {
        type(By.id("first-name"), first);
        type(By.id("last-name"), last);
        type(By.id("postal-code"), zip);
        click(By.id("continue"));
    }

    public void finish() { click(By.id("finish")); }

    public String getSuccessMessage() { return text(By.className("complete-header")); }

    public String getError() { return text(By.cssSelector("[data-test='error']")); }
}
