package implementationOfPropertiesExcel;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebDriverUtility;
import pom.HomePage;
import pom.LoginPage;
import pom.ProductPage;

public class CreateProductWithMandatoryField {

	public static void main(String[] args) throws IOException {

		PropertyUtility prolib = new PropertyUtility();
		ExcelUtility elib = new ExcelUtility();
		JavaUtility jlib = new JavaUtility();
		WebDriverUtility wlib = new WebDriverUtility();

		String BROWSER = prolib.toReadDataFromPropertiesfile("browser");
		String URL = prolib.toReadDataFromPropertiesfile("url");
		String USERNAME = prolib.toReadDataFromPropertiesfile("username");
		String PASSWORD = prolib.toReadDataFromPropertiesfile("password");

		String PRODUCT_NAME = elib.toReadDataFromexcelFile("ProductDetails", 1, 0);
		String PRO_CATEGORY = elib.toReadDataFromexcelFile("ProductDetails", 1, 1);
		String QUANTITY = elib.toReadDataFromexcelFile("ProductDetails", 1, 2);
		String PRICE = elib.toReadDataFromexcelFile("ProductDetails", 1, 3);
		String VENDOR_ID = elib.toReadDataFromexcelFile("ProductDetails", 1, 4);
		PRODUCT_NAME = PRODUCT_NAME + jlib.randomNumber();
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
		// loginpage
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBUTTON().click();

		// Homepage
		HomePage hp = new HomePage(driver);
		hp.getPRODUCT_LINK().click();
		
		// ProducetPage
		ProductPage pp = new ProductPage(driver);
		pp.getADDPRODUCT_BUTTON().click();
		pp.getPRODUCT_NAME().sendKeys(PRODUCT_NAME);
		WebElement category = pp.getSELECT_CATEGORY();
		wlib.selectByVisibleText(category, PRO_CATEGORY);
		WebElement quantity = pp.getPRODUCT_QUANTITY();
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		WebElement price = pp.getPRO_PRICE();
		price.clear();
		price.sendKeys(PRICE);
		//WebElement vender_id = pp.getSELECT_VENDOR();
		//wlib.selectByVisibleText(vender_id, VENDOR_ID);
		WebElement vendor = pp.getSELECT_VENDOR();
		wlib.selectByVisibleText(vendor, VENDOR_ID);
		pp.getADDBUTTON().click();
		WebElement toastmsg = hp.getTOAST_MSG();
		wlib.expliciWait(driver, toastmsg);
		String msg = toastmsg.getText();
		if (msg.contains(PRODUCT_NAME)) {
			System.out.println("Product created");
		} else {
			System.out.println("Not created");
		}
		WebElement user_icon = hp.getUSER_ICON();
		wlib.clickOnElement(driver, user_icon);
		hp.getLOGOUT_BTN().click();
		driver.close(); 
	}

}
