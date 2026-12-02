package utils;

/**
 * Central place for test configuration.
 * Override from the command line, e.g.:
 *   mvn test -Dbrowser=firefox -Dheadless=false -DbaseUrl=https://www.saucedemo.com
 */
public final class TestConfig {

    private TestConfig() {}

    public static final String BASE_URL = get("baseUrl", "https://www.saucedemo.com");
    public static final String BROWSER = get("browser", "chromium");
    public static final boolean HEADLESS = Boolean.parseBoolean(get("headless", "true"));
    public static final double TIMEOUT_MS = Double.parseDouble(get("timeout", "10000"));
    public static final int SLOW_MO_MS = Integer.parseInt(get("slowMo", "0"));

    // Test data
    public static final String VALID_USER = "standard_user";
    public static final String LOCKED_USER = "locked_out_user";
    public static final String PASSWORD = "secret_sauce";

    public static final String FIRST_NAME = "John";
    public static final String LAST_NAME = "Doe";
    public static final String POSTAL_CODE = "560001";

    private static String get(String key, String defaultValue) {
        String value = System.getProperty(key);
        // Maven passes an unresolved "${key}" when the property isn't set
        if (value == null || value.isBlank() || value.startsWith("${")) {
            return defaultValue;
        }
        return value;
    }
}
