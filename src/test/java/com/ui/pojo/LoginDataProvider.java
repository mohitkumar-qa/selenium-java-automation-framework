package com.ui.pojo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
	
		Path testDataPath = Paths.get(
				System.getProperty("user.dir"),
				"test-data",
				"loginData.json"
				);
		
		List<Object[]> dataToReturn = new ArrayList<>();
		
		try(var reader = Files.newBufferedReader(testDataPath,
													StandardCharsets.UTF_8)){
			TestData data =gson.fromJson(reader,TestData.class );
			
			if(data ==null || data.getData() ==null 
					|| data.getData().isEmpty()) {
					throw new IllegalStateException(
							"No login test data found in: "+testDataPath
					);
				}
				
				for(User user : data.getData()) {
					
					if(user ==null) {
						throw new IllegalStateException(
								"Null user found in login test data");
					}
					
					dataToReturn.add(new Object[] {user});
					}
			}
				
		return dataToReturn.iterator(); 
	}
	
	
	@DataProvider(name="LoginTestCSVDataProvider")
	public Iterator<User> loginCSVDataProvider(){
		return CSVReaderUtility.readCSVFile("/test-data/loginData.csv");
	}
	
	@DataProvider(name="LoginTestExcelDataProvider")
	public Iterator<User> loginExcelDataProvider(){
		return ExcelReaderUtility.readExcelFIle("/test-data/LoginData.xlsx");
	}
}
