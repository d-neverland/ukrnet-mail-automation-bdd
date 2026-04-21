package driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxDriverCreator implements DriverCreator {

    private static final String HEADLESS_ARG = "-headless";
    private static final String WIDTH_ARG = "--width=1920";
    private static final String HEIGHT_ARG = "--height=1080";

    @Override
    public WebDriver create(boolean headless) {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions firefoxOptions = new FirefoxOptions();
        if (headless) {
            firefoxOptions.addArguments(HEADLESS_ARG);
        }
        firefoxOptions.addArguments(WIDTH_ARG, HEIGHT_ARG);

        return new FirefoxDriver(firefoxOptions);
    }
}
