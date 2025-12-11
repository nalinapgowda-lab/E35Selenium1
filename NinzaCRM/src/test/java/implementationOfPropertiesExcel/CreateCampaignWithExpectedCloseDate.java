package implementationOfPropertiesExcel;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

public class CreateCampaignWithExpectedCloseDate {

	public static void main(String[] args) throws IOException {
		PropertyUtility prolib = new PropertyUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();

		String BROWSER = prolib.toReadDataFromPropertiesfile("browser");
		String URL = prolib.toReadDataFromPropertiesfile("url");
		String USERNAME = prolib.toReadDataFromPropertiesfile("username");
		String PASSWORD = prolib.toReadDataFromPropertiesfile("password");

		String CAMPAIGN_NAME = elib.toReadDataFromexcelFile("CreateCampaignWithMandotoryFiel", 1, 1)
				+ jlib.randomAlphabets();
		String TARGET_SIZE = elib.toReadDataFromexcelFile("CreateCampaignWithMandotoryFiel", 1, 2);

		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver(settings);
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}

		wlib.toMaximize(driver);
		wlib.implicitWait(driver);
		driver.get(URL);

		// login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBUTTON().click();

		// Homepage
		HomePage hp = new HomePage(driver);
		hp.getCAMPAINGN_LINK().click();
		hp.getCREATE_CAMPAIGNBTN().click();

		// CreateCampaingn
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCAMPAINGN_NAME().sendKeys(CAMPAIGN_NAME);
		WebElement size = ccp.getTARGETSIZE();
		size.clear();
		size.sendKeys(TARGET_SIZE);
		ccp.getEXPECTEDCLOSE_DATE().sendKeys(jlib.expectedDate());
		ccp.getCREATE_CAMPAINGN().click();

		WebElement toastmsg = hp.getTOAST_MSG();
		wlib.expliciWait(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(CAMPAIGN_NAME)) {
			System.out.println("Campaign created");
		} else {
			System.out.println("Not created");
		}
		WebElement user_icon = hp.getUSER_ICON();
		wlib.clickOnElement(driver, user_icon);
		hp.getLOGOUT_BTN().click();
		driver.close();
	}

}
