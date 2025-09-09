package com.capstone.bank.tests;

import com.capstone.bank.pages.DashboardPage;
import com.capstone.bank.pages.LoginPage;
import com.capstone.bank.pages.TransactionsPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.capstone.bank.listeners.ExtentListener;

@Listeners(ExtentListener.class)
public class TransactionHistoryTests extends BaseTest {

    @Test
    public void verifyTransactionHistoryVisible() {
        // Login first
        LoginPage login = new LoginPage(BaseTestContext.getDriver(), 10);
        login.open(BaseTestContext.getConfig().getProperty("baseUrl"));
        login.login("john", "demo"); // default demo credentials

        // Go to Accounts Overview
        DashboardPage dashboard = new DashboardPage(BaseTestContext.getDriver(), 10);
        dashboard.goToAccountsOverview();

        // Open first account and check transactions
        TransactionsPage transactionsPage = new TransactionsPage(BaseTestContext.getDriver(), 10);
        transactionsPage.openFirstAccount();

        boolean visible = transactionsPage.isTransactionTableVisible();
        Assert.assertTrue(visible, "Transaction history table should be visible after opening account.");
    }
}
