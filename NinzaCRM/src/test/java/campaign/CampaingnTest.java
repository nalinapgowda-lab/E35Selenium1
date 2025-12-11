package campaign;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listner.ListnerImplimentation.class)
public class CampaingnTest extends BaseClass{  //to execute only one class using maven cammand prompt --> mvn test -Dtest=classname
	@Test(groups = "smoke")
	public void createCampaignWithMandatoryFieldsDetailsTest() throws EncryptedDocumentException, IOException
	{
		String CAMPAIGN_NAME = elib.toReadDataFromexcelFile("CreateCampaignWithMandotoryFiel", 1, 1)+jlib.randomAlphabets();
		System.out.println(CAMPAIGN_NAME);
		String TARGET_SIZE = elib.toReadDataFromexcelFile("CreateCampaignWithMandotoryFiel", 1, 2);
		//Homepage
		HomePage hp = new HomePage(driver);
		hp.getCAMPAINGN_LINK().click();
		hp.getCREATE_CAMPAIGNBTN().click();
		
		//CreateCampaingn
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCAMPAINGN_NAME().sendKeys(CAMPAIGN_NAME);
		WebElement size = ccp.getTARGETSIZE();
		size.clear();
		size.sendKeys(TARGET_SIZE);
		ccp.getCREATE_CAMPAINGN().click();
	
		WebElement toastmsg = hp.getTOAST_MSG();
		wlib.expliciWait(driver, toastmsg);
		String msg = toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGN_NAME+" Successfully Added"); 
	}
	
	@Test(groups = "regression")
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException
	{
		String CAMPAIGN_NAME = elib.toReadDataFromexcelFile("CreateCampaignWithStatusField", 1, 1)
				+ jlib.randomAlphabets();
		String TARGET_SIZE = elib.toReadDataFromexcelFile("CreateCampaignWithStatusField", 1, 2);
		String STATUS = elib.toReadDataFromexcelFile("CreateCampaignWithStatusField", 1, 3);

		// Homepage
		HomePage hp = new HomePage(driver);
		hp.getCAMPAINGN_LINK().click();
		hp.getCREATE_CAMPAIGNBTN().click();

		// CreateCampaingn
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCAMPAINGN_NAME().sendKeys(CAMPAIGN_NAME);
		ccp.getCAMPAINGN_STATUS().sendKeys(STATUS);

		WebElement size = ccp.getTARGETSIZE();
		size.clear();
		size.sendKeys(TARGET_SIZE);
		ccp.getCREATE_CAMPAINGN().click();
		
		WebElement toastmsg = hp.getTOAST_MSG();
		wlib.expliciWait(driver, toastmsg);
		String msg = toastmsg.getText();
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGN_NAME+" Successfully Added");
	}
	@Test(groups = "smoke")
	public void createCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException
	{
		String CAMPAIGN_NAME = elib.toReadDataFromexcelFile("CreateCampaignWithMandotoryFiel", 1, 1)
				+ jlib.randomAlphabets();
		String TARGET_SIZE = elib.toReadDataFromexcelFile("CreateCampaignWithMandotoryFiel", 1, 2);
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
		System.out.println(msg);
		Assert.assertEquals(msg,"Campaign "+CAMPAIGN_NAME+" Successfully Added");
	}
}
