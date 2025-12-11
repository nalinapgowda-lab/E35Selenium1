package listner;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListnerImplimentation implements ITestListener,ISuiteListener {
	ExtentReports report;
	 ExtentTest test;
	
	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("Execution Started",true);
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, result.getMethod().getMethodName()+" execution started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("Execution Completed Successfully",true);	
		test.log(Status.PASS, result.getMethod().getMethodName()+" execution completed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcaseName = result.getMethod().getMethodName();
		test.log(Status.FAIL, result.getMethod().getMethodName()+" execution failed");
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		TakesScreenshot ts = (TakesScreenshot)BaseClass.sdriver;
		String ssFile = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(ssFile, testcaseName+newdate);
//		File perm = new File("./ScreenShots/Ninza_"+newdate+".jpg");
//		try {
//			FileHandler.copy(temp, perm);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	Reporter.log("Execution Skipped",true);
	test.log(Status.SKIP, result.getMethod().getMethodName()+" execution skipped");
		
	}
	
	@Override
	public void onStart(ISuite suite) {
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./Report/Ninza_"+newdate+".html");
		spark.config().setDocumentTitle("Reports");
		spark.config().setReportName("CRMNinza");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "windows");
		report.setSystemInfo("browser", "chrome");
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}

}
