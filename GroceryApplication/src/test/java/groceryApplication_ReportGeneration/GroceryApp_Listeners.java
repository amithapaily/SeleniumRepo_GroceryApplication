package groceryApplication_ReportGeneration;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import groceryApplication_Utilities.GroceryApp_ExtentReportUtilities;

public class GroceryApp_Listeners implements ITestListener
{
//GroceryApp_ExtentReportUtilities class is configured in this GroceryApp_Listeners class. 
		ExtentTest test;// ExtentTest is a class in extent reports which is used to create test cases in the report.
		ExtentReports extent = GroceryApp_ExtentReportUtilities.createExtentReports();// createExtentReports() is a method in the GroceryApp_ExtentReportUtilities class which returns an instance of ExtentReports.
		ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();

// all below methods are the methods inside the ITestListener interface which are overridden in this class to provide custom implementation for each method.
		
		public void onTestStart(ITestResult result) //fetches the name of the test method which is currently executing and creates a test case in the extent report with that name.
		{
			ITestListener.super.onTestStart(result);
			test = extent.createTest(result.getMethod().getMethodName());
			extentTest.set(test);
		}

		public void onTestSuccess(ITestResult result)// invokes when our test case is passed and logs the status of the test case as "PASS" in the extent report.
		{

			ITestListener.super.onTestSuccess(result);
			extentTest.get().log(Status.PASS, "Test Passed");

		}

		public void onTestFailure(ITestResult result) // invokes when our test case is failed and logs the status of the test case as "FAIL" in the extent report.
		{

			ITestListener.super.onTestFailure(result);

			extentTest.get().log(Status.FAIL, "Test Failed");
			extentTest.get().fail(result.getThrowable());

			WebDriver driver = null;

			String testMethodName = result.getMethod().getMethodName();

			try {

				driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
				} 
			catch (IllegalArgumentException e) {

				e.printStackTrace();// printStackTrace() method is used to print the exceptions into our report.
				} 
			catch (IllegalAccessException e) {

				e.printStackTrace();
				} 
			catch (NoSuchFieldException e) {

				e.printStackTrace();
				} 
			catch (SecurityException e) {

				e.printStackTrace();
				}
		try {
				driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
			} 
		catch (Exception e) {
			}
		}

		public void onTestSkipped(ITestResult result) 
		{

			ITestListener.super.onTestSkipped(result);
			extentTest.get().log(Status.SKIP, "Test Skipped");
			String testMethodName = result.getMethod().getMethodName();
		}

		public void onTestFailedButWithinSuccessPercentage(ITestResult result)
		{

			ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
		}

		public void onTestFailedWithTimeout(ITestResult result) 
		{

			ITestListener.super.onTestFailedWithTimeout(result);
		}

		public void onStart(ITestContext context)// invokes when our test starts and creates a test case in the extent report with the name of the test method which is currently executing.
		{

			ITestListener.super.onStart(context);
		}

		public void onFinish(ITestContext context)// invokes when all the test cases are executed and flushes the extent report to write the test cases in the report.
		{

			ITestListener.super.onFinish(context);
			extent.flush();// flush() method is used to log all the fetched datas correctly in the extent report. 
		}
}
