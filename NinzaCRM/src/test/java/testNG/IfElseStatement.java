package testNG;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IfElseStatement {
	@Test
	public void Sample()
	{
		String expectedResult="Insta";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String actualResult = driver.getTitle();
		if(expectedResult.equals(actualResult))
		{
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
		driver.close();
	}
}
