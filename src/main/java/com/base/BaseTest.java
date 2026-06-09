package com.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.driver.BrowserFactory;
import com.driver.DriverFactory;

public class BaseTest {
	
	@BeforeSuite (alwaysRun = true)
	public void setUp() {
		
		WebDriver driver = BrowserFactory.createBrowserInstance("chrome");
		System.out.println(driver);
		DriverFactory.getInstance().setDriver(driver);
		DriverFactory.getInstance().getDriver().manage().window().maximize();
		DriverFactory.getInstance().getDriver().get("https://www.amazon.in/ref=nav_logo");
		System.out.println(DriverFactory.getInstance().getDriver());
		
		
	}
	
	/*
	 * @AfterSuite public void tearDown() {
	 * DriverFactory.getInstance().getDriver().quit(); }
	 */
}
