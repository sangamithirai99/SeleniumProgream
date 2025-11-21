package testngProgram;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class configurationProgram {

	@Test
	public void testcase() {
		Reporter.log("testcase execution",true);
	}
	@Test
	public void testcase2() {
		Reporter.log("testcase1 execution",true);
	}
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("establish of database = beforesuite",true);
	}
	@AfterSuite
	public void aftersuite() {
		Reporter.log("closing of database = aftersuite",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("used for parallel test = beforetest",true);
	}
	@AfterTest
	public void aftertest () {
		Reporter.log("used for parallel test = aftersuite",true);
	}
	@BeforeClass
	public void beforeclass() {
		Reporter.log("launching the browser = beforeclass",true);
	}
	@AfterClass
	public void afterclass() {
		Reporter.log("closing the browser = afterclass",true);
	}
	@BeforeMethod
	public void beforemethod() {
		Reporter.log("login the application = beforemethod",true);
	}
	@AfterMethod
	public void aftermethod() {
		Reporter.log("logout the application = aftermethod",true);
	}
}
