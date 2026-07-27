package DataDriven;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataExcel {
public static void main(String args[]) throws IOException {
	FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile.xlsx");
	XSSFWorkbook workbook = new XSSFWorkbook();
	XSSFSheet sheet = workbook.createSheet("DynamicData");
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter how many rows?");
	int noOfRows = sc.nextInt();
	System.out.println("Enter how many cells?");
	int noOfcells = sc.nextInt();
	
	for(int r=0;r<=noOfRows;r++) {
		XSSFRow currentRow=sheet.createRow(r);
		for(int c=0;c<noOfcells;c++) {
			XSSFCell cell=currentRow.createCell(c);
			cell.setCellValue(sc.next());
		}
	}
	workbook.write(file);
	file.close();
	System.out.println("file is created....");
	
	
//	XSSFRow row1 = sheet.createRow(0);
//	    row1.createCell(0).setCellValue("java");
//	    row1.createCell(1).setCellValue("automation");
//	    row1.createCell(3).setCellValue("selenium");
//	    
//	XSSFRow row2 = sheet.createRow(0);
//	    row2.createCell(0).setCellValue("constructor");
//	    row2.createCell(1).setCellValue("playwrite");
//	    row2.createCell(3).setCellValue("webdriver");
//	    
//	XSSFRow row3 = sheet.createRow(0);
//	    row3.createCell(0).setCellValue("interface");
//	    row3.createCell(1).setCellValue("cypress");
//	    row3.createCell(3).setCellValue("xpath");
}
}
