package com.capstone.bank.tests;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.capstone.bank.pages.TransferFundsPage;

public class FundTransferTests extends BaseTest {

    private WebDriver driver;
    private TransferFundsPage transferFundsPage;

    @BeforeClass
    public void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("http://parabank.parasoft.com/parabank/transfer.htm"); 
    	
        driver.findElement(By.name("username")).sendKeys("john");
        driver.findElement(By.name("password")).sendKeys("demo");
        driver.findElement(By.cssSelector("input[value='Log In']")).click();

        // Navigate to transfer funds page
        driver.findElement(By.linkText("Transfer Funds")).click();
        transferFundsPage = new TransferFundsPage(driver, 10);
    }

    @Test
    public void transferFundsBetweenAccounts() {
    	
        transferFundsPage.transferBetweenDifferentAccounts("50");
        String confirmation = transferFundsPage.getConfirmationMessage();

        
        assertTrue(confirmation.contains("Transfer Complete"), "Heading missing");
       // assertTrue(confirmation.contains("has been transferred"), "Transfer details missing");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
