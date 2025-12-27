package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.LoginPage;
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

public class TC02_LoginTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.demoblaze.com");
    }

    @Test
    void loginTest() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login("userppl123", "password123");
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
