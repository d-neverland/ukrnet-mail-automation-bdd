package pages;

import config.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {

    private static final TestConfig CONFIG = TestConfig.getInstance();

    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, CONFIG.getDefaultTimeout());
    }

    protected void click(WebElement element, String elementName) {
        logger.info("[ACTION] Click '{}'", elementName);
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void type(WebElement element, String text, String elementName) {
        logger.info("[ACTION] Type into '{}'", elementName);
        WebElement webElement = wait.until(ExpectedConditions.visibilityOf(element));
        webElement.clear();
        webElement.sendKeys(text);
        logger.debug("Entered {} characters into '{}'", text.length(), elementName);
    }

    protected void click(By locator, String elementName) {
        logger.info("[ACTION] Click '{}'", elementName);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text, String elementName) {
        logger.info("[ACTION] Type into '{}'", elementName);
        WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        webElement.clear();
        webElement.sendKeys(text);
        logger.debug("Entered {} characters into '{}'", text.length(), elementName);
    }
}

