package implementationOfPropertiesAndExcel;


import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import POM.CreateCampaignPage;
import POM.HomePage;
import POM.LoginPage;
import genericUtility.excelUtility;
import genericUtility.javaUtility;
import genericUtility.propertyUtility;
import genericUtility.webDriverUtility;

public class createCapmaignDate {

	public static void main(String[] args) throws IOException {
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs);
		
		WebDriver driver=null;
		propertyUtility plib=new propertyUtility();
		webDriverUtility wlib=new webDriverUtility();
		excelUtility elib=new excelUtility();
		javaUtility jlib=new javaUtility();
		
		String BROWSER =plib.toReadDataFromPropertyfile("browser");
		String URL=plib.toReadDataFromPropertyfile("url");
		String USERNAME =plib.toReadDataFromPropertyfile("username");
		String PASSWORD =plib.toReadDataFromPropertyfile("password");
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver(settings);
		}
		else if(BROWSER.equals("edge")){
			driver=new EdgeDriver();
				
		}
				
		wlib.toMaximize(driver);
		wlib.waitforPageToLoad(driver);
		driver.get(URL);	
		LoginPage lp=new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBTN().click();	
		HomePage hp=new HomePage(driver);
		hp.getCreateCampain().click();
		
		String CampaignName = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String targetSize = elib.toReadDataFromExcel("Sheet1", 1, 2);
		String status = elib.toReadDataFromExcel("Sheet1", 1, 3);
		CreateCampaignPage ccp=new CreateCampaignPage(driver);
		ccp.getCampainName().sendKeys(CampaignName);
		ccp.getCampainStatus().sendKeys(status);
		WebElement size = ccp.getTargetSize();
		size.clear();
		size.sendKeys(targetSize);
		String expecteddate = jlib.getExpectedDate();
		ccp.getExpectedCloseDate().sendKeys(expecteddate);
		ccp.getCreateCampainBTN().click();
		

		WebElement toastmsg =hp.getToastMsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();
		
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		
		if(msg.contains(CampaignName)) {
			System.out.println("created campaign");
		}
			else {
				System.out.println("not created");
			}
		WebElement icon =hp.getUserIcon();
		wlib.ClickOnWebelement(driver, icon);
		hp.getLogOut();
		driver.close();
	}

}
