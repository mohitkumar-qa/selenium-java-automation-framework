package com.ui.tests;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.constants.Browser;
import com.ui.pages.Homepage;
import com.utilities.BrowserUtility;
import com.utilities.LambdaTestUtility;
import com.utilities.LoggerUtility;

public class TestBase {

	protected Homepage homepage;
	Logger logger = LoggerUtility.getLogger(this.getClass());

	@Parameters({ "browser", "isLambdaTest", "isHeadless" })
	@BeforeMethod(description = "Load the Homepage of the Website")
	public void setup(@Optional("chrome") String browser, @Optional("false") boolean isLambdaTest,
			@Optional("true") boolean isHeadless, ITestResult result) {

		WebDriver lambdaDriver;
		if (isLambdaTest) {
			lambdaDriver = LambdaTestUtility.intializeLambdaTestSession(browser,
																		result.getMethod().getMethodName());
			homepage = new Homepage(lambdaDriver);
		} else {
			// Running the test in the local machine
			logger.info("HomePage Loading");
			homepage = new Homepage(Browser.valueOf(browser.toUpperCase()), isHeadless);
		}
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if (homepage != null) {
			homepage.quitBrowser();
		}
	}

	public BrowserUtility getInstance() {
		return homepage;

	}
}
