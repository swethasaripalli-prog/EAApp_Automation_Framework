package com.eaapp.utilities;
import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
public class ExcelReader {
	 public static String getCellData(String sheetName, int row, int col) {
	        try {
	            FileInputStream fis = new FileInputStream("src/test/resources/ExcelFiles/LoginData.xlsx");
	            Workbook wb = WorkbookFactory.create(fis);
	            Sheet sheet = wb.getSheet(sheetName);
	            return sheet.getRow(row).getCell(col).getStringCellValue();
	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    }

	 public static List<Object[]> getLoginData() {

	        List<Object[]> data = new ArrayList<>();

	        try {
	            FileInputStream fis = new FileInputStream("src/test/resources/ExcelFiles/LoginData.xlsx");
	            Workbook wb = WorkbookFactory.create(fis);
	            Sheet sheet = wb.getSheet("Login");

	            int rowCount = sheet.getLastRowNum();

	            for (int i = 1; i <= rowCount; i++) {
	                Row row = sheet.getRow(i);

	                String username = row.getCell(0).getStringCellValue();
	                String password = row.getCell(1).getStringCellValue();

	                data.add(new Object[]{username, password});
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return data;
	    }

}
