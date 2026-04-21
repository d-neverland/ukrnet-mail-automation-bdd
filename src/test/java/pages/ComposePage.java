package pages;

import models.EmailMessage;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.components.RichTextEditor;

public class ComposePage extends BasePage {

    private static final By RECIPIENT_FIELD = By.id("compose-to");
    private static final By SUBJECT_FIELD = By.id("compose-subject");
    private static final By SEND_BUTTON = By.xpath("//button[normalize-space()='Надіслати']");

    private final RichTextEditor richTextEditor;

    public ComposePage(WebDriver driver) {
        super(driver);
        this.richTextEditor = new RichTextEditor(driver, wait);
    }

    public void fillEmail(String to, String subject, String body) {
        logger.info("[ACTION] Fill email for recipient '{}' with subject '{}'", to, subject);
        WebElement toField = wait.until(ExpectedConditions.elementToBeClickable(RECIPIENT_FIELD));
        toField.click();
        toField.sendKeys(to);
        toField.sendKeys(Keys.TAB);

        WebElement subjField = wait.until(ExpectedConditions.elementToBeClickable(SUBJECT_FIELD));
        subjField.click();
        subjField.clear();
        subjField.sendKeys(subject);
        wait.until(ExpectedConditions.attributeToBe(SUBJECT_FIELD, "value", subject));

        richTextEditor.typeText(body);
    }

    public void fillEmail(EmailMessage emailMessage) {
        fillEmail(emailMessage.recipient(), emailMessage.subject(), emailMessage.body());
    }

    public void sendEmail() {
        click(SEND_BUTTON, "send button");
    }
}
