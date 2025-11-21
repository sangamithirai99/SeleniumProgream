package testngProgram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class InvocationTEST {
	@Test(invocationCount=3)
	public void instagram() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		String title=driver.getTitle();
		Reporter.log(title , true);
		driver.close();
	}


}
