package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.utilities.BrowserUtility;

public class LoginPage extends BrowserUtility {

	private static final By REGISTERED_EMAIL_LOCATOR = By.id("email");
	private static final By REGISTERED_PASSWORD_LOCATOR = By.id("passwd");
	private static final By SUBMIT_BUTTON_LOCATOR = By.id("SubmitLogin");

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	public MyAccountPage loginWithCredentials(String email, String password) {
		enterText(REGISTERED_EMAIL_LOCATOR, email);
		enterText(REGISTERED_PASSWORD_LOCATOR, password);
		clickOn(SUBMIT_BUTTON_LOCATOR);
		MyAccountPage myAccountPage = new MyAccountPage(getDriver());
		return myAccountPage;
	}

}
