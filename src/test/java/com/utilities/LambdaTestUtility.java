package com.utilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LambdaTestUtility {

	public static final String hubURL = "https://hub.lambdatest.com/wd/hub";

	public static WebDriver intializeLambdaTestSession(String browser, String testName) {

	//	DesiredCapabilities capabilities = new DesiredCapabilities();
		MutableCapabilities options = getBrowserOptions(browser);
		
		options.setCapability("browserName", browser);
		options.setCapability("browserVersion", "latest");
		
		Map<String, Object> ltOptions = new HashMap<>();
		
		ltOptions.put("user", "mohit956");
		ltOptions.put("accessKey", "LT_oG6CPt6KTBdnMUbBlmBtL8GnyumvEBTMUcazjnZ2XvdCHGH");
		ltOptions.put("build", "Selenium 4");
		ltOptions.put("name", testName);
		ltOptions.put("platformName", "Windows 10");
		ltOptions.put("seCdp", true);
		ltOptions.put("selenium_version", "latest");
		
		options.setCapability("LT:Options", ltOptions);

		

		try {
		return new RemoteWebDriver(
				new URL(hubURL), options);
			
		} catch (MalformedURLException e) {
			throw new RuntimeException("Unable to intialize Lambda Session", e);
		}
	}

	private static MutableCapabilities getBrowserOptions(String browser) {

	    switch (browser.toLowerCase()) {

	        case "chrome":
	            return new ChromeOptions();

	        case "firefox":
	            return new FirefoxOptions();

	        case "edge":
	            return new EdgeOptions();

	        default:
	            throw new IllegalArgumentException(
	                    "Unsupported browser: " + browser);
	    }
	}
	
	}
