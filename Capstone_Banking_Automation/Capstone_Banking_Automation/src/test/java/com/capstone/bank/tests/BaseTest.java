package com.capstone.bank.tests;

import com.capstone.bank.utils.ConfigReader;
import com.capstone.bank.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import java.util.Properties;

public abstract class BaseTest {
	protected WebDriver driver;
	protected Properties config;

	@Parameters({ "browser", "headless" })
	@BeforeMethod(alwaysRun = true)
	public void setUp(@Optional("firefox") String browser, @Optional("false") String headlessFlag) {
		config = ConfigReader.load("src/test/resources/config.properties");
		boolean headless = Boolean
				.parseBoolean(headlessFlag.equalsIgnoreCase("true") ? "true" : config.getProperty("headless", "false"));
		driver = DriverFactory.createDriver(System.getProperty("browser", browser), headless);
		driver.manage().window().maximize();
		BaseTestContext.setDriver(driver);
		BaseTestContext.setConfig(config);
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}
}
