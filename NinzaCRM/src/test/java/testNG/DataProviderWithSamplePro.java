package testNG;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderWithSamplePro {
	@DataProvider
	public Object[][] loginDetails()
	{
		Object[][] objarr = new Object[3][2];
		objarr[0][0]="varsha";
		objarr[0][1]="varsha123";
		
		objarr[1][0]="divya";
		objarr[1][1]="divya123";
		
		objarr[2][0]="nalina";
		objarr[2][1]="nalina123";
		return objarr;
	}
	@Test(dataProvider = "loginDetails")
	public void login(String UN, String PWD) throws InterruptedException
	{
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys(UN);
		driver.findElement(By.id("inputPassword")).sendKeys(PWD);
		Thread.sleep(2000);
		driver.close();
	}

}
