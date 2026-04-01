package com.saucedemo.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.BaseClass;

public class LoginTests extends BaseClass {

    private LoginPage loginPage;

    @BeforeMethod
    public void setupTest() {
        setup();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @Test
    public void invalidLoginTest() {
        loginPage.login("ghaith", "123456");
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service");
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown();
    }
}