package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPage {

    private final Page page;
    private final Locator firstName;
    private final Locator lastName;
    private final Locator postalCode;
    private final Locator continueButton;
    private final Locator finishButton;
    private final Locator cancelButton;
    private final Locator errorMessage;
    private final Locator summarySubtotal;
    private final Locator summaryTax;
    private final Locator summaryTotal;
    private final Locator confirmationHeader;
    private final Locator backHomeButton;

    public CheckoutPage(Page page) {
        this.page = page;
        this.firstName = page.locator("#first-name");
        this.lastName = page.locator("#last-name");
        this.postalCode = page.locator("#postal-code");
        this.continueButton = page.locator("#continue");
        this.finishButton = page.locator("#finish");
        this.cancelButton = page.locator("#cancel");
        this.errorMessage = page.locator("[data-test='error']");
        this.summarySubtotal = page.locator(".summary_subtotal_label");
        this.summaryTax = page.locator(".summary_tax_label");
        this.summaryTotal = page.locator(".summary_total_label");
        this.confirmationHeader = page.locator(".complete-header");
        this.backHomeButton = page.locator("#back-to-products");
    }

    public CheckoutPage fillInformation(String first, String last, String zip) {
        firstName.fill(first);
        lastName.fill(last);
        postalCode.fill(zip);
        return this;
    }

    public CheckoutPage clickContinue() {
        continueButton.click();
        return this;
    }

    public CheckoutPage finish() {
        finishButton.click();
        return this;
    }

    public CartPage cancel() {
        cancelButton.click();
        return new CartPage(page);
    }

    public String getErrorMessage() {
        return errorMessage.textContent();
    }

    public String getSummaryTotal() {
        return summaryTotal.textContent();
    }

    public String getSummarySubtotal() {
        return summarySubtotal.textContent();
    }

    public String getSummaryTax() {
        return summaryTax.textContent();
    }

    public String getConfirmationMessage() {
        return confirmationHeader.textContent();
    }

    public boolean isOrderComplete() {
        return confirmationHeader.isVisible();
    }

    public ProductPage backToProducts() {
        backHomeButton.click();
        return new ProductPage(page);
    }
}
