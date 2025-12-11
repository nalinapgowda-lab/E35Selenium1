package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	
	public CreateCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	 
	@FindBy(name = "campaignName")
	private WebElement CAMPAINGN_NAME;
	
	@FindBy(name = "campaignStatus")
	private WebElement CAMPAINGN_STATUS;
	
	@FindBy(name = "targetSize")
	private WebElement TARGETSIZE;
	
	@FindBy(name = "expectedCloseDate")
	private WebElement EXPECTEDCLOSE_DATE;
	
	@FindBy(xpath = "//button[text()='Create Campaign']")
	private WebElement CREATE_CAMPAINGN;

	public WebElement getCAMPAINGN_NAME() {
		return CAMPAINGN_NAME;
	}

	public WebElement getCAMPAINGN_STATUS() {
		return CAMPAINGN_STATUS;
	}

	public WebElement getTARGETSIZE() {
		return TARGETSIZE;
	}

	public WebElement getEXPECTEDCLOSE_DATE() {
		return EXPECTEDCLOSE_DATE;
	}

	public WebElement getCREATE_CAMPAINGN() {
		return CREATE_CAMPAINGN;
	}
}
