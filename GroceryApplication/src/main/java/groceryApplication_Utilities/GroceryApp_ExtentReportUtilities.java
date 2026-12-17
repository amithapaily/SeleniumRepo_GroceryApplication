package groceryApplication_Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class GroceryApp_ExtentReportUtilities 
{
	public static final ExtentReports extentReports = new ExtentReports();// static instance of extent reports that can
	// be shared across the application

	public synchronized static ExtentReports createExtentReports() //Here "ExtentReports" is the return type of the method and "createExtentReports" is the method name
	{
		/*Here "./" is used to obtain our projects's local path.
		 "extent-repots is the folder name in which the report should be saved.
		 extent-report.html is the name of the html report.*/
		ExtentSparkReporter reporter = new ExtentSparkReporter("./extent-reports/extent-report.html");
		//report name is the title of the report which will be displayed in the report header
		reporter.config().setReportName("7RMartSupermarketProject");
		extentReports.attachReporter(reporter);// attach the reporter to the extent reports instance.
		extentReports.setSystemInfo("Organization", "Obsqura");// provides context of the report
		extentReports.setSystemInfo("Name", " Amitha"); // provides context of the report
		extentReports.setSystemInfo("member", "IT Quality assurance Tester");// provides context of the report
		return extentReports;// returns the extent reports instance to the caller method
	}

}
