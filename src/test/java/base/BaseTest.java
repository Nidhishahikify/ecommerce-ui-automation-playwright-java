package base;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import pages.LoginPage;
import utils.TestConfig;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * One Playwright + Browser per test class, a fresh BrowserContext + Page per test
 * (clean cookies/storage every time, so tests stay independent).
 */
public abstract class BaseTest {

    protected static Playwright playwright;
    protected static Browser browser;

    protected BrowserContext context;
    protected Page page;

    @RegisterExtension
    protected final AfterTestExecutionCallback failureScreenshot = this::captureFailureScreenshot;

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create();
        BrowserType type = switch (TestConfig.BROWSER.toLowerCase()) {
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            default -> playwright.chromium();
        };
        browser = type.launch(new BrowserType.LaunchOptions()
                .setHeadless(TestConfig.HEADLESS)
                .setSlowMo(TestConfig.SLOW_MO_MS));
    }

    @AfterAll
    static void closeBrowser() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    @BeforeEach
    void createContextAndPage() {
        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1366, 768));
        context.setDefaultTimeout(TestConfig.TIMEOUT_MS);
        page = context.newPage();
    }

    @AfterEach
    void closeContext() {
        if (context != null) context.close();
    }

    private void captureFailureScreenshot(ExtensionContext extensionContext) throws IOException {
        if (extensionContext.getExecutionException().isEmpty() || page == null || page.isClosed()) {
            return;
        }

        Path screenshotDirectory = Path.of("target", "screenshots");
        Files.createDirectories(screenshotDirectory);
        String testName = extensionContext.getRequiredTestMethod().getName()
                .replaceAll("[^a-zA-Z0-9._-]", "_");
        Path screenshotPath = screenshotDirectory.resolve(
                extensionContext.getRequiredTestClass().getSimpleName() + "-"
                        + testName + "-" + System.currentTimeMillis() + ".png");
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(screenshotPath)
                .setFullPage(true));
        System.err.println("Failure screenshot saved to " + screenshotPath.toAbsolutePath());
    }

    /** Shortcut used by Product/Cart/Checkout tests that need a logged-in session. */
    protected void loginAsValidUser() {
        new LoginPage(page)
                .navigate()
                .login(TestConfig.VALID_USER, TestConfig.PASSWORD);
    }
}
