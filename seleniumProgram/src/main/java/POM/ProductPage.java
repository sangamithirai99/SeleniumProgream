package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
	WebDriver driver;
	public ProductPage(WebDriver driver){
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//span[text()='Add Product']")
	private WebElement AddProduct;
	@FindBy(xpath="//input[@name='productName']")
	private WebElement ProductName;
	@FindBy(xpath="//select[@name='productCategory']")
	private WebElement ProductCategory;
	@FindBy(xpath="//input[@name='quantity']")
	private WebElement Quantity;
	@FindBy(xpath="//input[@name='price']")
	private WebElement PricePerUnit;
	@FindBy(xpath="//select[@name='vendorId']")
	private WebElement VendorId;
	@FindBy(xpath="//button[text()='Add']")
	private WebElement Add;

	
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getAddProduct() {
		return AddProduct;
	}
	public WebElement getProductName() {
		return ProductName;
	}
	public WebElement getProductCategory() {
		return ProductCategory;
	}
	public WebElement getQuantity() {
		return Quantity;
	}
	public WebElement getPricePerUnit() {
		return PricePerUnit;
	}
	public WebElement getVendorId() {
		return VendorId;
	}
	public WebElement getAdd() {
		return Add;
	}
	
	
}
