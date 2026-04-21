package pages.components;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class RichTextEditor {

    private static final Logger LOGGER = LoggerFactory.getLogger(RichTextEditor.class);
    private static final By IFRAME_LOCATOR = By.tagName("iframe");
    private static final By BODY_LOCATOR = By.id("tinymce");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RichTextEditor(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void typeText(String body) {
        LOGGER.info("[ACTION] Fill email body");
        switchToEditorFrame();

        WebElement editorBody = wait.until(ExpectedConditions.visibilityOfElementLocated(BODY_LOCATOR));
        editorBody.click();
        editorBody.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editorBody.sendKeys(body);

        driver.switchTo().defaultContent();
    }

    private void switchToEditorFrame() {
        LOGGER.debug("Switching to compose editor iframe");
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.presenceOfElementLocated(IFRAME_LOCATOR));
        List<WebElement> iframes = driver.findElements(IFRAME_LOCATOR);

        for (int i = 0; i < iframes.size(); i++) {
            driver.switchTo().defaultContent();
            driver.switchTo().frame(i);

            if (!driver.findElements(BODY_LOCATOR).isEmpty()) {
                return;
            }
        }

        driver.switchTo().defaultContent();
        throw new NoSuchElementException("Could not find iframe containing body with id='tinymce'");
    }
}
