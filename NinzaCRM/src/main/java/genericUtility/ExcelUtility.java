package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException; 
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String toReadDataFromexcelFile(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("./src\\main\\resources\\NewE35.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetName);
		String value = sh.getRow(rowNum).getCell(cellNum).getStringCellValue();
		wb.close();
		return value;
	}
	public int togetLastRowNum(String sheetName) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("./src\\main\\resources\\E35.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		int rownum = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rownum;
	} 
	

}
