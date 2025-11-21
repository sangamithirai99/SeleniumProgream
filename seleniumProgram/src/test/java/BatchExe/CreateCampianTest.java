package BatchExe;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import POM.CreateCampaignPage;
import POM.HomePage;
import config.BaseClass;
@Listeners(Listener.ListenerImplementation.class)
public class CreateCampianTest extends BaseClass {
	@Test
	public void CreateCampainWithMandatoryDetailsTest() throws EncryptedDocumentException, IOException {
		// excel
		String CampaignName = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String TargetSize = elib.toReadDataFromExcel("Sheet1", 1, 2);
		String cn=CampaignName+jlib.getRandomAlphabets();

		HomePage hp = new HomePage(driver);
		hp.getCreateCampain().click();
		// createcampianPOM

		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampainName().sendKeys(cn);
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(TargetSize);
		ccp.getCreateCampainBTN().click();

		WebElement toastmsg = hp.getToastMsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		wlib.waitforPageToLoad(driver);
		
		Assert.assertEquals(msg,"Campaign "+cn+" Successfully Added");
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();

	}

	@Test
	public void CreateCampainWithStatusTest() throws EncryptedDocumentException, IOException {

		HomePage hp = new HomePage(driver);
		hp.getCreateCampain().click();
		String CampaignName = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String targetSize = elib.toReadDataFromExcel("Sheet1", 1, 2);
		String status = elib.toReadDataFromExcel("Sheet1", 1, 3);
		String cn=CampaignName+jlib.getRandomAlphabets();
		
		
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCampainName().sendKeys(cn);
		ccp.getCampainStatus().sendKeys(status);
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(targetSize);
		ccp.getCreateCampainBTN().click();

		WebElement toastmsg = hp.getToastMsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		wlib.waitForVisibilityOfElement(driver, toastmsg);
		Assert.assertEquals(msg,"Campaign " +cn+ " Successfully Added"); 
		
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();
	}

	@Test
	public void CreateCampainWithExpectedDateTest() throws EncryptedDocumentException, IOException {

		String CampaignName = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String targetSize = elib.toReadDataFromExcel("Sheet1", 1, 2);
		String status = elib.toReadDataFromExcel("Sheet1", 1, 3);
		String cn=CampaignName+jlib.getRandomAlphabets();
						
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		
		HomePage hp = new HomePage(driver);
		hp.getCreateCampain().click();
		ccp.getCampainName().sendKeys(cn);
		
		ccp.getCampainStatus().sendKeys(status);
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(targetSize);
		
		String expecteddate = jlib.getExpectedDate();
		ccp.getExpectedCloseDate().sendKeys(expecteddate);
		ccp.getCreateCampainBTN().click();

		
		WebElement toastmsg = hp.getToastMsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		wlib.waitForVisibilityOfElement(driver, toastmsg);
		Assert.assertEquals(msg,"Campaign " +cn+ " Successfully Added"); 
		driver.findElement(By.xpath("//button[@aria-label='close']")).click();

	}

}
