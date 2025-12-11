package datadrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WrittingTheDataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src\\main\\resources\\E35.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sample2");
		Row r = sh.getRow(0);
		Cell cell = r.createCell(2);
		cell.setCellValue("SesstionID");
		
		Cell c = sh.getRow(1).createCell(2);
		c.setCellValue("123");
		FileOutputStream fos = new FileOutputStream("./src\\main\\resources\\E35.xlsx");
		wb.write(fos);
		wb.close();
		

	}

	

}
