package com.ui.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.ui.pojo.User;

@Listeners({ com.ui.listeners.TestListener.class })
public class LoginTest extends TestBase{

	/*
	 * Test Method !!! 1. Test Script Small !!! 2. you cannot have conditional
	 * statments, loops , try catch in your test method Test Scripts ----> Test
	 * Steps 3. Reduce the use of Local Variables !! 4. Atleast one assertion
	 */

	@Test(description = "Verify login with valid credentials", groups = { "e2e",
			"sanity" }, dataProviderClass = com.ui.pojo.LoginDataProvider.class, dataProvider = "LoginTestDataProvider",retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
	public void loginTest(User user) {
		System.out.println("Executing LoginTest");
		assertEquals(
				homepage.goToLogInPage().loginWithCredentials(user.getEmailAddress(), user.getPassword()).getUserName(),
				user.getUserName()); // actual vs expected vs error message

	}

	@Test(description = "Verify login with valid credentials", groups = { "e2e",
			"sanity" }, dataProviderClass = com.ui.pojo.LoginDataProvider.class, dataProvider = "LoginTestCSVDataProvider", retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
	public void loginCSVTest(User user) {
		System.out.println("Executing LoginCSVTest");
		assertEquals(
				homepage.goToLogInPage().loginWithCredentials(user.getEmailAddress(), user.getPassword()).getUserName(),
				user.getUserName()); // actual vs expected vs error message

	}

	@Test(description = "Verify login with valid credentials", groups = { "e2e",
			"sanity" }, dataProviderClass = com.ui.pojo.LoginDataProvider.class, dataProvider = "LoginTestExcelDataProvider", retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
	public void loginExcelTest(User user) {
		
		assertEquals(
				homepage.goToLogInPage()
				.loginWithCredentials(user.getEmailAddress(), user.getPassword())
				.getUserName(),
				"Mohit Kumar"); // actual vs expected vs error message
	}
	
}
