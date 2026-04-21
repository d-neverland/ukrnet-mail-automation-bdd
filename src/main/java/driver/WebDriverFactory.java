package driver;

import org.openqa.selenium.WebDriver;

import java.util.EnumMap;
import java.util.Map;

public class WebDriverFactory {

    private final Map<Browser, DriverCreator> driverCreators;

    public WebDriverFactory() {
        this.driverCreators = new EnumMap<>(Browser.class);
        driverCreators.put(Browser.CHROME, new ChromeDriverCreator());
        driverCreators.put(Browser.FIREFOX, new FirefoxDriverCreator());
    }

    public WebDriver createDriver(Browser browser) {
        return createDriver(browser, false);
    }

    public WebDriver createDriver(Browser browser, boolean headless) {
        DriverCreator driverCreator = driverCreators.get(browser);
        if (driverCreator == null) {
            throw new IllegalArgumentException("No driver creator is registered for browser: " + browser);
        }
        return driverCreator.create(headless);
    }
}
