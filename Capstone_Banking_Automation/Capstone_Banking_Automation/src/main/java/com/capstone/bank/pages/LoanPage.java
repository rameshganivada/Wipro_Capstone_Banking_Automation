package com.capstone.bank.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoanPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoanPage(WebDriver driver, int timeoutSec) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeoutSec));
    }

    /**
     * Apply for a loan by filling in the form and clicking "Apply Now".
     */
    public void applyForLoan(String amount, String downPayment, int accountIndex) {
        // Enter loan amount
        WebElement amountInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("amount"))
        );
        amountInput.clear();
        amountInput.sendKeys(amount);

        // Enter down payment
        WebElement downInput = driver.findElement(By.id("downPayment"));
        downInput.clear();
        downInput.sendKeys(downPayment);

        // Select account
        
        Select acc = new Select(driver.findElement(By.id("fromAccountId")));
        acc.selectByVisibleText("13344");
        /*Select fromAccount = new Select(driver.findElement(By.id("fromAccountId")));
        if (accountIndex < fromAccount.getOptions().size()) {
            fromAccount.selectByIndex(accountIndex);
        } else {
            fromAccount.selectByIndex(1); // fallback
        }*/

        // Submit loan request
        driver.findElement(By.cssSelector("input[value='Apply Now']")).click();
    }

    /**
     * Read the loan application result message.
     */
    public String getResult() {
        try {
            // First try element with id loanStatus
            WebElement status = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("loanStatus"))
            );
            return status.getText();
        } catch (TimeoutException e) {
            // Fallback: capture right panel text
            WebElement generic = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#rightPanel"))
            );
            return generic.getText();
        }
    }
}
