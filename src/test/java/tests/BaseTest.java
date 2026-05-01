package tests;

import config.TestConfig;
import driver.Browser;
import driver.WebDriverFactory;
import io.qameta.allure.testng.AllureTestNg;
import listeners.ScreenshotListener;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.bridge.SLF4JBridgeHandler;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import utils.DriverHolder;

import java.util.Locale;

@Listeners({ScreenshotListener.class, AllureTestNg.class})
public abstract class BaseTest {

    private static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);
    private static final TestConfig CONFIG = TestConfig.getInstance();
    private static final Dimension DEFAULT_WINDOW_SIZE = new Dimension(1920, 1080);

    @BeforeSuite
    public void configureLogging() {
        java.util.logging.LogManager.getLogManager().reset();
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
        LOGGER.debug("SLF4J bridge for java.util.logging is configured");
    }

    protected WebDriver driver;
    private final WebDriverFactory webDriverFactory = new WebDriverFactory();

    @BeforeMethod
    public void setUp(ITestContext context) {
        String browserName = context.getCurrentXmlTest().getParameter("browser");
        String resolvedBrowserName = CONFIG.getBrowserName(browserName);
        Browser browser = Browser.getByNameIgnoreCase(resolvedBrowserName);

        System.setProperty("profile", browser.name().toLowerCase(Locale.ROOT));

        boolean headless = CONFIG.isHeadless();

        LOGGER.info(
                "[ACTION] Preparing driver for browser='%s', profile='%s', headless=%s"
                        .formatted(browser, CONFIG.getProfile(), headless)
        );

        driver = webDriverFactory.createDriver(browser, headless);
        DriverHolder.setDriver(driver);
        if (headless) {
            driver.manage().window().setSize(DEFAULT_WINDOW_SIZE);
        } else {
            driver.manage().window().maximize();
        }
        driver.get(CONFIG.getBaseUrl());
        LOGGER.debug("Opened base URL {}", CONFIG.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            LOGGER.info("[ACTION] Closing browser session");
            driver.quit();
        }
        DriverHolder.removeDriver();
    }
}
