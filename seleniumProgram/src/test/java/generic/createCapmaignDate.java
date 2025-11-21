package generic;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.excelUtility;
import genericUtility.javaUtility;
import genericUtility.propertyUtility;

public class createCapmaignDate {

	public static void main(String[] args) throws IOException {
		ChromeOptions settings = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		propertyUtility plib = new propertyUtility();

		String BROWSER = plib.toReadDataFromPropertyfile("browser");
		String URL = plib.toReadDataFromPropertyfile("url");
		String USERNAME = plib.toReadDataFromPropertyfile("username");
		String PASSWORD = plib.toReadDataFromPropertyfile("password");
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver(settings);
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();

		}
		excelUtility elib = new excelUtility();
		String CampaignName = elib.toReadDataFromExcel("Sheet1", 1, 1);
		String targetSize = elib.toReadDataFromExcel("Sheet1", 1, 2);
		String status = elib.toReadDataFromExcel("Sheet1", 1, 3);

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();

		driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys(CampaignName);
		driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys(status);
		System.out.println(status);
		WebElement size = driver.findElement(By.xpath("//input[@name='targetSize']"));
		size.clear();
		size.sendKeys(targetSize);
		System.out.println(targetSize);
		javaUtility jlib = new javaUtility();
		String expecteddate = jlib.getExpectedDate();

		System.out.println(expecteddate);

		driver.findElement(By.xpath("//input[@name='expectedCloseDate']")).sendKeys(expecteddate);
		driver.findElement(By.xpath("//button[contains(text(),'Create Campaign')]")).click();
		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if (msg.contains(CampaignName)) {
			System.out.println("created campaign");
		} else {
			System.out.println("not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act = new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();
		driver.close();
	}
}
