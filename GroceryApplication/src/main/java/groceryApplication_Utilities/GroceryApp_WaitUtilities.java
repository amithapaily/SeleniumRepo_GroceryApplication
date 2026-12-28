package groceryApplication_Utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GroceryApp_WaitUtilities 
{
	public static int EXPLICITWAIT=5;
	
	//wait until element to click appears
	public void waitUntilElementToBeClickable(WebDriver driver, WebElement element) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));
		wait.until(ExpectedConditions.elementToBeClickable(element)); 
	}
	
	//wait until alert is displayed
	public void waitUntilAlertIsPresent(WebDriver driver) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));
		wait.until(ExpectedConditions.alertIsPresent()); 
	}
	
	//wait until element to select appears
	public void waitUntilElementToBeSelected(WebDriver driver, WebElement element) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT ));
		wait.until(ExpectedConditions.elementToBeSelected(element)); 
	}
	
	// Wait until element is visible
	public void waitUntilElementIsVisible(WebDriver driver, WebElement element)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Wait until element is invisible
	public void waitUntilElementIsInvisible(WebDriver driver, WebElement element)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.invisibilityOf(element));
	}

	// Wait until URL contains expected text
	public void waitUntilURLContains(WebDriver driver, String url)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.urlContains(url));
	}

	// Wait until title contains expected text
	public void waitUntilTitleContains(WebDriver driver, String title)
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICITWAIT));
	    wait.until(ExpectedConditions.titleContains(title));
	}	
}
