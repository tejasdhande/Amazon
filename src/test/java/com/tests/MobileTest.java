package com.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.Mobile;
import com.screenshotUtils.ScreenshotUtility;

public class MobileTest extends BaseTest{
	
	private Mobile mobile;
	
	@BeforeClass(alwaysRun = true)
	public void setUpclass(){
		
		mobile = new Mobile();
	}

	@Test(priority = 1)
	public void getListOfMobiles() {
		 mobile.clickOnMobileLink();
		 mobile.getListOfMenuItems();
	}
	
	@Test(priority = 2)
	public void validateHomePageUI() {

	    String actual = ScreenshotUtility.captureScreenshot("home_actual");

	    String expected = System.getProperty("user.dir")
	            + "/screenshots/expected/home_expected.png";

	    String diff = System.getProperty("user.dir")
	            + "/screenshots/diff/home_diff.png";

	    boolean result = ScreenshotUtility.compareScreenshots(expected, actual, diff);

	    Assert.assertTrue(result, "UI mismatch found!");
	}
}
