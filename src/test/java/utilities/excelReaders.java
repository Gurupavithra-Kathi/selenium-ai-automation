package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class excelReaders  {
//Workbook workbook;
	@Test
	public void test() throws IOException {
String excelfilePath="C:\\selenium\\selenium-ui-testing\\src\\test\\resources\\loginData.xlsx";
FileInputStream file=new FileInputStream(excelfilePath);
	XSSFWorkbook workbook=new XSSFWorkbook(file);
	XSSFSheet sheet=workbook.getSheet("Sheet1");
	int rows=sheet.getLastRowNum();
	int cols=sheet.getRow(0).getLastCellNum();
	for(int i=0;i<rows;i++) {
		System.out.println(i+" set of Data");
		for(int j=0;j<cols;j++) {
			System.out.println(sheet.getRow(i).getCell(j));
		}
		
	}
	}}
