package com.selenium.automation.testing.tests;

import com.selenium.automation.testing.pages.LoginPage;
import com.selenium.automation.testing.utils.DriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TC07_LogoutTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.demoblaze.com"); // ✅ BUKAN openUrl
    }

    @Test
    void logoutTest() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login("userppl123", "password123");

        // Klik Logout
        driver.findElement(By.id("logout2")).click();
        Thread.sleep(2000);

        // Validasi logout berhasil → tombol Login muncul
        Assertions.assertTrue(
                driver.findElement(By.id("login2")).isDisplayed()
        );
    }

    @AfterEach
    void tearDown() {
        DriverManager.quitDriver();
    }
}
