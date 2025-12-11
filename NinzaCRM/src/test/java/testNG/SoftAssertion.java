package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	@Test
	public void Sample()
	{
		String expectedResult="Insta";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		String actualResult = driver.getTitle();
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualResult, expectedResult);//without assertAll(), it will th TC eventhough its failed so assertAll() is compulsory in softassertion
		System.out.println("hello");//it will not continue further in hard assertion once its failed
		driver.close();
		soft.assertAll();
	}
}
