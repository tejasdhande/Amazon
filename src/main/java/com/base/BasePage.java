package com.base;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.driver.DriverFactory;
import com.waits.ExplicitWaitActions;

public class BasePage {
	
	protected ExplicitWaitActions wait;
	
	protected BasePage() {
		wait = new ExplicitWaitActions();
	}
	
	public void click(WebElement element) {
		
		wait.waitForElementToBeClickable(element);
		element.click();
	}
	
	public void mouseHover(WebElement element) {
		Actions actions = new Actions (DriverFactory.getInstance().getDriver());
		wait.waitForElementToBeClickable(element);
		actions.moveToElement(element).build().perform();
	}
	
	public void DragAndDrop(WebElement source, WebElement dest) {
		Actions actions = new Actions (DriverFactory.getInstance().getDriver());
		wait.waitForElementToBeClickable(source);
		actions.dragAndDrop(source, dest);
		}
	
	public void sendKeys(WebElement element, String text) {
		wait.waitForElementToBeClickable(element);
		element.sendKeys(text);
	}
}
