package com.capstone.bank.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class TransferFundsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By amountInput = By.id("amount");
    private By fromAccountDropdown = By.id("fromAccountId");
    private By toAccountDropdown = By.id("toAccountId");
    private By transferButton = By.cssSelector("input[value='Transfer']");
   

    public TransferFundsPage(WebDriver driver, int timeout) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(timeout));
    }

    //  Transfer between two different accounts
    
    public void transferBetweenDifferentAccounts(String amount) {
    	
        WebElement amountBox = wait.until(ExpectedConditions.visibilityOfElementLocated(amountInput));
        amountBox.clear();
        amountBox.sendKeys(amount);

        Select from = new Select(driver.findElement(fromAccountDropdown));
        Select to = new Select(driver.findElement(toAccountDropdown));

        int fromSize = from.getOptions().size();
        int toSize = to.getOptions().size();

        if (fromSize < 1 || toSize < 2) {
            throw new RuntimeException("⚠️ Not enough accounts available to transfer!");
        }

        // Select first account as "from" and second account as "to"
        from.selectByIndex(0);
        to.selectByIndex(1);

        driver.findElement(transferButton).click();
        
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }
    }

    
    public String getConfirmationMessage() {
    	By confirmationHeading = By.xpath("//h1[contains(text(),'Transfer Complete')]");
    	By confirmationDetails = By.xpath("//div[@id='rightPanel']");
    	
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationHeading));
        WebElement msg1 = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationDetails));
        
        return msg.getText() + " " + msg1.getText();
    }
}
