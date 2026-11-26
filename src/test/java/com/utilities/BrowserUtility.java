package com.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import com.constants.Browser;

public abstract class BrowserUtility {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	// now to use driver you need touse set and get like driver.get or driver.set
	// No more driver = now use driver.set() or want to use driver method use
	// driver.get
	Logger logger = LoggerUtility.getLogger(this.getClass());

	public WebDriver getDriver() {
		return driver.get();
	}

	public BrowserUtility(WebDriver driver) {
		super();
		this.driver.set(driver);
		// Setting the value inside the ThreadLocal associated with the current thread
	}

	public BrowserUtility(String browserName) {
		logger.info("Launching Browser for " + browserName);

		if (browserName.equalsIgnoreCase("chrome")) {
			driver.set(new ChromeDriver());
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver.set((WebDriver) new EdgeDriver());
		} else {
			throw new IllegalArgumentException("Invalid browser name: " + browserName);
		}
	}

	public BrowserUtility(Browser browserName) {
		logger.info("Launching Browser for " + browserName);

		if (browserName == Browser.CHROME) {
			driver.set(new ChromeDriver());
		} else if (browserName == Browser.EDGE) {
			driver.set((WebDriver) new EdgeDriver());
		}
	}

	public BrowserUtility(Browser browserName, boolean isHeadless) {

		logger.info("Launching Browser for " + browserName);

		if (browserName == Browser.CHROME) {
			ChromeOptions options = new ChromeOptions();

			if (isHeadless) {
				options.addArguments("--headless=new");
				options.addArguments("--window-size=1920,1080");
			}
			driver.set(new ChromeDriver(options));

		} else if (browserName == Browser.EDGE) {
			EdgeOptions options = new EdgeOptions();

			if (isHeadless) {
				options.addArguments("--headless=new");
				options.addArguments("disable-gpu");
				options.addArguments("--window-size=1920,1080");
			}
			driver.set(new EdgeDriver(options));

		} else {
			throw new IllegalArgumentException("Unsupported browser :" + browserName);
		}
	}

	public void goToWebsite(String url) {
		logger.info("Launching the Website : " + url);
		driver.get().get(url);

	}

	public void maximizeWindow() {
		logger.info("Maximizing the browser window");
		driver.get().manage().window().maximize();
	}

	public void clickOn(By locator) {
		logger.info("Finding Element with the locator : " + locator);
		WebElement element = driver.get().findElement(locator);
		logger.info("Element found and clicking : " + locator);
		element.click();

	}

	public void enterText(By locator, String text) {
		logger.info("Finding Element with the locator : " + locator);
		WebElement element = driver.get().findElement(locator);
		logger.info("Element found and now enter text");
		element.sendKeys(text);

	}

	public String getVisibleText(By locator) {
		logger.info("Finding Element with the locator : " + locator);
		WebElement element = driver.get().findElement(locator);
		logger.info("Element found and now returning the visible text");
		return element.getText();

	}

	public String takeScreenShot(String name) {
		logger.info("Taking Screenshot : " + name);

		TakesScreenshot screenShots = (TakesScreenshot) driver.get();

		File screenshotData = screenShots.getScreenshotAs(OutputType.FILE);

		Date date = new Date();
		SimpleDateFormat format = new SimpleDateFormat("HH-mm-ss-SSS");
		String timeStamp = format.format(date);

		String path = System.getProperty("user.dir") + "//screenshot//" + name + " - " + timeStamp + ".png";

		File screenshotFile = new File(path);
		screenshotFile.getParentFile().mkdirs();
		try {
			FileUtils.copyFile(screenshotData, screenshotFile);
		} catch (IOException e) {
			logger.error("Screenshot saving failed", e);
			throw new RuntimeException("Unable to save Screenshot", e);

		}

		return path;
	}

	public void closeCurrentwindow() {
		driver.get().close();
	}

	public void quitBrowser() {
		WebDriver currenDriver = driver.get();

		try {
			if (currenDriver != null) {
				currenDriver.quit();
			}
		} finally {
			driver.remove();
		}
	}
}
