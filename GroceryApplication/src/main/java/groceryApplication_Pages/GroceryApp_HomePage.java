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
	public void clickAdminIcon()
	{
		AdminIcon.click();
	}
	
	@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")WebElement LogoutButton;
	public void clickLogoutButton()
	{
		LogoutButton.click();
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[8]")WebElement ManageDeliveryBoyLink;
	public void clickManageDeliveryBoyLink()
	{
		ManageDeliveryBoyLink.click();
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[4]")WebElement ManageProductsLink;
	public void clickManageProductsLink()
	{
		ManageProductsLink.click();
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[2]")WebElement AdminUsersLink;
	public void clickAdminUsersLink()
	{
		AdminUsersLink.click();
	}
	
	@FindBy(xpath="(//a[contains(text(),'More info')])[1]")WebElement ManagePagesLink;
	public void clickManagePagesLink()
	{
		ManagePagesLink.click();
	}
}
