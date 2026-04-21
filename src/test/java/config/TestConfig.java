package config;

import models.UserCredentials;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Locale;
import java.util.Properties;

public final class TestConfig {

    private static final String DEFAULT_PROFILE = "chrome";
    private static final String PROFILE_SYSTEM_PROPERTY = "profile";
    private static final String BROWSER_SYSTEM_PROPERTY = "browser";
    private static final String HEADLESS_SYSTEM_PROPERTY = "headless";
    private static final String DEFAULT_TIMEOUT_KEY = "default.timeout.seconds";
    private static final TestConfig INSTANCE = new TestConfig();

    private final String defaultProfile;
    private final Properties defaultProperties;

    private TestConfig() {
        this.defaultProfile = resolveProfile();
        this.defaultProperties = loadProfileProperties(defaultProfile);
    }

    public static TestConfig getInstance() {
        return INSTANCE;
    }

    public String getProfile() {
        return resolveActiveProfile();
    }

    public String getBaseUrl() {
        return getRequiredProperty("base.url");
    }

    public UserCredentials getUserCredentials() {
        return new UserCredentials(
                getRequiredProperty("user.email"),
                getRequiredProperty("user.password")
        );
    }

    public String getDefaultRecipient() {
        return getRequiredProperty("mail.recipient");
    }

    public String getBrowserName(String suiteBrowser) {
        if (hasText(suiteBrowser)) {
            return suiteBrowser;
        }
        String browserFromSystem = System.getProperty(BROWSER_SYSTEM_PROPERTY);
        if (hasText(browserFromSystem)) {
            return browserFromSystem;
        }
        return getProperty("browser.default", "CHROME");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty(
                HEADLESS_SYSTEM_PROPERTY,
                getProperty("headless", "false")
        ));
    }

    public Duration getDefaultTimeout() {
        long timeoutInSeconds = Long.parseLong(getProperty(DEFAULT_TIMEOUT_KEY, "10"));
        return Duration.ofSeconds(timeoutInSeconds);
    }

    private static String resolveProfile() {
        return System.getProperty(PROFILE_SYSTEM_PROPERTY, DEFAULT_PROFILE)
                .trim()
                .toLowerCase(Locale.ROOT);
    }

    private String resolveActiveProfile() {
        String profileFromSystem = System.getProperty(PROFILE_SYSTEM_PROPERTY);
        if (hasText(profileFromSystem)) {
            return profileFromSystem.trim().toLowerCase(Locale.ROOT);
        }
        return defaultProfile;
    }

    private Properties getActiveProperties() {
        String activeProfile = resolveActiveProfile();
        if (activeProfile.equals(defaultProfile)) {
            return defaultProperties;
        }
        return loadProfileProperties(activeProfile);
    }

    private static Properties loadProfileProperties(String profile) {
        String resourcePath = "profiles/" + profile + ".properties";
        try (InputStream inputStream = TestConfig.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Profile config was not found: " + resourcePath);
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to load profile config: " + resourcePath, exception);
        }
    }

    private String getRequiredProperty(String key) {
        String value = getActiveProperties().getProperty(key);
        if (!hasText(value)) {
            throw new IllegalStateException("Required property is missing: " + key);
        }
        return value.trim();
    }

    private String getProperty(String key, String defaultValue) {
        return getActiveProperties().getProperty(key, defaultValue).trim();
    }

    private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
