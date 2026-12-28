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
	public void clickNewButton()
	{
		NewButton.click();
	}
	
	@FindBy(id="title")WebElement TitleTextField;
	public void enterTitleOfPage(String pageTitle)
	{
		TitleTextField.sendKeys(pageTitle);
	}
	
	@FindBy(xpath="//div[@class='note-editable card-block' and @role='textbox']")WebElement DescriptionTextField;
	public void enterDescription(String pageDescription)
	{
		DescriptionTextField.sendKeys(pageDescription);
	}
	
	@FindBy(id="page")WebElement PageTextField;
	public void enterPageName(String pageName)
	{
		PageTextField.sendKeys(pageName);
	}
	
	@FindBy(xpath="//button[@Type='submit' and contains(text(),'Save')]")WebElement SaveButton;
	public void clickSaveButton()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", SaveButton);
	    js.executeScript("arguments[0].click();", SaveButton);
//		SaveButton.click();
	}
	
	public String getCurrentUrl()
	{
        return driver.getCurrentUrl();
    }
	
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
	public void clickSearchButton()
	{
		SearchButton.click();
	}
	
	@FindBy(xpath="//input[@placeholder='Title']")WebElement SearchTitleTextField;
	public void enterSearchTitle(String searchTitle)
	{
		SearchTitleTextField.sendKeys(searchTitle);
	}
	
	@FindBy(xpath="//button[@type='submit' and contains(text(),'Search')]")WebElement SearchSubmitButton;
	public void clickSearchSubmitButton()
	{
		SearchSubmitButton.click();
	} 
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement PageTitleFromSearchResults;
	public String getPageTitleFromSearchResults()
	{
		return PageTitleFromSearchResults.getText();
	}
	
}


