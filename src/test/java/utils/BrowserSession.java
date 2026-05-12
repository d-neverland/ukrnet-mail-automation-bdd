package utils;

import config.TestConfig;
import driver.Browser;
import driver.WebDriverFactory;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.bridge.SLF4JBridgeHandler;

import java.util.Locale;

public final class BrowserSession {

    private static final Logger LOGGER = LoggerFactory.getLogger(BrowserSession.class);
    private static final TestConfig CONFIG = TestConfig.getInstance();
    private static final Dimension DEFAULT_WINDOW_SIZE = new Dimension(1920, 1080);
    private static final WebDriverFactory WEB_DRIVER_FACTORY = new WebDriverFactory();

    private BrowserSession() {
    }

    public static void configureLogging() {
        java.util.logging.LogManager.getLogManager().reset();
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
        LOGGER.debug("SLF4J bridge for java.util.logging is configured");
    }

    public static WebDriver start(String browserName) {
        String resolvedBrowserName = CONFIG.getBrowserName(browserName);
        Browser browser = Browser.getByNameIgnoreCase(resolvedBrowserName);

        System.setProperty("profile", browser.name().toLowerCase(Locale.ROOT));

        boolean headless = CONFIG.isHeadless();

        LOGGER.info(
                "[ACTION] Preparing driver for browser='%s', profile='%s', headless=%s"
                        .formatted(browser, CONFIG.getProfile(), headless)
        );

        WebDriver driver = WEB_DRIVER_FACTORY.createDriver(browser, headless);
        DriverHolder.setDriver(driver);
        if (headless) {
            driver.manage().window().setSize(DEFAULT_WINDOW_SIZE);
        } else {
            driver.manage().window().maximize();
        }
        driver.get(CONFIG.getBaseUrl());
        LOGGER.debug("Opened base URL {}", CONFIG.getBaseUrl());
        return driver;
    }

    public static void stop(WebDriver driver) {
        if (driver != null) {
            LOGGER.info("[ACTION] Closing browser session");
            driver.quit();
        }
        DriverHolder.removeDriver();
    }
}
