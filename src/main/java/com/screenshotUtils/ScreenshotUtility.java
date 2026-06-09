package com.screenshotUtils;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.driver.DriverFactory;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

public class ScreenshotUtility {

	// 🔥 Get driver from your DriverFactory (IMPORTANT)
	private static WebDriver getDriver() {
		return DriverFactory.getInstance().getDriver();
	}

	// 📸 Normal screenshot
	public static String captureScreenshot(String name) {

		try {
			File src = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);

			String path = System.getProperty("user.dir") + "/screenshots/actual/" + name + ".png";

			File dest = new File(path);
			FileUtils.copyFile(src, dest);

			return path;

		} catch (Exception e) {
			throw new RuntimeException("Screenshot failed", e);
		}
	}

	// 📸 Full page screenshot
	public static String captureFullPage(String name) {

		try {
			Screenshot screenshot = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000))
					.takeScreenshot(getDriver());

			String path = System.getProperty("user.dir") + "/screenshots/actual/" + name + ".png";

			ImageIO.write(screenshot.getImage(), "PNG", new File(path));

			return path;

		} catch (Exception e) {
			throw new RuntimeException("Full page screenshot failed", e);
		}
	}

	// 🔍 Compare images
	public static boolean compareScreenshots(String expectedPath, String actualPath, String diffPath) {
		try {
			BufferedImage expected = ImageIO.read(new File(expectedPath));
			BufferedImage actual = ImageIO.read(new File(actualPath));

			ImageDiff diff = new ImageDiffer().makeDiff(expected, actual);

			if (diff.hasDiff()) {
				ImageIO.write(diff.getMarkedImage(), "PNG", new File(diffPath));
				return false;
			}

			return true;

		} catch (Exception e) {
			throw new RuntimeException("Image comparison failed", e);
		}
	}
}
