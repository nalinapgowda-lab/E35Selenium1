package testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class EnabledPro {
	@Test(enabled = false)
	public void hello()
	{
		Reporter.log("hello", true);
	}
	@Test(enabled = true)//default value is true
	public void goodmorning()
	{
		Reporter.log("goodmorning", true);
	}
	@Test
	public void goodevening()
	{
		Reporter.log("goodevening", true);
	}
	@Test
	public void goodnight()
	{
		Reporter.log("goodnight", true);
	}

}
