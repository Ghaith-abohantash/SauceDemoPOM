package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;
import org.openqa.selenium.WebElement;

public class ProductsPage {
    private WebDriver driver;

    private By productName = By.className("inventory_item_name");
    private By addToCartButton = By.cssSelector("button.btn_inventory");
    private By cartIcon = By.id("shopping_cart_container");
    private By searchField = By.cssSelector("input[placeholder='Search']");

    public ProductsPage(WebDriver driver) { this.driver = driver; }

    public List<WebElement> getAllProducts() { return driver.findElements(productName); }
    public String getFirstProductName() { return getAllProducts().get(0).getText(); }
    public void addFirstProductToCart() { driver.findElements(addToCartButton).get(0).click(); }
    public void goToCart() { driver.findElement(cartIcon).click(); }

    // Optional: search method
    public void searchProduct(String keyword) { driver.findElement(searchField).sendKeys(keyword); }
}