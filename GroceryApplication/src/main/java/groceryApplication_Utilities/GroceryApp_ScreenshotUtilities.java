package groceryApplication_Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class GroceryApp_ScreenshotUtilities 
{
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {//failedTestCase variable is used to fetch the name of the failed test case 

		TakesScreenshot scrShot = (TakesScreenshot) driver;//casting
		// TakeScheenshot is an interface. so we can't create object for interface. So we can pass driver using casting 
		
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE);// captured screenshot file is temporarily stored in screenShot variable. OutputType is an interface which is used to define the output type of the screenshot. Here we are using FILE as output type.

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());// to get the current date and time in the specified format. This is used to create a unique name for the screenshot file.

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");//create file in directory. helps to get the project's local path from the system automatically. This is used to create a folder named OutputScreenShot in the project directory to store the screenshot files.
		if (!f1.exists()) {// check if the folder already exists or not. If it doesn't exist, then create the folder.

		f1.mkdirs();// create the folder if it doesn't exist. This is used to create the OutputScreenShot folder in the project directory to store the screenshot files.
		}
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + 
		timeStamp + ".png";// create the destination path for the screenshot file. This is used to create a unique name for the screenshot file by appending the failed test case name and timestamp to the file name. The screenshot file will be saved in the OutputScreenShot folder in the project directory.
		// String destination = f1.getPath() + "//" + failedTestCase + timeStamp +
		// ".png";

		File finalDestination = new File(destination);// create a new file in the destination path. This is used to create a new file in the OutputScreenShot folder in the project directory to store the screenshot file.
		FileHandler.copy(screenShot, finalDestination);// copy the screenshot file to the destination path. This is used to copy the captured screenshot file to the OutputScreenShot folder in the project directory.
		}
}
