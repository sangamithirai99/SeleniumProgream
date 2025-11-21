package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import POM.HomePage;
import POM.LoginPage;
import genericUtility.excelUtility;
import genericUtility.javaUtility;
import genericUtility.propertyUtility;
import genericUtility.webDriverUtility;

public class BaseClass {
	public WebDriver driver = null;
	public static WebDriver sdriver=null;
	public propertyUtility plib = new propertyUtility();
	public excelUtility elib = new excelUtility();
	public webDriverUtility wlib = new webDriverUtility();
	public javaUtility jlib=new javaUtility();
	
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("establish of database = beforesuite",true);
	}
	@AfterSuite
	public void aftersuite() {
		Reporter.log("closing of database = aftersuite",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("used for parallel test = beforetest",true);
	}
	@AfterTest
	public void aftertest () {
		Reporter.log("used for parallel test = aftersuite",true);
	}
	//@Parameters("BROWSER")
	@BeforeClass
	public void beforeclass() throws IOException {
		//String BROWSER= browser;
		
	String BROWSER = plib.toReadDataFromPropertyfile("browser");
		//open broswer from cmd
		//String BROWSER=System.getProperty("browser");
		if (BROWSER.equals("chrome")) {
			ChromeOptions settings = new ChromeOptions();
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(settings);
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		sdriver = driver;
		wlib.toMaximize(driver);
		wlib.waitforPageToLoad(driver);
		
	}
	@AfterClass
	public void afterclass() {
		driver.close();
	}
	@BeforeMethod
	public void beforemethod() throws IOException {
		String URL = plib.toReadDataFromPropertyfile("url");
		String USERNAME = plib.toReadDataFromPropertyfile("username");
		String PASSWORD = plib.toReadDataFromPropertyfile("password");
		driver.get(URL);
		//LoginPagePOM
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGINBTN().click();
	}
	@AfterMethod
	public void aftermethod() {
		HomePage hp = new HomePage(driver);
		WebElement icon = hp.getUserIcon();
		wlib.ClickOnWebelement(driver, icon);
		hp.getLogOut();
	}
}
