package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private By checkoutButton = By.id("checkout");
    private By removeButtons = By.cssSelector("button.cart_button");

    public CartPage(WebDriver driver) { this.driver = driver; }

    public void clickCheckout() { driver.findElement(checkoutButton).click(); }

    public void removeAllProducts() {
        List<WebElement> buttons = driver.findElements(removeButtons);
        for(WebElement btn : buttons) btn.click();
    }
}