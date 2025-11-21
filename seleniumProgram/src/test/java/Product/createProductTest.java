package Product;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Listener.ListenerImplementation;
import POM.HomePage;
import POM.ProductPage;
import config.BaseClass;
@Listeners(ListenerImplementation.class)
public class createProductTest extends BaseClass {
	@Test
	public void CreateProductWithMandatoryDetailsTest()
			throws EncryptedDocumentException, IOException, InterruptedException {
		// product
		HomePage hp = new HomePage(driver);
		hp.getProducts().click();
		ProductPage pp = new ProductPage(driver);
		pp.getAddProduct().click();

		String Product_Name = elib.toReadDataFromExcel("Sheet3", 1, 0);
		String Category = elib.toReadDataFromExcel("Sheet3", 1, 1);
		String Quantity = elib.toReadDataFromExcel("Sheet3", 1, 2);
		String PricePerUnit = elib.toReadDataFromExcel("Sheet3", 1, 3);
		String Vendor = elib.toReadDataFromExcel("Sheet3", 1, 4);

		pp.getProductName().sendKeys(Product_Name + jlib.getRandomAlphabets());
		wlib.threadSleep(driver);
		WebElement category = pp.getProductCategory();
		category.sendKeys(Category);
		WebElement quant = pp.getQuantity();
		quant.clear();
		quant.sendKeys(Quantity);
		WebElement unit = pp.getPricePerUnit();
		unit.clear();
		unit.sendKeys(PricePerUnit);
		WebElement ven = pp.getVendorId();
		ven.sendKeys(Vendor);
		pp.getAdd().click();

		WebElement toastmsg = hp.getToastMsg();
		wlib.waitForVisibilityOfElement(driver, toastmsg);
		String msg = toastmsg.getText();

		wlib.waitforPageToLoad(driver);
		Assert.assertEquals(msg,"Product"+Product_Name+"Successfully Added");
	}

}
