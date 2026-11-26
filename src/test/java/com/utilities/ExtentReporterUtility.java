package com.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterUtility {

	public static ExtentReports extentReports;
	public static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	public static ThreadLocal<String> CurrentExtentTest = new ThreadLocal<>();

	public static void setupSparkReport(String reportName) {

		ExtentSparkReporter extentsparkReproter = new ExtentSparkReporter(
				System.getProperty("user.dir") + "//" + reportName);
		extentReports = new ExtentReports();
		extentReports.attachReporter(extentsparkReproter);
	}

	public static void createExtentTest(String testName) {
		ExtentTest test = extentReports.createTest(testName);
		extentTest.set(test);
		CurrentExtentTest.set(testName);
	}

	public static ExtentTest getTest() {
		return extentTest.get();
	}

	public static String getCurrentTestName() {
		return CurrentExtentTest.get();
	}	
	
	public static void flushReport() {
		extentReports.flush();
	}
}
