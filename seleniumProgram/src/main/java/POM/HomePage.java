package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//a[text()='Campaigns']")
	private WebElement Campain;
	@FindBy(xpath="//a[text()='Products']")
	private WebElement Products;
	@FindBy(xpath="//span[text()='Create Campaign']")
	private WebElement CreateCampain;
	@FindBy(xpath="//div[@class='user-icon']")
	private WebElement UserIcon;
	@FindBy(xpath="//div[text()='Logout ']")
	private WebElement LogOut;
	@FindBy(xpath="//div[@role='alert']")
	private WebElement toastMsg;
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement CloseButton;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getCampain() {
		return Campain;
	}
	public WebElement getProducts() {
		return Products;
	}
	public WebElement getCreateCampain() {
		return CreateCampain;
	}
	public WebElement getUserIcon() {
		return UserIcon;
	}
	public WebElement getLogOut() {
		return LogOut;
	}
	public WebElement getToastMsg() {
		return toastMsg;
	}
	public WebElement getCloseButton() {
		return CloseButton;
	}

}
