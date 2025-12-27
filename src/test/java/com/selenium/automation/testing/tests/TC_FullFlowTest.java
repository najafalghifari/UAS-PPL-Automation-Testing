package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.*;
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

import java.util.UUID;

public class TC_FullFlowTest {

    WebDriver driver;
    String username;
    String password = "password123";

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.demoblaze.com");   // ✅ langsung pakai driver

        username = "user_" + UUID.randomUUID().toString().substring(0, 6);
    }

    @Test
    void fullFlowFromSignupToLogout() throws InterruptedException {

        // 1️⃣ SIGN UP
        SignUpPage signUp = new SignUpPage(driver);
        signUp.signUp(username, password);

        Thread.sleep(2000);

        // 2️⃣ LOGIN
        LoginPage login = new LoginPage(driver);
        login.login(username, password);

        Thread.sleep(3000);

        // 3️⃣ PILIH PRODUK
        HomePage home = new HomePage(driver);
        home.openFirstProduct();

        Thread.sleep(2000);

        // 4️⃣ ADD TO CART
        ProductPage product = new ProductPage(driver);
        product.addToCart();

        Thread.sleep(2000);

        // 5️⃣ CART
        CartPage cart = new CartPage(driver);
        cart.openCart();

        Thread.sleep(2000);
        cart.clickPlaceOrder();

        // 6️⃣ CHECKOUT
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.checkout();

        Thread.sleep(3000);

        // 7️⃣ LOGOUT
        driver.get("https://www.demoblaze.com");
        home.logout();
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
