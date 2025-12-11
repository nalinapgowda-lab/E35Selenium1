package product;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.HomePage;
import pom.ProductPage;


@Listeners(listner.ListnerImplimentation.class)
public class ProductTest extends BaseClass{
	@Test(groups = "regression")
	public void createProductnWithMandatoryFieldsDetailsTest() throws EncryptedDocumentException, IOException
	{
		String PRODUCT_NAME = elib.toReadDataFromexcelFile("ProductDetails", 1, 0);
		String PRO_CATEGORY = elib.toReadDataFromexcelFile("ProductDetails", 1, 1);
		String QUANTITY = elib.toReadDataFromexcelFile("ProductDetails", 1, 2);
		String PRICE = elib.toReadDataFromexcelFile("ProductDetails", 1, 3);
		String VENDOR_ID = elib.toReadDataFromexcelFile("ProductDetails", 1, 4);
		PRODUCT_NAME = PRODUCT_NAME + jlib.randomNumber();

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
		WebElement vendor = pp.getSELECT_VENDOR();
		wlib.selectByVisibleText(vendor, VENDOR_ID);
		pp.getADDBUTTON().click();
		WebElement toastmsg = hp.getTOAST_MSG();
		wlib.expliciWait(driver, toastmsg);
		String msg = toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Product "+PRODUCT_NAME+" Successfully Added");
	}
}
