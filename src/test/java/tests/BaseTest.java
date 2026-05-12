package tests;

import io.qameta.allure.testng.AllureTestNg;
import listeners.ScreenshotListener;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.BrowserSession;

@Listeners({ScreenshotListener.class, AllureTestNg.class})
public abstract class BaseTest {

    @BeforeSuite
    public void configureLogging() {
        BrowserSession.configureLogging();
    }

    protected WebDriver driver;

    @BeforeMethod
    public void setUp(ITestContext context) {
        String browserName = context.getCurrentXmlTest().getParameter("browser");
        driver = BrowserSession.start(browserName);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        BrowserSession.stop(driver);
    }
}
