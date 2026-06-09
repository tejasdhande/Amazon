package com.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BasePage;
import com.driver.DriverFactory;


public class Mobile extends BasePage {
	
	@FindBy(xpath = "//a[text()='Mobiles']")
	private WebElement MobileLink;
	
	@FindBy(xpath = "//div[@id=\"n-title\"]/following-sibling::ul/child::li")
	private List <WebElement> MenuItems;
	
	
	
	 public Mobile(){
		 
		PageFactory.initElements(DriverFactory.getInstance().getDriver(), this);
	}
	
	public void clickOnMobileLink() {
		super.click(MobileLink);
	}
	
	public void getListOfMenuItems() {
		for(int i = 0; i < MenuItems.size(); i++) {
			System.out.println(MenuItems.get(i).getText());
		}
		
		System.out.println("Count of total Item is : " + MenuItems.size());
				
	}
	
	
	
	
}

