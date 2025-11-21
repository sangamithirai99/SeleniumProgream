package generic;


import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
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

public class createProducts {

	public static void main(String[] args) throws InterruptedException, IOException {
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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		// product
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		excelUtility elib = new excelUtility();
		String Product_Name = elib.toReadDataFromExcel("Sheet3", 1, 0);
		String Category=elib.toReadDataFromExcel("Sheet3", 1, 1);
		String Quantity = elib.toReadDataFromExcel("Sheet3", 1, 2);
		String PricePerUnit = elib.toReadDataFromExcel("Sheet3", 1, 3);
		String Vendor=elib.toReadDataFromExcel("Sheet3", 1, 4);
		javaUtility jlib = new javaUtility();
		jlib.getRandomNumber();
		
		driver.findElement(By.xpath("//input[@name='productName']")).sendKeys(Product_Name);
		Thread.sleep(3000);
		WebElement category = driver.findElement(By.xpath("//select[@name='productCategory']"));
		category.sendKeys(Category);

		WebElement quant = driver.findElement(By.xpath("//input[@name='quantity']"));
		quant.clear();
		quant.sendKeys(Quantity);
		WebElement unit = driver.findElement(By.xpath("//input[@name='price']"));
		unit.clear();
		unit.sendKeys(PricePerUnit);
		WebElement ven = driver.findElement(By.xpath("//select[@name='vendorId']"));
		ven.sendKeys(Vendor);
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		System.out.println(Product_Name);
		if (msg.contains(Product_Name)) {
			System.out.println("product added");
		} else {
			System.out.println("not added");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act1 = new Actions(driver);
		act1.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();
		driver.close();

	}

}
