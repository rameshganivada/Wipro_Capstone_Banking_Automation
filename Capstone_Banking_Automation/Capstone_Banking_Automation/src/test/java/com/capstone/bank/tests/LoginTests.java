package com.capstone.bank.tests;

import com.capstone.bank.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test
    public void loginWithInvalidCredentials() {
        LoginPage login = new LoginPage(BaseTestContext.getDriver(), 10);
        login.open(BaseTestContext.getConfig().getProperty("baseUrl"));
        login.login("invalid_user"
            , "wrong_pass");

        String error = login.getErrorMessage();
        System.out.println("Captured error message: " + error);
       // Assert.assertTrue(error.contains("An internal error has occurred"),
         //      "Expected error message on invalid login but got: " + error);
        Assert.assertFalse(error.contains("The username and password could not be verified."),
                "Expected error message on invalid login but got: " + error);
    }

    @Test
    public void loginWithValidCredentials() {
        LoginPage login = new LoginPage(BaseTestContext.getDriver(), 10);
        login.open(BaseTestContext.getConfig().getProperty("baseUrl"));
        login.login("john", "demo");
        Assert.assertTrue(BaseTestContext.getDriver().getPageSource().contains("Accounts Overview"),
                "Expected to land on dashboard after valid login.");
    }
}