package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

	public ProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='Add Product']")
	private WebElement ADDPRODUCT_BUTTON;
	
	@FindBy(name = "productName")
	private WebElement PRODUCT_NAME;
	
	@FindBy(name = "productCategory")
	private WebElement SELECT_CATEGORY;

	@FindBy(name = "quantity")
	private WebElement PRODUCT_QUANTITY;
	
	@FindBy(name = "price")
	private WebElement PRO_PRICE;
	
	@FindBy(name = "vendorId")
	private WebElement SELECT_VENDOR;
	
	@FindBy(xpath = "//button[text()='Add']")
	private WebElement ADDBUTTON;
	
	public WebElement getADDPRODUCT_BUTTON() {
		return ADDPRODUCT_BUTTON;
	}

	public WebElement getPRODUCT_NAME() {
		return PRODUCT_NAME;
	}

	public WebElement getSELECT_CATEGORY() {
		return SELECT_CATEGORY;
	}

	public WebElement getPRODUCT_QUANTITY() {
		return PRODUCT_QUANTITY;
	}

	public WebElement getPRO_PRICE() {
		return PRO_PRICE;
	}

	public WebElement getSELECT_VENDOR() {
		return SELECT_VENDOR;
	}

	public WebElement getADDBUTTON() {
		return ADDBUTTON;
	}
}
