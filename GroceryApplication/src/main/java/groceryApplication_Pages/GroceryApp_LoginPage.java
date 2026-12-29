package groceryApplication_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import groceryApplication_Utilities.GroceryApp_WaitUtilities;

public class GroceryApp_LoginPage 
{
	public WebDriver driver; // global variable for driver
	GroceryApp_WaitUtilities wait=new GroceryApp_WaitUtilities();//creating object reference for WaitUtilities class.
	
	public GroceryApp_LoginPage (WebDriver driver)//using constructor to initialize the driver
	{
		this.driver=driver;// to initialize the driver
		PageFactory.initElements(driver,this);// to initialize the elements of the page
	}
	
	@FindBy(name="username")WebElement userName;
	public GroceryApp_LoginPage enterUserName(String usernameValue)
	{
		userName.sendKeys(usernameValue);
		return this;
	}
	@FindBy(name="password")WebElement password;
	public GroceryApp_LoginPage enterPassword(String passwordValue)
	{
		password.sendKeys(passwordValue);
		return this;
	}
	@FindBy(xpath="//button[@class='btn btn-dark btn-block']")WebElement loginButton;
	public GroceryApp_HomePage clickLoginButton()
	{
		wait.waitUntilElementToBeClickable(driver, loginButton);
		loginButton.click();
		return new GroceryApp_HomePage(driver);
	}
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement loginPageTitle;
	public String getLoginPageTitle()
	{
		return loginPageTitle.getText();
	}
	@FindBy(linkText="Dashboard")WebElement dashboard;
	public boolean verifyDashboardIsDisplayed()
	{
		return dashboard.isDisplayed();
		
	}
	
}
