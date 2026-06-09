package com.tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.pages.LaptopPage;

public class LaptopPageTest {
	
	LaptopPage lp;
	
	@BeforeClass
	public void LaptopPageSetup() {
		lp = new LaptopPage();
	}
	
	@Test(priority = 1)
	public void clickOnDellLaptop() {
		lp.navigateToDellLink();
	}
	
	@Test(priority = 2)
	public void setPriceRange() {
		lp.clickDellCheckbox();
		lp.setMinimumRange();
		lp.setMaximumRange();
	
	}
	
	@Test(priority = 3)
	public void searchSpecificProduct() {
		lp.searchText();
	
	}

}
