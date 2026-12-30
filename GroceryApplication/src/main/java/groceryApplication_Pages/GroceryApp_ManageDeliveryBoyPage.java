package groceryApplication_Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GroceryApp_ManageDeliveryBoyPage 
{
	public WebDriver driver;
	
	public GroceryApp_ManageDeliveryBoyPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement NewButton;
	public GroceryApp_ManageDeliveryBoyPage clickNewButton()
	{
		NewButton.click();
		return this;
	}
	@FindBy(id="name")WebElement DeliveryBoyNameTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterNewDeliveryBoyName(String newDeliveryBoyName)
	{
		DeliveryBoyNameTextBox.sendKeys(newDeliveryBoyName);
		return this;
	}
	@FindBy(id="email")WebElement DeliveryBoyEmailTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterNewDeliveryBoyEmail(String newDeliveryBoyEmail)
	{
		DeliveryBoyEmailTextBox.sendKeys(newDeliveryBoyEmail);
		return this;
	}
	@FindBy(id="phone")WebElement DeliveryBoyPhoneTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterNewDeliveryBoyPhone(String newDeliveryBoyPhone)
	{
		DeliveryBoyPhoneTextBox.sendKeys(newDeliveryBoyPhone);
		return this;
	}
	@FindBy(id="address")WebElement DeliveryBoyAddressTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterNewDeliveryBoyAddress(String newDeliveryBoyAddress)
	{
		DeliveryBoyAddressTextBox.sendKeys(newDeliveryBoyAddress);
		return this;
	}
	@FindBy(id="username")WebElement DeliveryBoyUsernameTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterNewDeliveryBoyUsername(String newDeliveryBoyUsername)
	{
		DeliveryBoyUsernameTextBox.sendKeys(newDeliveryBoyUsername);
		return this;
	}
	@FindBy(id="password")WebElement DeliveryBoyPasswordTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterNewDeliveryBoyPassword(String newDeliveryBoyPassword)
	{
		DeliveryBoyPasswordTextBox.sendKeys(newDeliveryBoyPassword);
		return this;
	}
	@FindBy(xpath="//button[@Type='submit']")WebElement SaveButton;
	public GroceryApp_ManageDeliveryBoyPage clickSaveButton()
	{
		SaveButton.click();
		return this;
	}
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement DeliveryBoyCreatedSuccessfullyMessage;
	public boolean verifyDeliveryBoyCreatedSuccessfullyMessageIsDisplayed()
	{
		return DeliveryBoyCreatedSuccessfullyMessage.isDisplayed();
	}
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
	public GroceryApp_ManageDeliveryBoyPage clickSearchButton()
	{
		SearchButton.click();
		return this;
	}
	@FindBy(id="un")WebElement SearchDeliveryBoyNameTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterSearchDeliveryBoyName(String searchDeliveryBoyName)
	{
		SearchDeliveryBoyNameTextBox.sendKeys(searchDeliveryBoyName);
		return this;
	}
	@FindBy(id="ut")WebElement SearchDeliveryBoyEmailTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterSearchDeliveryBoyEmail(String searchDeliveryBoyEmail)
	{
		SearchDeliveryBoyEmailTextBox.sendKeys(searchDeliveryBoyEmail);
		return this;
	}
	@FindBy(id="ph")WebElement SearchDeliveryBoyPhoneTextBox;
	public GroceryApp_ManageDeliveryBoyPage enterSearchDeliveryBoyPhone(String searchDeliveryBoyPhone)
	{
		SearchDeliveryBoyPhoneTextBox.sendKeys(searchDeliveryBoyPhone);
		return this;
	}
	@FindBy(xpath="//button[@type=\"submit\"]")WebElement SearchSubmitButton;
	public GroceryApp_ManageDeliveryBoyPage clickSearchSubmitButton()
	{
		SearchSubmitButton.click();
		return this;
	}
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement DeliveryBoyNameFromSearchResults;
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[2]")WebElement DeliveryBoyEmailFromSearchResults;
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[3]")WebElement DeliveryBoyPhoneFromSearchResults;
	public String getDeliveryBoyNameFromSearchResults()
	{
		return DeliveryBoyNameFromSearchResults.getText();
	}
	public String getDeliveryBoyEmailFromSearchResults()
	{
		return DeliveryBoyEmailFromSearchResults.getText();
	}
	public String getDeliveryBoyPhoneFromSearchResults()
	{
		return DeliveryBoyPhoneFromSearchResults.getText();
	}
}
