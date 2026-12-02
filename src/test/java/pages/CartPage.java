package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class CartPage {

    private final Page page;
    private final Locator pageTitle;
    private final Locator cartItems;
    private final Locator itemNames;
    private final Locator checkoutButton;
    private final Locator continueShoppingButton;

    public CartPage(Page page) {
        this.page = page;
        this.pageTitle = page.locator(".title");
        this.cartItems = page.locator(".cart_item");
        this.itemNames = page.locator(".inventory_item_name");
        this.checkoutButton = page.locator("#checkout");
        this.continueShoppingButton = page.locator("#continue-shopping");
    }

    public String getTitle() {
        return pageTitle.textContent();
    }

    public int getItemCount() {
        return cartItems.count();
    }

    public List<String> getItemNames() {
        return itemNames.allTextContents();
    }

    public boolean hasItem(String productName) {
        return getItemNames().contains(productName);
    }

    public CartPage removeItem(String productName) {
        cartItems.filter(new Locator.FilterOptions().setHasText(productName))
                .locator("button")
                .click();
        return this;
    }

    public CheckoutPage proceedToCheckout() {
        checkoutButton.click();
        return new CheckoutPage(page);
    }

    public ProductPage continueShopping() {
        continueShoppingButton.click();
        return new ProductPage(page);
    }
}
