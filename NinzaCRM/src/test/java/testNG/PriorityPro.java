package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class PriorityPro {
	
	@Test(priority = -1)
	public void createAccount()
	{
		Reporter.log("createAccount", true);
	}
	@Test(priority = 0)
	public void updateAccount()
	{
		Reporter.log("updateAccount", true);
	}
	@Test(priority = 1)
	public void deleteAccount()
	{
		Reporter.log("deleteAccount", true);
	}
}
