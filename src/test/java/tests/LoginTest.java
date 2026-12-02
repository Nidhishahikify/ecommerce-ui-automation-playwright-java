package tests;

import base.BaseTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.ProductPage;
import utils.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

class LoginTest extends BaseTest {

    @Test
    @DisplayName("Valid user can log in")
    void validLogin() {
        new LoginPage(page).navigate()
                .login(TestConfig.VALID_USER, TestConfig.PASSWORD);

        assertTrue(new ProductPage(page).isLoaded(), "Products page should be displayed");
        assertTrue(page.url().contains("inventory"));
    }

    @Test
    @DisplayName("Wrong password shows an error")
    void invalidPassword() {
        LoginPage login = new LoginPage(page).navigate();
        login.login(TestConfig.VALID_USER, "wrong_password");

        assertTrue(login.isErrorVisible());
        assertTrue(login.getErrorMessage().contains("do not match"));
    }

    @Test
    @DisplayName("Locked out user cannot log in")
    void lockedOutUser() {
        LoginPage login = new LoginPage(page).navigate();
        login.login(TestConfig.LOCKED_USER, TestConfig.PASSWORD);

        assertTrue(login.getErrorMessage().contains("locked out"));
    }

    @Test
    @DisplayName("Empty credentials show username required")
    void emptyCredentials() {
        LoginPage login = new LoginPage(page).navigate();
        login.login("", "");

        assertTrue(login.getErrorMessage().contains("Username is required"));
    }
}
