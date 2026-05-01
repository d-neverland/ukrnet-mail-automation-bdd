package listeners;

import io.qameta.allure.Allure;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.DriverHolder;
import utils.ScreenshotUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScreenshotListener implements ITestListener, IInvokedMethodListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScreenshotListener.class);

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("[ACTION] Starting suite '{}'", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        LOGGER.info("[ACTION] Starting test '{}'", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("[ACTION] Test '{}' finished successfully", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.error("Test '{}' failed", result.getMethod().getMethodName(), result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.warn("Test '{}' was skipped", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("[ACTION] Finished suite '{}'", context.getName());
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult result) {
        if (method.isTestMethod()) {
            captureAndAttachScreenshot(result, getStatusLabel(result));
        }
    }

    private void captureAndAttachScreenshot(ITestResult result, String status) {
        WebDriver driver = DriverHolder.getDriver();
        if (driver == null) {
            LOGGER.warn("Screenshot was skipped because no active WebDriver was found");
            return;
        }

        try {
            Path screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName(), status);
            attachScreenshotToAllure(screenshotPath, status);
            LOGGER.info("{} screenshot saved to {}", capitalize(status), screenshotPath);
        } catch (RuntimeException exception) {
            LOGGER.error("Failed to capture screenshot for test '{}'", result.getMethod().getMethodName(), exception);
        }
    }

    private void attachScreenshotToAllure(Path screenshotPath, String status) {
        try (InputStream screenshot = Files.newInputStream(screenshotPath)) {
            Allure.addAttachment(capitalize(status) + " screenshot", "image/png", screenshot, ".png");
        } catch (IOException exception) {
            LOGGER.error("Failed to attach screenshot to Allure report: {}", screenshotPath, exception);
        }
    }

    private String capitalize(String value) {
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }

    private String getStatusLabel(ITestResult result) {
        return switch (result.getStatus()) {
            case ITestResult.SUCCESS -> "success";
            case ITestResult.FAILURE -> "failure";
            case ITestResult.SKIP -> "skipped";
            default -> "finished";
        };
    }
}
