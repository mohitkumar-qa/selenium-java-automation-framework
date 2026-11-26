package com.ui.pojo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.utilities.CSVReaderUtility;
import com.utilities.ExcelReaderUtility;

public class LoginDataProvider {

	
	@DataProvider(name="LoginTestDataProvider")
	public Iterator<Object[]> loginDataProvider() throws IOException {
		
		Gson gson = new Gson();
		File testDataFile = new File(System.getProperty("user.dir") + "\\test-data\\loginData.json");
		
		List<Object[]> dataToReturn = new ArrayList<Object[]>();
		
		try(FileReader fileReader = new FileReader(testDataFile)) 
			{
				TestData data =gson.fromJson(fileReader,TestData.class );
				for(User user : data.getData()) {
					dataToReturn.add(new Object[] {user});
					}
			}
				
		return dataToReturn.iterator(); 
	}
	
	
	@DataProvider(name="LoginTestCSVDataProvider")
	public Iterator<User> loginCSVDataProvider(){
		return CSVReaderUtility.readCSVFile("\\test-data\\loginData.csv");
	}
	
	@DataProvider(name="LoginTestExcelDataProvider")
	public Iterator<User> loginExcelDataProvider(){
		return ExcelReaderUtility.readExcelFIle("\\test-data\\LoginData.xlsx");
	}
}
