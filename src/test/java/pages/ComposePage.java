package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ComposePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(id = "compose-to")
    private WebElement receiverField;
    @FindBy(id = "compose-subject")
    private WebElement subjectField;
    @FindBy(id = "tinymce")
    private WebElement bodyField;
    @FindBy(xpath = "//button[normalize-space()='Надіслати']")
    private WebElement sendButton;

    public ComposePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void fillEmail(String to, String subject, String body) {
        WebElement toField = wait.until(ExpectedConditions.elementToBeClickable(receiverField));
        toField.click();
        toField.sendKeys(to);
        toField.sendKeys(Keys.TAB);

        WebElement subjField = wait.until(ExpectedConditions.elementToBeClickable(subjectField));
        subjField.click();
        subjField.clear();
        subjField.sendKeys(subject);

        wait.until(ExpectedConditions.attributeToBe(subjectField, "value", subject));

        fillBody(body);
    }

    public void sendEmail() {
        wait.until(ExpectedConditions.elementToBeClickable(sendButton)).click();
    }

    private void fillBody(String body) {
        switchToEditorFrame();

        WebElement bodyField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("tinymce"))
        );

        bodyField.click();
        bodyField.sendKeys(body);

        driver.switchTo().defaultContent();
    }

    private void switchToEditorFrame() {
        driver.switchTo().defaultContent();

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("iframe")));
        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

        for (int i = 0; i < iframes.size(); i++) {
            driver.switchTo().defaultContent();
            driver.switchTo().frame(i);

            if (!driver.findElements(By.id("tinymce")).isEmpty()) {
                return;
            }
        }

        driver.switchTo().defaultContent();
        throw new NoSuchElementException("Could not find iframe containing body with id='tinymce'");
    }
}

