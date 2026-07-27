package DataDriven;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel File -> workbook -> sheets -> Rows -> Cells
public class ReadData {

	public static void main(String[] args) throws IOException {
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\data.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");//XSSFSheet sheet = workbook.getSheetAt(0) it take sheet from no.
		int totalRows = sheet.getLastRowNum();
		int totalCells = sheet.getRow(1).getLastCellNum();
		System.out.println("number of rows:"+totalRows);// start from 0
		System.out.println("number of column:"+totalCells);// start from 1
		
		for(int r=0;r<=totalRows;r++) {
			XSSFRow currentRow = sheet.getRow(r);
			for(int c=0;c<totalCells;c++) {
				XSSFCell cell = currentRow.getCell(c);
				System.out.print(cell.toString()+"\t");
				
			}
			System.out.println();
		}
		workbook.close();
		file.close();
		
	}
}
