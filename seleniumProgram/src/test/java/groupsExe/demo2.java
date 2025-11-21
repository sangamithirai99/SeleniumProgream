package groupsExe;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo2 {
	@Test(groups ="smoke")
	public void AA() {
		
		Reporter.log("AA",true);
	}
	@Test
	public void aa() {
		
		Reporter.log("aa",true);
	}@Test
	public void A() {
		
		Reporter.log("A",true);
	}@Test
	public void a() {
		
		Reporter.log("a",true);
	}@Test
	public void AA1() {
		
		Reporter.log("AA1",true);
	}@Test
	public void AA2() {
		
		Reporter.log("AA2",true);
	}
	@Test
	public void aa1() {
		
		Reporter.log("aa1",true);
	}@Test
	public void a1() {
		
		Reporter.log("a1",true);
	}@Test
	public void bb() {
		
		Reporter.log("bb",true);
	}
}
