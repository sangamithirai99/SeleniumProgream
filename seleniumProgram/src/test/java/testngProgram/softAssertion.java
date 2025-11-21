package testngProgram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softAssertion {
	@Test
	public void sample() {
		String ExpectedResult ="insta";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/accounts/login/?hl=en");
		String actualResult=driver.getTitle();
		System.out.println(actualResult);
		SoftAssert soft=new SoftAssert();
		soft.assertEquals(actualResult, ExpectedResult);
		System.out.println("step1");
		soft.assertAll();
		driver.close();
	}
}