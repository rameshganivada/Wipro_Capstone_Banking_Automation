package com.capstone.bank.utils;

public class EMIUtils {
    public static double calculateEMI(double principal, double annualRate, int months) {
        double r = annualRate / 12.0 / 100.0;
        if (r == 0) return principal / months;
        double pow = Math.pow(1 + r, months);
        return (principal * r * pow) / (pow - 1);
    }
}
