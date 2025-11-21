package testngProgram;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;


public class sreenshot {

	@Test
	public void sample() throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("https://www.facebook.com/");
		java.util.Date d=new java.util.Date();
		String newDate=d.toString().replace(" ", "_").replace(":", "_");
		System.out.println(newDate);
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp=ts.getScreenshotAs(OutputType.FILE);
		File perm=new File("./screenshot/shot"+newDate+".png");
		FileHandler.copy(temp, perm);
		driver.close();
	}
}
