package testngProgram;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderWithExcel {
	@Test(dataProvider="loginDetails")
	public void ninjalogin(String un,String pwd) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("http://49.249.28.218:8098/");	
		driver.findElement(By.id("username")).sendKeys(un);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(pwd);
		Thread.sleep(2000);
		driver.close();
	}
@DataProvider
public Object[][] loginDetails() throws EncryptedDocumentException, IOException{
	FileInputStream file=new FileInputStream("./src\\test\\resources\\excelAdvSelenium.xlsx");
	Workbook wb=WorkbookFactory.create(file);
	Sheet sh = wb.getSheet("Sheet4");
	int rowcount = sh.getLastRowNum();
	Object[][] obj=new Object[rowcount][2];
	for(int i=0;i<rowcount;i++) {
		obj[i][0]=sh.getRow(i+1).getCell(0).getStringCellValue();
		obj[i][1]=sh.getRow(i+1).getCell(1).getStringCellValue();
	}
	
	return obj;
}
}
