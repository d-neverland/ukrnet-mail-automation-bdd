import org.openqa.selenium.WebDriver;
import org.slf4j.bridge.SLF4JBridgeHandler;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

public class BaseTest {

    private static final String BASE_URL = "https://mail.ukr.net/";

    @BeforeSuite
    public void configureLogging() {
        java.util.logging.LogManager.getLogManager().reset();
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
    }

    protected WebDriver driver;

    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browserName) {
        Browser browser = Browser.getByNameIgnoreCase(browserName);
        driver = WebDriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
