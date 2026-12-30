package groceryApplication_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import groceryApplication_Utilities.GroceryApp_PageUtilities;

public class GroceryApp_AdminUsersPage 
{
	public WebDriver driver; // global variable for driver
	GroceryApp_PageUtilities pageUtilities=new GroceryApp_PageUtilities();
		
		public GroceryApp_AdminUsersPage(WebDriver driver)//using constructor to initialize the driver
		{
			this.driver=driver;// to initialize the driver
			PageFactory.initElements(driver,this);// to initialize the elements of the page
		}
		
		@FindBy(xpath="//a[contains(text(),'New')]")WebElement NewButton;
		public GroceryApp_AdminUsersPage clickNewButton()
		{
			NewButton.click();
			return this;
		}
		
		@FindBy(id="username")WebElement UserNameTextBox;
		public GroceryApp_AdminUsersPage enterNewUsername(String newAdminUsername)
		{
			UserNameTextBox.sendKeys(newAdminUsername);
			return this;
		}
		
		@FindBy(id="password")WebElement PasswordTextBox;
		public GroceryApp_AdminUsersPage enterNewPassword(String newAdminPassword)
		{
			PasswordTextBox.sendKeys(newAdminPassword);
			return this;
		}
		
		@FindBy(id="user_type")WebElement UserTypeDropDown;
		public GroceryApp_AdminUsersPage selectUserType(String newAdminUserType)
		{
//			GroceryApp_PageUtilities.selectFromDropDownWithVisibleText(UserTypeDropDown, newAdminUserType);
			pageUtilities.selectFromDropDownWithVisibleText(UserTypeDropDown, newAdminUserType);
			//Select selectUserType=new Select(UserTypeDropDown);
			//selectUserType.selectByVisibleText(newAdminUserType);
			return this;
		}
		
		@FindBy(name="Create")WebElement SaveButton;
		public void clickSaveButton()
		{
			SaveButton.click();
		}
		
//		@FindBy(xpath="//div[contains(text(),'User Created Successfully')]")WebElement UserCreatedSuccessfullyMessage;
		@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement UserCreatedSuccessfullyMessage;
		public boolean verifyUserCreatedSuccessfullyMessageIsDisplayed()
		{
			return UserCreatedSuccessfullyMessage.isDisplayed();
		}
		
		@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
		public GroceryApp_AdminUsersPage clickSearchButton()
		{
			SearchButton.click();
			return this;
		}
		
		@FindBy(id="un")WebElement SearchUsernameTextBox;
		public GroceryApp_AdminUsersPage enterSearchUsername(String searchUsername)
		{
			SearchUsernameTextBox.sendKeys(searchUsername);
			return this;
		}
		
		@FindBy(id="ut")WebElement SearchUserTypeDropDown;
		public GroceryApp_AdminUsersPage selectSearchUserType(String searchUserType)
		{
			pageUtilities.selectFromDropDownWithVisibleText(SearchUserTypeDropDown, searchUserType);
			//Select selectSearchUserType=new Select(SearchUserTypeDropDown);
			//selectSearchUserType.selectByVisibleText(searchUserType);
			return this;
		}
		
		@FindBy(name="Search")WebElement SearchSubmitButton;
		public GroceryApp_AdminUsersPage clickSearchSubmitButton()
		{
			SearchSubmitButton.click();
			return this;
		}
		@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement FirstRowUsername;
		public String getSearchedUsernameFromFirstRow()
		{
			//System.out.println("First Row Username: "+FirstRowUsername.getText());
			return FirstRowUsername.getText();
		}
		
}
