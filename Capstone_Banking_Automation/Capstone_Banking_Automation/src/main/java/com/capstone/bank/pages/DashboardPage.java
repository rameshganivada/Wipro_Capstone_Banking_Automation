package com.capstone.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private By accountsOverviewLink = By.linkText("Accounts Overview");
    private By transferFundsLink = By.linkText("Transfer Funds");
    private By requestLoanLink = By.linkText("Request Loan");
    private By logOutLink = By.linkText("Log Out");

    public DashboardPage(WebDriver driver, int wait) {
        super(driver, wait);
    }

    public void logout() { driver.findElement(logOutLink).click(); }
    public void goToAccountsOverview() { driver.findElement(accountsOverviewLink).click(); }
    public void goToTransferFunds() { driver.findElement(transferFundsLink).click(); }
    public void goToRequestLoan() { driver.findElement(requestLoanLink).click(); }
}
