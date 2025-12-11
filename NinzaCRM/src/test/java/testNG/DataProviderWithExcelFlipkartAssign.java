package testNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderWithExcelFlipkartAssign {
	@DataProvider
	public Object[][] iPhonePrice() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("./src\\main\\resources\\NewE35.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("FlipkartAssignDataProvider");
		int lastrow = sh.getLastRowNum();
		Object[][] objarr = new Object[2][2];
		for(int i = 0 ;i<lastrow;i++)
		{
			objarr[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
			objarr[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
			
		}
		return objarr;
	}
	@Test(dataProvider = "iPhonePrice")
	public void login(String BRAND, String VERSION) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys(BRAND);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		//WebElement iphone16Price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 128 GB)']/../..//div[text()='₹69,900']"));
		WebElement iphone16Price = driver.findElement(By.xpath("//div[text()='"+ VERSION + "']/../..//div[text()='₹69,900']"));
		String price16 = iphone16Price.getText();
		System.out.println(price16);
		
		//WebElement iphone14Price = driver.findElement(By.xpath("//div[text()='Apple iPhone 14 (Starlight, 128 GB)']/../..//div[text()='₹54,900']"));
		WebElement iphone14Price = driver.findElement(By.xpath("//div[text()='"+ VERSION + "']/../..//div[text()='₹54,900']"));
		String price14 = iphone14Price.getText();
		System.out.println(price14);
		driver.close();
	}
}
