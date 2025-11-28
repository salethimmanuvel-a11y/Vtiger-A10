package GenericeUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.ReportStats;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener {

	JavaUtility jUtil= new JavaUtility();
	String dataTimeStamp = jUtil.getCalendarDetails("DD-MM-YYYY hh-mm-ss");
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+ "Test Method Started");
		Reporter.log(methodname+ "Test Method Started");
		
		//Logging every test methods in the Extent Report
		test =reports.createTest(methodname);
		 
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+ "Test Method Successfully Executed");
		
		Reporter.log(methodName+ "Test Method Successfully Executed");
		//loggin the status as pass for test method passed
		test.log(Status.PASS, methodName+"Test method successfully excuted");
	}

	@Override
	public void onTestFailure(ITestResult result) {
	
		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+ "Test Method Failure");
		Reporter.log(methodname+ "Test Method Failure");
		
		//Loggin the status as Fail for the Test method failed
		test.log(Status.FAIL,methodname+"Test Method Failed");
		
		//Logging the info for test method failed about its Throwable message
		test.log(Status.INFO,result.getThrowable());
		
		//Taking WebPage ScreenShot
		String screenshotname=methodname+"-"+dataTimeStamp;
		SeleniumUtility sUtil=new SeleniumUtility();
		
		try {
			sUtil.getWebpageScreenshot(BaseClass.sDriver, screenshotname);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void onTestSkipped(ITestResult result) {

		String methodname=result.getMethod().getMethodName();
		System.out.println(methodname+ "Test Method Skipped");
		
		Reporter.log(methodname+ "Test Method Skipped");
		//Loggin the Status as Ship for the test method Skipped
		test.log(Status.SKIP,methodname+"Test Method Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		
		System.out.println("Suite execution started");
		
		//Configuration of Extent Reports
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\ExtendReporter\\report-"+dataTimeStamp+".html");
		reporter.config().setDocumentTitle("Qa Reporter");
		reporter.config().setReportName("VTiger Reporter");
		reporter.config().setTheme(Theme.STANDARD);
		
		//Generate an empty report and add system info
		reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL", "http://localhost:8888");
		reports.setSystemInfo("Base OS", "Windows");
		reports.setSystemInfo("Base browser", "Chrome");
		reports.setSystemInfo("Test Engineer", "Immanuvel");
		
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}
	
	
	
	

}
