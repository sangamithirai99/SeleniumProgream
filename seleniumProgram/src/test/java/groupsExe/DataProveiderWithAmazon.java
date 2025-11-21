package groupsExe;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProveiderWithAmazon {
	@Test(dataProvider = "productDetails", groups = "smoke")
	public void amazon(String name, String model) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys(name);
		driver.findElement(By.xpath("//div[@class='nav-right']")).click();
		WebElement price = driver.findElement(By
				.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']/../../../..//span[@class='a-price-whole']"));
		System.out.println(price.getText());
		WebElement price2 = driver.findElement(
				By.xpath("//span[contains(text(),'iPhone 16 128 GB')]/../../../../..//span[@class='a-price-whole']"));
		System.out.println(price2.getText());
		Thread.sleep(2000);
		driver.close();

	}

	@DataProvider
	public Object[][] productDetails() throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream("./src\\test\\resources\\excelAdvSelenium.xlsx");
		Workbook wb = WorkbookFactory.create(file);
		Sheet sh = wb.getSheet("Sheet5");
		int rowcount = sh.getLastRowNum();
		Object[][] obj = new Object[rowcount][2];
		for (int i = 0; i < rowcount; i++) {
			obj[i][0] = sh.getRow(i + 1).getCell(0).getStringCellValue();
			obj[i][1] = sh.getRow(i + 1).getCell(1).getStringCellValue();
		}

		return obj;
	}
}