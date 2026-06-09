package com.javascript;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.driver.DriverFactory;

public class JavaScriptActions {
	
	
	public static void scrollHorizontalMinimum(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getInstance().getDriver();

		js.executeScript(
		    "arguments[0].value = arguments[1];" +
		    "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
		    "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
		    element,
		    5
		);

	}
	
	public static void scrollHorizontalMaximum(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getInstance().getDriver();

		js.executeScript(
		    "arguments[0].value = arguments[1];" +
		    "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
		    "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
		    element,
		    115
		);

	}

}
