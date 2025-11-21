package testngProgram;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabled {
	@Test(enabled=false)
	public void zepto() {
		
		Reporter.log("helo zep");
	}
	@Test
	public void blinkit() {
		
		Reporter.log("helo blink");
	}
	@Test
	public void instamart() {
		
		Reporter.log("helo insta");
	}
	@Test
	public void jiomart() {
		
		Reporter.log("helo jio");
	}
}
