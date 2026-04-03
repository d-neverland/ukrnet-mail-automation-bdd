import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class WebDriverFactory {

    private static final String HEADLESS_ARG = "--headless";

    public static WebDriver createDriver(Browser browser) {
        return switch (browser) {
            case CHROME -> {
                ChromeOptions chromeOptions = new ChromeOptions();
                //chromeOptions.addArguments(HEADLESS_ARG);
                chromeOptions.addArguments("--window-size=1920,1080");
                yield new ChromeDriver(chromeOptions);
            }
            case FIREFOX -> {
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments(HEADLESS_ARG);
                yield new FirefoxDriver(firefoxOptions);
            }
        };
    }
}
