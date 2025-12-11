package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnPro {
	@Test()
	public void createAccount()
	{
		Reporter.log("createAccount", true);
	}
	@Test(dependsOnMethods = "createAccount")
	public void updateAccount()
	{
		Reporter.log("updateAccount", true);
	}
	@Test(dependsOnMethods = {"createAccount","updateAccount"})
	public void deleteAccount()
	{
		Reporter.log("deleteAccount", true);
	}
}
