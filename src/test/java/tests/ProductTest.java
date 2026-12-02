package tests;

import base.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.ProductPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest extends BaseTest {

    private ProductPage products;

    @BeforeEach
    void setUp() {
        loginAsValidUser();
        products = new ProductPage(page);
    }

    @Test
    @DisplayName("Product list shows 6 items")
    void productListIsDisplayed() {
        assertTrue(products.isLoaded());
        assertEquals(6, products.getProductCount());
    }

    @Test
    @DisplayName("Sort by name Z to A")
    void sortByNameDescending() {
        products.sortBy("za");

        List<String> actual = products.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Sort by price low to high")
    void sortByPriceAscending() {
        products.sortBy("lohi");

        List<Double> actual = products.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Adding a product updates the cart badge")
    void addToCartUpdatesBadge() {
        products.addToCart("Sauce Labs Backpack");

        assertEquals(1, products.getCartBadgeCount());
    }

    @Test
    @DisplayName("Removing a product clears the cart badge")
    void removeFromCartClearsBadge() {
        products.addToCart("Sauce Labs Backpack")
                .removeFromCart("Sauce Labs Backpack");

        assertEquals(0, products.getCartBadgeCount());
    }
}
