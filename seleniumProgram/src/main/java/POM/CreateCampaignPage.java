package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage {
	WebDriver driver;
	public CreateCampaignPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//input[@name='campaignName']")
	private WebElement CampainName;
	@FindBy(xpath="//input[@name='campaignStatus']")
	private WebElement CampainStatus;
	@FindBy(xpath="//input[@name='targetSize']")
	private WebElement TargetSize;
	@FindBy(xpath="//input[@name='expectedCloseDate']")
	private WebElement ExpectedCloseDate;
	@FindBy(xpath="//button[text()='Create Campaign']")
	private WebElement CreateCampainBTN;
	
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getCampainName() {
		return CampainName;
	}
	public WebElement getCampainStatus() {
		return CampainStatus;
	}
	public WebElement getTargetSize() {
		return TargetSize;
	}
	public WebElement getExpectedCloseDate() {
		return ExpectedCloseDate;
	}
	public WebElement getCreateCampainBTN() {
		return CreateCampainBTN;
	}
	
}
