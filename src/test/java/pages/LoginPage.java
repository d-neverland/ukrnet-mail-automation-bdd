package pages;

import models.UserCredentials;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By LOGIN_INPUT = By.id("id-text-field-0");
    private static final By PASSWORD_INPUT = By.id("id-text-field-1");
    private static final By LOGIN_BUTTON = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        logger.info("[ACTION] Authorize user '{}'", username);
        type(LOGIN_INPUT, username, "login input");
        type(PASSWORD_INPUT, password, "password input");
        click(LOGIN_BUTTON, "login button");
    }

    public void login(UserCredentials userCredentials) {
        login(userCredentials.email(), userCredentials.password());
    }
}
