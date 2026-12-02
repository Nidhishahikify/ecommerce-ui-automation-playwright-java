package tests;

import base.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.ProductPage;

import static org.junit.jupiter.api.Assertions.*;

class CartTest extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    private ProductPage products;

    @BeforeEach
    void setUp() {
        loginAsValidUser();
        products = new ProductPage(page);
    }

    @Test
    @DisplayName("Added product appears in the cart")
    void addedProductAppearsInCart() {
        products.addToCart(BACKPACK);
        CartPage cart = products.openCart();

        assertEquals("Your Cart", cart.getTitle());
        assertEquals(1, cart.getItemCount());
        assertTrue(cart.hasItem(BACKPACK));
    }

    @Test
    @DisplayName("Multiple products can be added")
    void multipleProductsInCart() {
        products.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        CartPage cart = products.openCart();

        assertEquals(2, cart.getItemCount());
        assertTrue(cart.hasItem(BACKPACK));
        assertTrue(cart.hasItem(BIKE_LIGHT));
    }

    @Test
    @DisplayName("Item can be removed from the cart")
    void removeItemFromCart() {
        products.addToCart(BACKPACK).addToCart(BIKE_LIGHT);
        CartPage cart = products.openCart().removeItem(BACKPACK);

        assertEquals(1, cart.getItemCount());
        assertFalse(cart.hasItem(BACKPACK));
    }

    @Test
    @DisplayName("Continue shopping returns to products")
    void continueShopping() {
        products.addToCart(BACKPACK);
        ProductPage back = products.openCart().continueShopping();

        assertTrue(back.isLoaded());
        assertEquals(1, back.getCartBadgeCount());
    }

    @Test
    @DisplayName("Empty cart shows no products")
    void emptyCartShowsNoProducts() {
        CartPage cart = products.openCart();

        assertEquals(0, cart.getItemCount());
    }
}
