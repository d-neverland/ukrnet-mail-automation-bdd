package driver;

import org.openqa.selenium.WebDriver;

public interface DriverCreator {

    WebDriver create(boolean headless);
}
