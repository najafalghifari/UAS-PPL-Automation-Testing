package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.ProductPage;
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

public class TC03_ProductNavigationTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.demoblaze.com");
    }

    @Test
    void productNavigationTest() throws InterruptedException {
        ProductPage product = new ProductPage(driver);
        product.selectProduct("Samsung galaxy s6");
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
