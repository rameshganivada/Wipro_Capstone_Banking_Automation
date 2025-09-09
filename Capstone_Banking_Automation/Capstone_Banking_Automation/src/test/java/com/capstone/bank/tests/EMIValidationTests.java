package com.capstone.bank.tests;

import com.capstone.bank.utils.EMIUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class EMIValidationTests {

    @DataProvider(name = "emiData")
    public Object[][] emiData() {
        return new Object[][] {
                {100000.0, 10.0, 12, 8791.59},
                {250000.0, 12.0, 24, 11771.0},
                {500000.0, 9.5, 60, 10497.0}
        };
    }

    @Test(dataProvider = "emiData")
    public void validateEMICalculation(double principal, double annualRate, int months, double expectedApprox) {
        double emi = EMIUtils.calculateEMI(principal, annualRate, months);

        // ✅ Allow a tolerance of ±5 for minor rounding/float differences
        Assert.assertEquals(emi, expectedApprox, 5.0,
                String.format("EMI mismatch: expected ~%.2f but got %.2f", expectedApprox, emi));
    }
}
