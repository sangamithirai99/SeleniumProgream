package testngProgram;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class dependsOnMethod {
	 @Test()
		public void createAccount() {

			Reporter.log("account created", true);
		}
	    @Test(dependsOnMethods="createAccount")
		public void updateAccount() {

			Reporter.log("updated ", true);
		}
	    @Test(dependsOnMethods={"createAccount","updateAccount"})
		public void deleteAccount() {

			Reporter.log("deleted", true);
		}
}
