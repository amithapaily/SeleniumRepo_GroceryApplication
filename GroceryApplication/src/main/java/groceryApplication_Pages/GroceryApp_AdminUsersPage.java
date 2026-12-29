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
		public void clickNewButton()
		{
			NewButton.click();
		}
		
		@FindBy(id="username")WebElement UserNameTextBox;
		public void enterNewUsername(String newAdminUsername)
		{
			UserNameTextBox.sendKeys(newAdminUsername);
		}
		
		@FindBy(id="password")WebElement PasswordTextBox;
		public void enterNewPassword(String newAdminPassword)
		{
			PasswordTextBox.sendKeys(newAdminPassword);
		}
		
		@FindBy(id="user_type")WebElement UserTypeDropDown;
		public void selectUserType(String newAdminUserType)
		{
			pageUtilities.selectFromDropDownWithVisibleText(UserTypeDropDown, newAdminUserType);
			//Select selectUserType=new Select(UserTypeDropDown);
			//selectUserType.selectByVisibleText(newAdminUserType);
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
		public void clickSearchButton()
		{
			SearchButton.click();
		}
		
		@FindBy(id="un")WebElement SearchUsernameTextBox;
		public void enterSearchUsername(String searchUsername)
		{
			SearchUsernameTextBox.sendKeys(searchUsername);
		}
		
		@FindBy(id="ut")WebElement SearchUserTypeDropDown;
		public void selectSearchUserType(String searchUserType)
		{
			pageUtilities.selectFromDropDownWithVisibleText(SearchUserTypeDropDown, searchUserType);
			//Select selectSearchUserType=new Select(SearchUserTypeDropDown);
			//selectSearchUserType.selectByVisibleText(searchUserType);
		}
		
		@FindBy(name="Search")WebElement SearchSubmitButton;
		public void clickSearchSubmitButton()
		{
			SearchSubmitButton.click();
		}
		@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement FirstRowUsername;
		public String getSearchedUsernameFromFirstRow()
		{
			//System.out.println("First Row Username: "+FirstRowUsername.getText());
			return FirstRowUsername.getText();
		}
		
}
