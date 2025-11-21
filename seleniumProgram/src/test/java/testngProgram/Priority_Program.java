package testngProgram;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority_Program {
    @Test(priority = 1)
	public void createAccount() {

		Reporter.log("account created", true);
	}
    @Test(priority = -2)
	public void updateAccount() {

		Reporter.log("updated ", true);
	}
    @Test(priority = 3)
	public void deleteAccount() {

		Reporter.log("deleted", true);
	}

}
