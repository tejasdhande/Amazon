package com.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BasePage;
import com.driver.DriverFactory;
import com.javascript.JavaScriptActions;

public class LaptopPage extends BasePage {
	
	@FindBy(xpath = "//span[normalize-space()='Laptops & Accessories']")
	private WebElement LaptopsAndAccesssories;
	
	@FindBy(xpath = "//a[text()='Dell']")
	private WebElement Dell;
	
	@FindBy(xpath = "//span[text()='Dell']/ancestor::a")
	private WebElement DellCheckbox;
	
	@FindBy(id = "p_36/range-slider_slider-item_lower-bound-slider")
	private WebElement RangeMinimun;
	
	@FindBy(id = "p_36/range-slider_slider-item_upper-bound-slider")
	private WebElement Rangemaximum;
	
	@FindBy(id = "twotabsearchtextbox")
	private WebElement SearchBar;
	
	@FindBy(id = "nav-search-submit-button")
	private WebElement SearchButton;
	
	
	public LaptopPage() {
		PageFactory.initElements(DriverFactory.getInstance().getDriver(), this);
	}
	
	public void navigateToDellLink() {
		 super.mouseHover(LaptopsAndAccesssories);
		 super.click(Dell);
	}
	
	public void clickDellCheckbox() {
		super.click(DellCheckbox);
	}
	
	public void setMinimumRange() {
		JavaScriptActions.scrollHorizontalMinimum(RangeMinimun);
	}
	
	public void setMaximumRange() {
		JavaScriptActions.scrollHorizontalMaximum(Rangemaximum);
	}
	
	public void searchText() {
		super.sendKeys(SearchBar, "Gaming Laptop");
		super.click(SearchButton);
	}

}
