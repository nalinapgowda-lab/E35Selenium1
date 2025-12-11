package datadrivenTesting;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class ReadingdataFromJSON {

	public static void main(String[] args) throws IOException, ParseException {
		JSONParser jp = new JSONParser();
		FileReader fr = new FileReader("./src\\main\\resources\\commonData.json");
		Object obj = jp.parse(fr);
		JSONObject object = (JSONObject)obj;
		String BROWSER=object.get("browser").toString();
		System.out.println(BROWSER);
		String URL=object.get("url").toString();
		System.out.println(URL);
		String USERNAME=object.get("username").toString();
		System.out.println(USERNAME);
		String PASSWORD=object.get("password").toString();
		System.out.println(PASSWORD);
		
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		
		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver=new ChromeDriver(settings);
		}
		else if(BROWSER.equals("edge")) {
			driver= new EdgeDriver();
		}else if(BROWSER.equals("firefox")) {
			driver= new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		WebElement user_icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(user_icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}

}
