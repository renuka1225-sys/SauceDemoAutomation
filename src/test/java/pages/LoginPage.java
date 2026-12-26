package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) { super(driver); }

    public void login(String username, String password) {
        type(By.id("user-name"), username);
        type(By.id("password"), password);
        click(By.id("login-button"));
    }

    public String getError() { return text(By.cssSelector("[data-test='error']")); }
}
