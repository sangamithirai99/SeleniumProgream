package genericUtility;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webDriverUtility {
	
		public void threadSleep(WebDriver driver) throws InterruptedException {
			Thread.sleep(3000);
		}
		public void waitforPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		}
		
		public void waitForVisibilityOfElement(WebDriver driver,WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		}
		public void toMaximize(WebDriver driver) {
			driver.manage().window().maximize();
			
		}
		public void switchToFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
		}
		public void switchToFrame(WebDriver driver, String nameorid) {
		driver.switchTo().frame(nameorid);
		}
		public void switchToFrame(WebDriver driver, WebElement Framelement) {
		driver.switchTo().frame(Framelement);
		}
		public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
		}
		public void select(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
		}
		public void select(String text, WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
		}
		public void switchToAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
		}
		public void switchToAlertAnddismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
		}
		public String switchToAlertAndGetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
		}
		public void switchToAlertAndSendkeys(WebDriver driver,String text) {
		driver.switchTo().alert().sendKeys(text);
		}
		public void mouseHoverOnWebelement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
		}
		public void ClickOnWebelement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver); 
		act.moveToElement(element).click().perform();
		}
		public void switchToWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> allwindowId = driver.getWindowHandles();
		allwindowId.remove(parent);
		for(String id:allwindowId) {
		driver.switchTo().window(id);
		}
		}
		public void DoubleClickOnWebelement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
		}
		public void RightClickOnWebelement(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick().perform();
		}
		public void passInput(WebDriver driver,WebElement element,String text) {
		Actions act = new Actions(driver);
		act.click(element).sendKeys(text).perform();
		}
//		public void takesScreenshot(WebDriver driver,String filename)throws IOException {
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File perm=new File("S:\\\\selenium notes\\\\AdvanceSelenium\\\\screenshot\\\\test.png");
//		FileHandler.copy(temp, perm);
//		}
		public void toScrollby(WebDriver driver,int x,int y) {
		JavascriptExecutor jse=(JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy("+x+","+y+")");
		}

		
				
		
	}
