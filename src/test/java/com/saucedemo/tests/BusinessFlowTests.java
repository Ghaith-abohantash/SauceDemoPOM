package com.saucedemo.tests;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.utils.BaseClass;

import org.openqa.selenium.By;

public class BusinessFlowTests extends BaseClass {

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setupTest() {
        setup();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        loginPage.login("standard_user", "secret_sauce");
    }

    @Test
    public void addProductAndCheckout() {
        productsPage.addFirstProductToCart();
        productsPage.goToCart();
        cartPage.clickCheckout();
        checkoutPage.enterCheckoutInformation("John", "Doe", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }

    @Test
    public void verifyFirstProductName() {
        String firstProduct = productsPage.getFirstProductName();
        Assert.assertTrue(firstProduct.contains("Sauce Labs"));
    }

    @Test
    public void removeProductFromCartTest() {
        productsPage.addFirstProductToCart();
        productsPage.goToCart();
        cartPage.removeAllProducts();
        Assert.assertTrue(driver.findElements(By.cssSelector("div.cart_item")).isEmpty());
    }

    @Test
    public void addTwoProductsAndCheckCartCount() {
        driver.findElements(By.cssSelector("button.btn_inventory")).get(0).click();
        driver.findElements(By.cssSelector("button.btn_inventory")).get(1).click();
        productsPage.goToCart();
        int cartItems = driver.findElements(By.cssSelector("div.cart_item")).size();
        Assert.assertEquals(cartItems, 2);
    }

    @Test
    public void checkoutEmptyCartTest() {
        productsPage.goToCart();
        cartPage.removeAllProducts();
        cartPage.clickCheckout();
        Assert.assertTrue(driver.findElements(By.cssSelector("div.cart_item")).isEmpty());
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown();
    }
}