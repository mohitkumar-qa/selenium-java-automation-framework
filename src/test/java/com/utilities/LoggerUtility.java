  package com.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtility {

	private static Logger logger;

	private LoggerUtility() {
	}

	// we used Class as parameter so that we can pass the any class directly inside this method
	public static  Logger getLogger(Class<?> clazz) {
		Logger logger = null; 
		if(logger == null) {
		logger = LogManager.getLogger(clazz);
		}
		return logger;
	}
} 
