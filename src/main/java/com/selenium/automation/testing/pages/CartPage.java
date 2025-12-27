package com.selenium.automation.testing.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    // locator
    By cartMenu = By.id("cartur");
    By deleteBtn = By.linkText("Delete");
    By placeOrderBtn = By.xpath("//button[text()='Place Order']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // 👉 DIPAKAI DI FULL FLOW & TEST CART
    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartMenu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(placeOrderBtn));
    }

    // 👉 DIPAKAI DI TC05_CartManagementTest
    public void deleteItem() {
        WebElement delete = wait.until(
                ExpectedConditions.elementToBeClickable(deleteBtn)
        );
        delete.click();
    }

    // 👉 DIPAKAI DI TC06_CheckoutTest
    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
    }
}
