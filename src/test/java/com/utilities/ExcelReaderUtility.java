package com.utilities;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.ui.pojo.User;

public class ExcelReaderUtility {

	public static Iterator<User> readExcelFIle(String fileName) {

		File xssfFile = new File(System.getProperty("user.dir") + fileName);
		// FileReader fileReader = new FileReader(xssfFile);
		XSSFWorkbook xssfWorkbook = null;
		List<User> userList = null;
		XSSFSheet xssfsheet;
		Iterator<Row> rowIterator;
		try {
			xssfWorkbook = new XSSFWorkbook(xssfFile);
			userList = new ArrayList<User>();
			xssfsheet = xssfWorkbook.getSheet("LoginTestData");
			rowIterator = xssfsheet.iterator();
			rowIterator.next();
			Cell emailAddressCell;
			Cell passwordCell;
			User user;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				emailAddressCell = row.getCell(0);
				passwordCell = row.getCell(1);
				user = new User(emailAddressCell.toString(), passwordCell.toString());
				userList.add(user);
			}
			xssfWorkbook.close();
		} catch (InvalidFormatException | IOException e) {
				e.printStackTrace();
		}

		return userList.iterator();
	}
}
