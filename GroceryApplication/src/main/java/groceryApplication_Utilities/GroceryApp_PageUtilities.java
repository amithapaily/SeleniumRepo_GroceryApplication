package groceryApplication_Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class GroceryApp_PageUtilities 
{
	// Select drop down using value
	public void selectFromDropDownWithValue(WebElement element, String value) 
	{
		Select object = new Select(element);
		object.selectByValue(value);
	}
	
	// Select drop down using index
	public void selectFromDropDownWithIndex(WebElement element, int value) 
	{
		Select object = new Select(element);
		object.selectByIndex(value);
	}
	
	// Select drop down using visible text
	public void selectFromDropDownWithVisibleText(WebElement element, String value) 
	{
		Select object = new Select(element);
		object.selectByVisibleText(value);
	}
	
	// Click using JavaScript Executor
    public void clickWithJavaScriptExecutor(WebDriver driver, WebElement element)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    // Scroll using JavaScript Executor
    public void scrollWithJavaScriptExecutor(WebDriver driver, WebElement element)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    // Verify right click
    public void verifyRightClick(WebElement element, WebDriver driver)
    {
        Actions action = new Actions(driver);
        action.contextClick(element).build().perform();
    }

    // Verify double click
    public void verifyDoubleClick(WebElement element, WebDriver driver)
    {
        Actions action = new Actions(driver);
        action.doubleClick(element).build().perform();
    }

    // Verify mouse hover
    public void verifyMouseHover(WebElement element, WebDriver driver)
    {
        Actions action = new Actions(driver);
        action.moveToElement(element).build().perform();
    }

    // Drag and Drop
    public void verifyDragAndDrop(WebElement source, WebElement target, WebDriver driver)
    {
        Actions action = new Actions(driver);
        action.dragAndDrop(source, target).build().perform();
    }
}

