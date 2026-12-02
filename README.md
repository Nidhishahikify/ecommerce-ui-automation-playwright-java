# ShopSmart Playwright Java

An end-to-end UI test framework for e-commerce workflows, built with **Java 17**, **Playwright for Java**, **JUnit 5**, and **Maven**, using the Page Object Model.

The sample tests currently target [Sauce Demo](https://www.saucedemo.com). To use another application, override `baseUrl` and update the selectors in `src/test/java/pages/`.

## Coverage

- Login success and validation failures
- Product listing, sorting, and cart actions
- Cart contents, item removal, and empty-cart behavior
- Checkout validation, price summary, and order confirmation
- Failure screenshots saved to `target/screenshots/`
- HTML test report generated at `target/site/surefire-report.html`

## Prerequisites

- JDK 17 or newer
- Maven 3.8 or newer

Install the Playwright browser binaries before the first run:

```shell
mvn exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install" -Dexec.classpathScope=test
```

## Run tests

```shell
# Run all tests and generate the HTML report
mvn clean verify

# Run with a visible browser
mvn test -Dheadless=false -DslowMo=300

# Run on another installed browser
mvn test -Dbrowser=firefox

# Run a class or a single test method
mvn test -Dtest=LoginTest
mvn test -Dtest=CartTest#removeItemFromCart

# Target a different environment
mvn clean verify -DbaseUrl=https://staging.example.com
```

The GitHub Actions workflow installs the browser binaries and operating-system dependencies, runs the test suite, and generates the HTML report even if a test fails. Locally, `mvn clean verify` generates the report when tests pass; if a test fails, run `mvn surefire-report:report-only` afterward to generate it from the saved test results.

## Configuration

| Property | Default | Description |
|---|---|---|
| `baseUrl` | `https://www.saucedemo.com` | Application under test |
| `browser` | `chromium` | `chromium`, `firefox`, or `webkit` |
| `headless` | `true` | Run without a visible browser |
| `timeout` | `10000` | Default Playwright timeout in milliseconds |
| `slowMo` | `0` | Delay between browser actions in milliseconds |

## Project layout

```text
src/test/java/
├── base/       # Browser, context, and page lifecycle
├── pages/      # Login, product, cart, and checkout page objects
├── tests/      # JUnit 5 test cases
└── utils/      # Configuration and test data
.github/workflows/ui-tests.yml  # GitHub Actions workflow
```

GitHub Actions installs the Playwright browsers, runs the test suite, and uploads the Surefire results, HTML report, and any failure screenshots as workflow artifacts.
