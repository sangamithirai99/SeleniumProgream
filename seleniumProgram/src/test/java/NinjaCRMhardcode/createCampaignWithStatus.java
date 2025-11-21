package NinjaCRMhardcode;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class createCampaignWithStatus {

	public static void main(String[] args) {
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver=new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("http://49.249.28.218:8098/");	
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[@type='submit']")).click();		
		driver.findElement(By.xpath("//button[@class='btn btn-info']")).click();
		driver.findElement(By.xpath("//input[@name='campaignName']")).sendKeys("sampleQSPIDER");
		driver.findElement(By.xpath("//input[@name='campaignStatus']")).sendKeys("active");
		WebElement size = driver.findElement(By.xpath("//input[@name='targetSize']"));
		size.clear();
		size.sendKeys("3");
		driver.findElement(By.xpath("//button[contains(text(),'Create Campaign')]")).click();
		WebElement toastmsg =driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(toastmsg));
		String msg = toastmsg.getText();
		if(msg.contains("sampleQSPIDER")) {
			System.out.println("created campaign");
		}
			else {
				System.out.println("not created");
			}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions act=new Actions(driver);
		act.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[contains(text(),'Logout')]")).click();
		driver.close();
		

	}

}
