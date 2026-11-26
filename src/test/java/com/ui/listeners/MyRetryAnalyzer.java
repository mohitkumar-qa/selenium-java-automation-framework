package com.ui.listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.constants.Env;
import com.utilities.JSONUtility;

public class MyRetryAnalyzer implements IRetryAnalyzer {

//	private static final int MAX_NUMBER_OF_ATTEMPT = Integer.parseInt(PropertiesUtil.readProperty(Env.DAV, "MAX_NUMBER_OF_ATTEMPT"));
	
	private static final int MAX_NUMBER_OF_ATTEMPT = JSONUtility.jsonReader(Env.DEV).getMAX_NUMBER_OF_ATTEMPT();
	private static int current = 1;

	@Override
	public boolean retry(ITestResult result) {
		if (current <= MAX_NUMBER_OF_ATTEMPT) {
			current++;
			return true;
		}

		return false;
	}

}
