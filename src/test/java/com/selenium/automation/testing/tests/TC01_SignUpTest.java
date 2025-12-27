package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.SignUpPage;   // ✅ WAJIB
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;

public class TC01_SignUpTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.demoblaze.com");
    }

    @Test
    void signUpTest() {
        SignUpPage signUp = new SignUpPage(driver);
        signUp.signUp("userppl123", "password123");
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
