package testngProgram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderProgram {
	@Test(dataProvider="loginDetails")
	public void login(String un,String pwd) {
		
		WebDriver driver= new ChromeDriver();
		System.out.println(un +"=="+pwd);
		driver.close();
	}
	
	@DataProvider
	public Object[][] loginDetails(){
		
	Object[][] obj=new Object[3][2];
	obj[0][0]="Srini";
	obj[0][1]="Srini@123";
	
	obj[1][0]="sangu";
	obj[1][1]="Sangu@1234";
	
	obj[2][0]="harshu";
	obj[2][1]="Harshiv@12345";
	return obj;
	
	
	}
}
