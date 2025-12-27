package com.selenium.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectProduct(String productName) throws InterruptedException {
        driver.findElement(By.linkText(productName)).click();
        Thread.sleep(2000);
    }

    public void addToCart() throws InterruptedException {
        driver.findElement(By.linkText("Add to cart")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
    }
}
