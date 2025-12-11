package datadrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("./src\\main\\resources\\E35.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sample");
		Row r = sh.getRow(1);
		Cell c = r.getCell(1);
		String VALUE = c.getStringCellValue();
		System.out.println(VALUE);
		//double value1 = sh.getRow(1).getCell(2).getNumericCellValue();
		//Convert int to string use" ' " at the begging of the cell value then press enter
		String VALUE1 = sh.getRow(1).getCell(2).getStringCellValue();
		 System.out.println(VALUE1);

	}

}
