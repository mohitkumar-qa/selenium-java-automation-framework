package com.ui.pages;

import static com.constants.Env.QA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.constants.Browser;
import com.utilities.BrowserUtility;
import com.utilities.JSONUtility;

public final class Homepage extends BrowserUtility {
	
	private static final By SING_IN_LINK_LOCATOR  = By.xpath("//a[contains(text(),'Sign in')]");
	
	public Homepage(Browser chrome) {
		super(chrome); //To call the parents class constructer from the child constructor
		//goToWebsite(PropertiesUtil.readProperty(QA, "URl"));
		goToWebsite(JSONUtility.jsonReader(QA).getUrl());
	}

	
	
	public Homepage(String browserName) {
		super(browserName);
		goToWebsite(JSONUtility.jsonReader(QA).getUrl());
	}
	public Homepage(WebDriver driver) {
		super(driver); // calls the BrowserUtility constructor (threadLocal)
		goToWebsite(JSONUtility.jsonReader(QA).getUrl());
	}

	
	public Homepage(Browser browserName, boolean isHeadless) {
		super(browserName, isHeadless);
		goToWebsite(JSONUtility.jsonReader(QA).getUrl());
	}


	
	
	public LoginPage goToLogInPage() {
		//Page Functions --> 
		clickOn(SING_IN_LINK_LOCATOR);
		LoginPage loginPage = new LoginPage(getDriver());
		return loginPage;
	}

	public void closeBrowser() {
		closeCurrentwindow();
	}

}


