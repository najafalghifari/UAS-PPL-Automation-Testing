package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.CartPage;
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

public class TC05_CartManagementTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        DriverManager.openUrl("https://www.demoblaze.com/cart.html");
    }

    @Test
    void deleteProductFromCartTest() throws InterruptedException {
        CartPage cart = new CartPage(driver);
        cart.deleteItem();
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
