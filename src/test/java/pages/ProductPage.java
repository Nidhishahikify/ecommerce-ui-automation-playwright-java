package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.List;

public class ProductPage {

    private final Page page;
    private final Locator pageTitle;
    private final Locator productItems;
    private final Locator productNames;
    private final Locator productPrices;
    private final Locator sortDropdown;
    private final Locator cartLink;
    private final Locator cartBadge;

    public ProductPage(Page page) {
        this.page = page;
        this.pageTitle = page.locator(".title");
        this.productItems = page.locator(".inventory_item");
        this.productNames = page.locator(".inventory_item_name");
        this.productPrices = page.locator(".inventory_item_price");
        this.sortDropdown = page.locator("[data-test='product-sort-container']");
        this.cartLink = page.locator(".shopping_cart_link");
        this.cartBadge = page.locator(".shopping_cart_badge");
    }

    public String getTitle() {
        return pageTitle.textContent();
    }

    public boolean isLoaded() {
        pageTitle.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return "Products".equals(pageTitle.innerText().trim());
    }

    public int getProductCount() {
        return productItems.count();
    }

    public List<String> getProductNames() {
        return productNames.allTextContents();
    }

    public List<Double> getProductPrices() {
        return productPrices.allTextContents().stream()
                .map(p -> Double.parseDouble(p.replace("$", "")))
                .toList();
    }

    public ProductPage sortBy(String optionValue) {
        // az, za, lohi, hilo
        sortDropdown.selectOption(optionValue);
        return this;
    }

    /** Adds a product by its visible name, e.g. "Sauce Labs Backpack". */
    public ProductPage addToCart(String productName) {
        productItems.filter(new Locator.FilterOptions().setHasText(productName))
                .locator("button")
                .click();
        return this;
    }

    public ProductPage removeFromCart(String productName) {
        return addToCart(productName); // same button toggles Add/Remove
    }

    public int getCartBadgeCount() {
        return cartBadge.isVisible() ? Integer.parseInt(cartBadge.textContent()) : 0;
    }

    public void openProduct(String productName) {
        productNames.filter(new Locator.FilterOptions().setHasText(productName)).click();
    }

    public CartPage openCart() {
        cartLink.click();
        return new CartPage(page);
    }
}
