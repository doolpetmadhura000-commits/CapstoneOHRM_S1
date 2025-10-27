package com.Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	public static Object[][] getData(String filePath, String sheetName) {
		// TODO Auto-generated method stub
		Object[][] data = null;
		try 
			(FileInputStream fis = new FileInputStream(filePath);
			Workbook wb = new XSSFWorkbook(fis)){
				Sheet sheet = wb.getSheet(sheetName);
				int rows = sheet.getPhysicalNumberOfRows();
				int col = sheet.getRow(0).getPhysicalNumberOfCells();
				
			data = new  Object[rows][col];
			
			for(int i =0;i<rows;i++) {
				Row row = sheet.getRow(i);
				for(int j=0;j<col;j++) {
					data[i][j] = row.getCell(j).getStringCellValue();
				}
			}
				
		}catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return data;
	}

}
