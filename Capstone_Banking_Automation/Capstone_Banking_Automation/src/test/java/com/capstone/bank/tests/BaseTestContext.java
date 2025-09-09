package com.capstone.bank.tests;

import org.openqa.selenium.WebDriver;
import java.util.Properties;

public class BaseTestContext {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<Properties> config = new ThreadLocal<>();

    public static void setDriver(WebDriver d) { driver.set(d); }
    public static WebDriver getDriver() { return driver.get(); }

    public static void setConfig(Properties p) { config.set(p); }
    public static Properties getConfig() { return config.get(); }
}
