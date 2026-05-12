package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class CucumberTestRunner extends AbstractTestNGCucumberTests {

    private static final String BROWSER_PARAMETER = "browser";

    @Override
    @BeforeClass(alwaysRun = true)
    public void setUpClass(ITestContext context) {
        setSystemPropertyFromTestParameter(context, BROWSER_PARAMETER);
        super.setUpClass(context);
    }

    private void setSystemPropertyFromTestParameter(ITestContext context, String parameterName) {
        String parameterValue = context.getCurrentXmlTest().getParameter(parameterName);
        if (parameterValue != null && !parameterValue.isBlank()) {
            System.setProperty(parameterName, parameterValue);
        }
    }
}
