package groceryApplication_Base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
//import org.openqa.selenium.safari.SafariDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import groceryApplication_Utilities.GroceryApp_ScreenshotUtilities;

public class GroceryApp_Base 
{
	public WebDriver driver;


	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	public void initializeBrowser(String browser)
	{
		if(browser.equalsIgnoreCase("Chrome"))
			{
				driver=new ChromeDriver();//to open Chrome browser
			}
		else if(browser.equalsIgnoreCase("Firefox"))
			{
				driver=new FirefoxDriver();
			}
		else if(browser.equalsIgnoreCase("Safari"))
			{
				driver=new SafariDriver();
			}
		else if(browser.equalsIgnoreCase("Edge"))
			{
				driver=new EdgeDriver();
			}
		
//		driver=new SafariDriver();//to open Safari browser
		driver.get("https://groceryapp.uniqassosiates.com/admin/login");//to open the url
		driver.manage().window().maximize();//to maximize the browser window.
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));//implicit wait
	}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException //ITestResult is an interface which is used to get the result of the test case. It is used to get the status of the test case whether it is pass or fail.It is usd to manage the lifeccle of a testcase.
	{
		if (itestresult.getStatus() == ITestResult.FAILURE) // to check if the test case is failed or not. If it is failed, then take the screenshot of the failed test case.
		{
			GroceryApp_ScreenshotUtilities screenshotutility = new GroceryApp_ScreenshotUtilities();//create an object of the GroceryApp_ScreenshotUtilities class to call the getScreenshot method.
			screenshotutility.getScreenshot(driver, itestresult.getName());//call the getScreenshot method to take the screenshot of the failed test case. itestresult.getName() is used to get the name of the failed test case. This is used to create a unique name for the screenshot file by appending the failed test case name and timestamp to the file name. The screenshot file will be saved in the OutputScreenShot folder in the project directory.
		}
		// driver.close();
		 driver.quit();
	}
}	


