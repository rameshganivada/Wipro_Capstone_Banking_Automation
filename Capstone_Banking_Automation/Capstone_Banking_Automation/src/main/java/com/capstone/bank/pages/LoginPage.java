package com.capstone.bank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By username = By.name("username");
    private By password = By.name("password");
    private By loginBtn = By.cssSelector("input[value='Log In']");
    
    private By errorMsg = By.cssSelector("#rightPanel p.error");

    public LoginPage(WebDriver driver, int wait) {
        super(driver, wait);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public void login(String user, String pass) {
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMsg).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
}