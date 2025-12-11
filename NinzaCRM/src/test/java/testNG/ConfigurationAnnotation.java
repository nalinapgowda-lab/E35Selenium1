package testNG;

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

public class ConfigurationAnnotation {
	@Test
	public void testcase() {
		Reporter.log("hello", true);

	}

	@Test
	public void testcase1() {
		Reporter.log("hello hello", true);
	}

	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("DB connection", true);
	}

	@AfterSuite
	public void afterSuite() {
		Reporter.log(" closing DB connection", true);
	}

	@BeforeTest
	public void beforeTest() {
		Reporter.log("used for parallel exceution", true);
	}

	@AfterTest
	public void afterTest() {
		Reporter.log("parallel execution", true);
	}

	@BeforeClass
	public void beforeClass() {
		Reporter.log("Launching browser", true);
	}
	@AfterClass
	public void afterClass()
	{
		Reporter.log("closing the browser", true);
	}
	@BeforeMethod
	public void beforeMethod()
	{
		Reporter.log("Login", true);
	}
	@AfterMethod
	public void afterMethod()
	{
		Reporter.log("Logout", true);
	}
	

}
