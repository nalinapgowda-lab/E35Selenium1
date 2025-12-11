package hardCoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class StaleElementReferenceExceptionWithoutPOM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		WebElement UN = driver.findElement(By.id("username"));
		WebElement PWD = driver.findElement(By.id("inputPassword"));
		WebElement BUTTON = driver.findElement(By.xpath("//button[@type='submit']"));
		UN.sendKeys("rmgyantra");
		PWD.sendKeys("rmgy@9999");
		BUTTON.click();
		driver.navigate().refresh();
		UN.sendKeys("rmgyantra");
		PWD.sendKeys("rmgy@9999");
		BUTTON.click();
	}

}
