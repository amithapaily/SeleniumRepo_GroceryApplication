package groceryApplication_Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GroceryApp_ManagePagesPage 
{
public WebDriver driver; // global variable for driver
	
	public GroceryApp_ManagePagesPage (WebDriver driver)//using constructor to initialize the driver
	{
		this.driver=driver;// to initialize the driver
		PageFactory.initElements(driver,this);// to initialize the elements of the page
	}
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement NewButton;
	public GroceryApp_ManagePagesPage clickNewButton()
	{
		NewButton.click();
		return this;
	}
	
	@FindBy(id="title")WebElement TitleTextField;
	public GroceryApp_ManagePagesPage enterTitleOfPage(String pageTitle)
	{
		TitleTextField.sendKeys(pageTitle);
		return this;
	}
	
	@FindBy(xpath="//div[@class='note-editable card-block' and @role='textbox']")WebElement DescriptionTextField;
	public GroceryApp_ManagePagesPage enterDescription(String pageDescription)
	{
		DescriptionTextField.sendKeys(pageDescription);
		return this;
	}
	
	@FindBy(id="page")WebElement PageTextField;
	public GroceryApp_ManagePagesPage enterPageName(String pageName)
	{
		PageTextField.sendKeys(pageName);
		return this;
	}
	
	@FindBy(xpath="//button[@Type='submit' and contains(text(),'Save')]")WebElement SaveButton;
	public GroceryApp_ManagePagesPage clickSaveButton()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", SaveButton);
	    js.executeScript("arguments[0].click();", SaveButton);
//		SaveButton.click();
	    return this;
	}
	
	public String getCurrentUrl()
	{
        return driver.getCurrentUrl();
    }
	
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
	public GroceryApp_ManagePagesPage clickSearchButton()
	{
		SearchButton.click();
		return this;
	}
	
	@FindBy(xpath="//input[@placeholder='Title']")WebElement SearchTitleTextField;
	public GroceryApp_ManagePagesPage enterSearchTitle(String searchTitle)
	{
		SearchTitleTextField.sendKeys(searchTitle);
		return this;
	}
	
	@FindBy(xpath="//button[@type='submit' and contains(text(),'Search')]")WebElement SearchSubmitButton;
	public GroceryApp_ManagePagesPage clickSearchSubmitButton()
	{
		SearchSubmitButton.click();
		return this;
	} 
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement PageTitleFromSearchResults;
	public String getPageTitleFromSearchResults()
	{
		return PageTitleFromSearchResults.getText();
	}
	
}


