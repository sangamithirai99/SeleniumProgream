package testngProgram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void sample() {
		String ExpectedResult ="insta";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		String actualResult=driver.getTitle();
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, ExpectedResult);
		driver.close();
}
}

