package com.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserFactory {
	
	public static WebDriver createBrowserInstance(String browserName) {
		
		WebDriver driver = null;
		
		if(browserName.equalsIgnoreCase("chrome")) {
			return driver = new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("edge")) {
			return driver = new EdgeDriver();
		}
		
		return driver;
	}

}
