package groceryApplication_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GroceryApp_HomePage 
{
public WebDriver driver; // global variable for driver
	
	public GroceryApp_HomePage (WebDriver driver)//using constructor to initialize the driver
	{
		this.driver=driver;// to initialize the driver
		PageFactory.initElements(driver,this);// to initialize the elements of the page
	}
//	@FindBy(xpath="//li[@class='nav-item dropdown']")WebElement AdminIcon;
	@FindBy(linkText="Admin")WebElement AdminIcon;
	public GroceryApp_HomePage clickAdminIcon()
	{
		AdminIcon.click();
		return this;
	}
	
	@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")WebElement LogoutButton;
	public GroceryApp_LoginPage clickLogoutButton()
	{
		LogoutButton.click();
		return new GroceryApp_LoginPage(driver);
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[8]")WebElement ManageDeliveryBoyLink;
	public GroceryApp_ManageDeliveryBoyPage clickManageDeliveryBoyLink()
	{
		ManageDeliveryBoyLink.click();
		return new GroceryApp_ManageDeliveryBoyPage(driver);
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[4]")WebElement ManageProductsLink;
	public groceryApp_ManageProductsPage clickManageProductsLink()
	{
		ManageProductsLink.click();
		return new groceryApp_ManageProductsPage(driver);
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[2]")WebElement AdminUsersLink;
	public GroceryApp_AdminUsersPage clickAdminUsersLink()
	{
		AdminUsersLink.click();
		return new GroceryApp_AdminUsersPage(driver);
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[1]")WebElement ManagePagesLink;
	public GroceryApp_ManagePagesPage clickManagePagesLink()
	{
		ManagePagesLink.click();
		return new GroceryApp_ManagePagesPage(driver);
	}
}
