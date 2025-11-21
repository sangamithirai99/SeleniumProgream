
package groupsExe;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo {
	@Test(groups ="regression")
	public void zepto() {
		
		Reporter.log("helo zep",true);
	}
	@Test(groups ="smoke")
	public void blinkit() {
		
		Reporter.log("helo blink",true);
	}
	@Test(groups ="regression")
	public void instamart() {
		
		Reporter.log("helo insta",true);
	}
	@Test(groups ="smoke")
	public void jiomart() {
		
		Reporter.log("helo jio",true);
	}

}