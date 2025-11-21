package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class ReadingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException{
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>(); 
		prefs.put("profile.password_manager_leak_detection", false); 
		settings.setExperimentalOption("prefs", prefs);
	FileInputStream file = new FileInputStream("./src\\test\\resources\\commonData.properties");
	//src/test/resources/commonData.properties
	Properties p=new Properties();
	p.load(file);
	
	String Browser = p.getProperty("browser");
	String URL  = p.getProperty("url");
	String USERNAME = p.getProperty("username");
	String PASSWORD = p.getProperty("password");
	WebDriver driver=null;
	if(Browser.equals("chrome")){
		driver=new ChromeDriver(settings);
	}else if(Browser.equals("edge")) {
		driver=new EdgeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get(URL);
	driver.findElement(By.id("username")).sendKeys(USERNAME);
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PASSWORD);
	driver.findElement(By.xpath("//button[@type='submit']")).click();	
	System.out.println(Browser);
	System.out.println(URL);
	System.out.println(USERNAME);
	System.out.println(PASSWORD);
	driver.close();
	
	
	}

}
