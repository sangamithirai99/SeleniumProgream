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

public class dataProviderFlipkartMam {
		
		@Test (dataProvider = "searchdetails")
		
		public void search(String product,String device,String price)
		{
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get("https://www.flipkart.com/");
			driver.findElement(By.name("q")).sendKeys(product);
			driver.findElement(By.xpath("//button[@type='submit']")).click();			
			String price1 = driver.findElement(By.xpath("//div[text()='"+device+"']/../..//div[2]/div/div[1]/div[contains(text(),'"+price+"')]")).getText();
			System.out.println(device+ ":" + price1);
			driver.close();
			
		}
		
		@DataProvider
		public Object[][] searchdetails() throws EncryptedDocumentException, IOException
		{
			FileInputStream fis = new FileInputStream("./src\\test\\resources\\dataproviderex.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			Sheet sh = wb.getSheet("Sheet2");
			int rowcount = sh.getLastRowNum();
			Object[][] objarr = new Object[rowcount][3];
			for(int i=0;i<rowcount;i++)
			{
				objarr[i][0] = sh.getRow(i+1).getCell(0).getStringCellValue();
				objarr[i][1] = sh.getRow(i+1).getCell(1).getStringCellValue();
				objarr[i][2] = sh.getRow(i+1).getCell(2).getStringCellValue();
				
			}
			return objarr;
		}

	}  

