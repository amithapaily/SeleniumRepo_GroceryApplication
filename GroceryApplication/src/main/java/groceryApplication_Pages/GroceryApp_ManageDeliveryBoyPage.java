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
	@FindBy(xpath="(//a[contains(text(),'More info')])[8]")WebElement ManageDeliveryBoyLink;
	public void clickManageDeliveryBoyLink()
	{
		ManageDeliveryBoyLink.click();
	}
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement NewButton;
	public void clickNewButton()
	{
		NewButton.click();
	}
	@FindBy(id="name")WebElement DeliveryBoyNameTextBox;
	public void enterNewDeliveryBoyName(String newDeliveryBoyName)
	{
		DeliveryBoyNameTextBox.sendKeys(newDeliveryBoyName);
	}
	@FindBy(id="email")WebElement DeliveryBoyEmailTextBox;
	public void enterNewDeliveryBoyEmail(String newDeliveryBoyEmail)
	{
		DeliveryBoyEmailTextBox.sendKeys(newDeliveryBoyEmail);
	}
	@FindBy(id="phone")WebElement DeliveryBoyPhoneTextBox;
	public void enterNewDeliveryBoyPhone(String newDeliveryBoyPhone)
	{
		DeliveryBoyPhoneTextBox.sendKeys(newDeliveryBoyPhone);
	}
	@FindBy(id="address")WebElement DeliveryBoyAddressTextBox;
	public void enterNewDeliveryBoyAddress(String newDeliveryBoyAddress)
	{
		DeliveryBoyAddressTextBox.sendKeys(newDeliveryBoyAddress);
	}
	@FindBy(id="username")WebElement DeliveryBoyUsernameTextBox;
	public void enterNewDeliveryBoyUsername(String newDeliveryBoyUsername)
	{
		DeliveryBoyUsernameTextBox.sendKeys(newDeliveryBoyUsername);
	}
	@FindBy(id="password")WebElement DeliveryBoyPasswordTextBox;
	public void enterNewDeliveryBoyPassword(String newDeliveryBoyPassword)
	{
		DeliveryBoyPasswordTextBox.sendKeys(newDeliveryBoyPassword);
	}
	@FindBy(xpath="//button[@Type='submit']")WebElement SaveButton;
	public void clickSaveButton()
	{
		SaveButton.click();
	}
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement DeliveryBoyCreatedSuccessfullyMessage;
	public boolean verifyDeliveryBoyCreatedSuccessfullyMessageIsDisplayed()
	{
		return DeliveryBoyCreatedSuccessfullyMessage.isDisplayed();
	}
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
	public void clickSearchButton()
	{
		SearchButton.click();
	}
	@FindBy(id="un")WebElement SearchDeliveryBoyNameTextBox;
	public void enterSearchDeliveryBoyName(String searchDeliveryBoyName)
	{
		SearchDeliveryBoyNameTextBox.sendKeys(searchDeliveryBoyName);
	}
	@FindBy(id="ut")WebElement SearchDeliveryBoyEmailTextBox;
	public void enterSearchDeliveryBoyEmail(String searchDeliveryBoyEmail)
	{
		SearchDeliveryBoyEmailTextBox.sendKeys(searchDeliveryBoyEmail);
	}
	@FindBy(id="ph")WebElement SearchDeliveryBoyPhoneTextBox;
	public void enterSearchDeliveryBoyPhone(String searchDeliveryBoyPhone)
	{
		SearchDeliveryBoyPhoneTextBox.sendKeys(searchDeliveryBoyPhone);
	}
	@FindBy(xpath="//button[@type=\"submit\"]")WebElement SearchSubmitButton;
	public void clickSearchSubmitButton()
	{
		SearchSubmitButton.click();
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
