package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertion {
	@Test
	public void Sample()
	{
		String expectedResult="Insta";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String actualResult = driver.getTitle();
		Assert.assertEquals(actualResult, expectedResult);
		System.out.println("hello");//it will not continue further in hard assertion once its failed
		driver.close();
	}
}
