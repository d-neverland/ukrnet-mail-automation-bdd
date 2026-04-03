package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InboxPage {

    private static final String DRAFT_BY_SUBJECT_XPATH = "//span[@class='ftTyQ6mI' and normalize-space()='%s']";
    private static final String SENT_BY_SUBJECT_XPATH = "//a[contains(@href,'/sent/')][.//*[normalize-space()='%s']]";
    private final WebDriverWait wait;
    private final WebDriver driver;
    @FindBy(xpath = "//a[contains(@href,'inbox')]")
    private WebElement inboxLabel;
    @FindBy(xpath = "//a[contains(@href,'draft')]")
    private WebElement draftsFolder;
    @FindBy(xpath = "//a[contains(@href,'sent')]")
    private WebElement sentFolder;
    @FindBy(xpath = "//button[@type='button' and text()='Написати листа']")
    private WebElement composeButton;

    public InboxPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isLoginSuccessful() {
        try {
            wait.until(ExpectedConditions.urlContains("/desktop/"));
            wait.until(ExpectedConditions.elementToBeClickable(composeButton));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openDrafts() {
        wait.until(ExpectedConditions.elementToBeClickable(draftsFolder)).click();
    }

    public void openSent() {
        wait.until(ExpectedConditions.elementToBeClickable(sentFolder)).click();
    }

    public void clickCompose() {
        wait.until(ExpectedConditions.elementToBeClickable(composeButton)).click();
    }

    private By draftBySubject(String subject) {
        return By.xpath(DRAFT_BY_SUBJECT_XPATH.formatted(subject));
    }

    private By sentBySubject(String subject) {
        return By.xpath(SENT_BY_SUBJECT_XPATH.formatted(subject));
    }

    public void openDraftBySubject(String subject) {
        wait.until(ExpectedConditions.elementToBeClickable(draftBySubject(subject))).click();
    }

    public boolean isDraftPresent(String subject) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(draftBySubject(subject)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isDraftAbsent(String subject) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            return shortWait.until(ExpectedConditions.invisibilityOfElementLocated(draftBySubject(subject)));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isSentPresent(String subject) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(sentBySubject(subject)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
