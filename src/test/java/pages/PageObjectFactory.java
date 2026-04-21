package pages;

import org.openqa.selenium.WebDriver;

public class PageObjectFactory {

    private final WebDriver driver;

    public PageObjectFactory(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage loginPage() {
        return new LoginPage(driver);
    }

    public InboxPage inboxPage() {
        return new InboxPage(driver);
    }

    public ComposePage composePage() {
        return new ComposePage(driver);
    }
}
