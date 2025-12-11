package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Campaigns")
	private WebElement CAMPAINGN_LINK;
	
	@FindBy(linkText = "Products")
	private WebElement PRODUCT_LINK;
	
	@FindBy(xpath = "//span[text()='Create Campaign']")
	private WebElement CREATE_CAMPAIGNBTN;
	
	@FindBy(xpath = "//div[@class='user-icon']")
	private WebElement USER_ICON;
	
	@FindBy(xpath = "//div[text()='Logout ']")
	private WebElement LOGOUT_BTN;
	
	@FindBy(xpath = "//div[@role='alert']")
	private WebElement TOAST_MSG;
	
	@FindBy(xpath = "//button[@aria-label='close']")
	private WebElement CLOSE_MSG;
	

	public WebElement getCAMPAINGN_LINK() {
		return CAMPAINGN_LINK;
	}

	public WebElement getPRODUCT_LINK() {
		return PRODUCT_LINK;
	}

	public WebElement getCREATE_CAMPAIGNBTN() {
		return CREATE_CAMPAIGNBTN;
	}

	public WebElement getUSER_ICON() {
		return USER_ICON;
	}

	public WebElement getLOGOUT_BTN() {
		return LOGOUT_BTN;
	}

	public WebElement getTOAST_MSG() {
		return TOAST_MSG;
	}

	public WebElement getCLOSE_MSG() {
		return CLOSE_MSG;
	}

	
}
