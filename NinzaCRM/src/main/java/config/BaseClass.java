package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass {
	public PropertyUtility prolib = new PropertyUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib = new JavaUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public WebDriver driver;
	public static WebDriver sdriver;//only for listner purpose
	
	@BeforeSuite(groups = {"smoke","regression"})
	public void beforeSuite() {
		Reporter.log("DB connection", true);
	}

	@AfterSuite(groups = {"smoke","regression"})
	public void afterSuite() {
		Reporter.log(" closing DB connection", true);
	}

	@BeforeTest(groups = {"smoke","regression"})
	public void beforeTest() {
		Reporter.log("used for parallel exceution", true);
	}

	@AfterTest(groups = {"smoke","regression"})
	public void afterTest() {
		Reporter.log("parallel execution", true);
	}
	//@Parameters("BROWSER")
	@BeforeClass(groups = {"smoke","regression"})
	public void beforeClass() throws IOException {
		
		//String BROWSER = prolib.toReadDataFromPropertiesfile("browser");
		//String BROWSER = browser;
		String BROWSER = System.getProperty("browser");
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver(settings);
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		sdriver=driver;
		wlib.toMaximize(driver);
		wlib.implicitWait(driver);
		
	}
	@AfterClass(groups = {"smoke","regression"})
	public void afterClass()
	{
		driver.close(); 
	}
	@BeforeMethod(groups = {"smoke","regression"})
	public void beforeMethod() throws IOException
	{
		String URL = prolib.toReadDataFromPropertiesfile("url");
		String USERNAME = prolib.toReadDataFromPropertiesfile("username");
		String PASSWORD = prolib.toReadDataFromPropertiesfile("password");
		driver.get(URL);
		
		//login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBUTTON().click();
	}
	@AfterMethod(groups = {"smoke","regression"})
	public void afterMethod()
	{
		HomePage hp = new HomePage(driver);
		WebElement user_icon = hp.getUSER_ICON();
		wlib.clickOnElement(driver, user_icon);
		hp.getLOGOUT_BTN().click();
	}
}
