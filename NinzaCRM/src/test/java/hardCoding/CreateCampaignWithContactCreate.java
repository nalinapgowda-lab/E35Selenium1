package hardCoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateCampaignWithContactCreate {

	public static void main(String[] args) {
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys("Nalinasp");
		WebElement target_size = driver.findElement(By.name("targetSize"));
		target_size.clear();
		target_size.sendKeys("8");
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement toast_msg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toast_msg));
		String msg = toast_msg.getText();
		if (msg.contains("Nalinasp")) {
			System.out.println("Campaign created successfully");
		} else {
			System.out.println("Campaign is Not created");
		}
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//span[text()='Create Contact']")).click();
		driver.findElement(By.name("organizationName")).sendKeys("Qspider");
		driver.findElement(By.name("title")).sendKeys("TestEngineer");
		driver.findElement(By.name("contactName")).sendKeys("Nalina");
		driver.findElement(By.name("mobile")).sendKeys("9876543214");
		driver.findElement(By.xpath("//*[name()='svg' and @data-icon='plus']")).click();
		String parent_id = driver.getWindowHandle();
		System.out.println(parent_id);
		Set<String> all_ids = driver.getWindowHandles();
		//all_ids.remove(parent_id);
		System.out.println(all_ids);
		for(String window_ID : all_ids)
		{
			if(!window_ID.equals(parent_id))
			{
				driver.switchTo().window(window_ID);
				System.out.println("Switched to : "+driver.getTitle());
			}
		}
		WebElement campaignID = driver.findElement(By.id("search-criteria"));
		Select sel = new Select(campaignID);
		sel.selectByVisibleText("Campaign Name");
		driver.findElement(By.xpath("//button[text()='Select']/../..//td[text()='Campaigntest']")).click();
		driver.findElement(By.xpath("//button[text()='Create Contact']")).click();
		WebElement contact_toast_msg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait1.until(ExpectedConditions.visibilityOf(contact_toast_msg));
		String msg1 = contact_toast_msg.getText();
		if (msg1.contains("Nalina")) {
			System.out.println("Contacts created successfully");
		} else {
			System.out.println("Contact is Not created");
		}
		WebElement user_icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(user_icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();		
	}
}
