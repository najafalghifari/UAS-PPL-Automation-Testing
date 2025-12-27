package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.CartPage;
import com.selenium.automation.testing.pages.CheckoutPage;
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

public class TC06_CheckoutTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.demoblaze.com/cart.html");
    }

    @Test
    void checkoutProcessTest() throws InterruptedException {
        CartPage cart = new CartPage(driver);
        cart.clickPlaceOrder();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.checkout();
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
