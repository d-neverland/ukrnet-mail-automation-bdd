package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.BrowserSession;

public class CucumberHooks {

    private WebDriver driver;

    @Before
    public void setUpScenario() {
        BrowserSession.configureLogging();
        driver = BrowserSession.start(System.getProperty("browser"));
    }

    @After
    public void tearDownScenario() {
        BrowserSession.stop(driver);
    }
}
