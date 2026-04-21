package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeDriverCreator implements DriverCreator {

    private static final String HEADLESS_ARG = "--headless";
    private static final String WINDOW_SIZE_ARG = "--window-size=1920,1080";

    @Override
    public WebDriver create(boolean headless) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions chromeOptions = new ChromeOptions();
        if (headless) {
            // the site starts human verification in Chrome headless mode and the test fails.
            // chromeOptions.addArguments(HEADLESS_ARG);
        }
        chromeOptions.addArguments(WINDOW_SIZE_ARG);

        return new ChromeDriver(chromeOptions);
    }
}
