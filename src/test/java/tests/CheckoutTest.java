package tests;

import base.BaseTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductPage;
import utils.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutTest extends BaseTest {

    private CheckoutPage checkout;

    @BeforeEach
    void setUp() {
        loginAsValidUser();
        ProductPage products = new ProductPage(page);
        products.addToCart("Sauce Labs Backpack");
        CartPage cart = products.openCart();
        checkout = cart.proceedToCheckout();
    }

    @Test
    @DisplayName("Complete an order end to end")
    void completeOrder() {
        checkout.fillInformation(TestConfig.FIRST_NAME, TestConfig.LAST_NAME, TestConfig.POSTAL_CODE)
                .clickContinue();

        assertEquals("Item total: $29.99", checkout.getSummarySubtotal());
        assertEquals("Tax: $2.40", checkout.getSummaryTax());
        assertEquals("Total: $32.39", checkout.getSummaryTotal());

        checkout.finish();

        assertTrue(checkout.isOrderComplete());
        assertEquals("Thank you for your order!", checkout.getConfirmationMessage());
    }

    @Test
    @DisplayName("First name is required")
    void firstNameRequired() {
        checkout.fillInformation("", TestConfig.LAST_NAME, TestConfig.POSTAL_CODE)
                .clickContinue();

        assertTrue(checkout.getErrorMessage().contains("First Name is required"));
    }

    @Test
    @DisplayName("Last name is required")
    void lastNameRequired() {
        checkout.fillInformation(TestConfig.FIRST_NAME, "", TestConfig.POSTAL_CODE)
                .clickContinue();

        assertTrue(checkout.getErrorMessage().contains("Last Name is required"));
    }

    @Test
    @DisplayName("Postal code is required")
    void postalCodeRequired() {
        checkout.fillInformation(TestConfig.FIRST_NAME, TestConfig.LAST_NAME, "")
                .clickContinue();

        assertTrue(checkout.getErrorMessage().contains("Postal Code is required"));
    }

    @Test
    @DisplayName("Cancel returns to the cart")
    void cancelReturnsToCart() {
        CartPage cart = checkout.cancel();

        assertEquals("Your Cart", cart.getTitle());
    }
}
