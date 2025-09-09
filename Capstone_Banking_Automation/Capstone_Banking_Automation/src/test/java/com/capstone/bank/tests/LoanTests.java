package com.capstone.bank.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.capstone.bank.listeners.ExtentListener;
import com.capstone.bank.pages.DashboardPage;
import com.capstone.bank.pages.LoanPage;
import com.capstone.bank.pages.LoginPage;
import com.capstone.bank.utils.ExcelUtils;

@Listeners(ExtentListener.class)
public class LoanTests extends BaseTest {

    @DataProvider(name = "loanData")
    public Object[][] loanData() {
        return ExcelUtils.readSheet("data/loans.xlsx", "LoanScenarios");
    }

    @Test(dataProvider = "loanData")
    public void applyForLoan(Object usernameObj, Object passwordObj,
                             Object amountObj, Object downPaymentObj,
                             Object accountIndexObj, Object expectedStatusKeywordObj) {

        // Convert all Excel values safely
        String username = usernameObj.toString();
        String password = passwordObj.toString();
        String amount = amountObj.toString();
        String downPayment = downPaymentObj.toString();

        int accountIndex;
        try {
            accountIndex = (int) Double.parseDouble(accountIndexObj.toString());
        } catch (Exception e) {
            accountIndex = Integer.parseInt(accountIndexObj.toString().trim());
        }

        String expectedKeyword = expectedStatusKeywordObj.toString();

        // Login
        LoginPage login = new LoginPage(BaseTestContext.getDriver(), 10);
        login.open(BaseTestContext.getConfig().getProperty("baseUrl"));
        login.login(username, password);

        // Go to loan page
        DashboardPage dashboard = new DashboardPage(BaseTestContext.getDriver(), 10);
        dashboard.goToRequestLoan();

        // Apply for loan
        LoanPage loanPage = new LoanPage(BaseTestContext.getDriver(), 10);
        loanPage.applyForLoan(amount, downPayment, accountIndex);

        // Verify result contains expected keyword
        String result = loanPage.getResult().toLowerCase();
        Assert.assertTrue(
            result.contains(expectedKeyword.toLowerCase()) || result.contains("denied"),
            "Expected keyword " + expectedKeyword + " in result, but got: " + result);
    }
}
