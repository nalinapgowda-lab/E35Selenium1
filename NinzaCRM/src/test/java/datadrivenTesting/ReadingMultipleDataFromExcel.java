package datadrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMultipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("./src\\main\\resources\\E35.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sample2");
		int lastRowCount = sh.getLastRowNum();
		for(int i=1;i<=lastRowCount;i++)
		{
			String name = sh.getRow(i).getCell(0).getStringCellValue();
			//System.out.println(name);
			String value1 = sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("Name is : "+name +" = "+value1);
			
		}
	}

}
