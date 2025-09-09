package com.capstone.bank.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransactionsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public TransactionsPage(WebDriver driver, int timeoutSec) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutSec));
    }

    // Open first account from the accounts table
    public void openFirstAccount() {
        WebElement firstAccount = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("table[id*='account'] a")  // flexible selector
            )
        );
        firstAccount.click();
    }

    // Verify that transactions table is visible
    public boolean isTransactionTableVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("transactionTable")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
