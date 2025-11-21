package implementationOfPropertiesAndExcel;


import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import POM.HomePage;
import POM.LoginPage;
import POM.ProductPage;
import genericUtility.excelUtility;
import genericUtility.javaUtility;
import genericUtility.propertyUtility;
import genericUtility.webDriverUtility;

public class createProducts {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		propertyUtility plib=new propertyUtility();
		webDriverUtility wlib=new webDriverUtility();
		excelUtility elib=new excelUtility();
		javaUtility jlib=new javaUtility();
		
		String BROWSER =plib.toReadDataFromPropertyfile("browser");
		String URL=plib.toReadDataFromPropertyfile("url");
		String USERNAME =plib.toReadDataFromPropertyfile("username");
		String PASSWORD =plib.toReadDataFromPropertyfile("password");
		WebDriver driver=null;
		if(BROWSER.equals("chrome")) {
			ChromeOptions settings = new ChromeOptions(); 
			Map<String, Object> prefs = new HashMap<>(); 
			prefs.put("profile.password_manager_leak_detection", false); 
			settings.setExperimentalOption("prefs", prefs);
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
		//product
		HomePage hp=new HomePage(driver);
		hp.getProducts().click();
		ProductPage pp=new ProductPage(driver);
		pp.getAddProduct().click();
			
		String Product_Name = elib.toReadDataFromExcel("Sheet3", 1, 0);
		String Category = elib.toReadDataFromExcel("Sheet3", 1, 1);
		String Quantity = elib.toReadDataFromExcel("Sheet3", 1, 2);
		String PricePerUnit = elib.toReadDataFromExcel("Sheet3", 1, 3);
		String Vendor = elib.toReadDataFromExcel("Sheet3", 1, 4);
		
		
		pp.getProductName().sendKeys(Product_Name+jlib.getRandomNumber());
		wlib.threadSleep(driver);
		WebElement category = pp.getProductCategory();
		category.sendKeys(Category);
		WebElement quant = pp.getQuantity();
		quant.clear();
		quant.sendKeys(Quantity);
		WebElement unit = pp.getPricePerUnit();
		unit.clear();
		unit.sendKeys(PricePerUnit);
		WebElement ven =pp.getVendorId();
		ven.sendKeys(Vendor);
		pp.getAdd().click();
	  	
		
		WebElement toastmsg = hp.getToastMsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		wlib.waitforPageToLoad(driver);

		if(msg.contains(Product_Name) ){
			System.out.println("product added");
		}
			else {
				System.out.println("not added");
			}
		WebElement icon = hp.getUserIcon();
		wlib.ClickOnWebelement(driver, icon);
		hp.getLogOut();
		driver.close();
	
	
	
	}

}
