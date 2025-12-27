package com.selenium.automation.testing.pages;

import org.openqa.selenium.*;

public class HomePage {

    WebDriver driver;

    By logoutBtn = By.id("logout2");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openFirstProduct() {
        driver.findElement(By.cssSelector(".hrefch")).click();
    }

    public void logout() {
        driver.findElement(logoutBtn).click();
    }
}
