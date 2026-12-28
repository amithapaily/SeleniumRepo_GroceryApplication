package groceryApplication_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class groceryApp_ManageProductsPage 
{
public WebDriver driver;
	
	public groceryApp_ManageProductsPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[contains(text(),'New')]")WebElement NewButton;
	public void clickNewButton()
	{
		NewButton.click();
	}
	
	@FindBy(id="title")WebElement TitleTextField;
	public void enterTitleField(String title)
	{
		TitleTextField.sendKeys(title);
	}
	
	public void selectProductType(String productType) 
	{
		WebElement productTypeRadioButton = driver.findElement(By.xpath("//input[@value='" + productType + "']"));

	    if (!productTypeRadioButton.isSelected()) 
	    {
	        productTypeRadioButton.click();
	    }
	}
	
	@FindBy(id="tag")WebElement TagTextField;
	public void enterTagTextField(String tag)
	{
		TagTextField.sendKeys(tag);
	}
	
	@FindBy(id="cat_id")WebElement CategoryDropdown;
	public void selectCategory(String category)
	{
		Select select=new Select(CategoryDropdown);
		select.selectByVisibleText(category);
	}
	
	@FindBy(xpath="//select[@id='sub_id']")WebElement SubCategoryDropdown;
	public void selectSubCategory(String subCategory)
	{
		Select select=new Select(SubCategoryDropdown);
		select.selectByVisibleText(subCategory);
	}
	
	@FindBy(xpath="//select[@id='grp_id']")WebElement GroupDropdown;
	public void selectGroup(String group)
	{
		Select select=new Select(GroupDropdown);
		select.selectByVisibleText(group);
	}
	
	public void selectPriceType(String priceType) 
	{
		WebElement priceTypeRadioButton = driver.findElement(By.xpath("//input[@value='" + priceType + "']"));

	    if (!priceTypeRadioButton.isSelected()) 
	    {
	    	priceTypeRadioButton.click();
	    }
	}
	
	@FindBy(id="m_weight")WebElement WeightValueTextField;
	public void enterWeightValue(String weightValue)
	{
		WeightValueTextField.sendKeys(weightValue);
	}
	
	@FindBy(xpath="//select[@id='w_unit']")WebElement WeightUnitDropdown;
	public void selectWeightUnit(String weightUnit)
	{
		Select select=new Select(WeightUnitDropdown);
		select.selectByVisibleText(weightUnit);
	}
	
	@FindBy(id="max_weight")WebElement MaximumQuantityCanOrderTextField;
	public void enterMaximumQuantityCanEnter(String maxQuantity)
	{
		MaximumQuantityCanOrderTextField.sendKeys(maxQuantity);
	}
	
	@FindBy(id="w_price")WebElement PriceTextField;
	public void enterPrice(String price)
	{
		PriceTextField.sendKeys(price);
	}
	
	@FindBy(id="w_mrp")WebElement MRPTextField;
	public void enterMrp(String mrp)
	{
		MRPTextField.sendKeys(mrp);
	}
	
	@FindBy(id="w_stock")WebElement StockAvailabilityTextField;
	public void enterStockAvailabiliy(String stockAvailability)
	{
		StockAvailabilityTextField.sendKeys(stockAvailability);
	}
	
	@FindBy(id="w_pp")WebElement PurchasePriceTextField;
	public void enterPurchasePrice(String purchasePrice)
	{
		PurchasePriceTextField.sendKeys(purchasePrice);
	}
	
	public void selectUnlimitedCheckBox(String unlimitedStockCheckBoxSelectionDecision)
	{
	    WebElement unlimitedCheckbox = driver.findElement(By.xpath("//input[@type='checkbox' and @name='unlimitw[]']"));

	    boolean isCurrentlyChecked = unlimitedCheckbox.isSelected();

	    if (unlimitedStockCheckBoxSelectionDecision.equalsIgnoreCase("Yes") && !isCurrentlyChecked) 
	    {
	        unlimitedCheckbox.click();
	    }
	    else if (unlimitedStockCheckBoxSelectionDecision.equalsIgnoreCase("No") && isCurrentlyChecked)
	    {
	        unlimitedCheckbox.click();
	    }
	}
	
	@FindBy(xpath="//div[@class='note-editable card-block' and @role='textbox']")WebElement DescriptionTextField;
	public void enterDescription(String description)
	{
		DescriptionTextField.sendKeys(description);
	}
	
	public void selectStockRadioButton(String chooseStock)
	{
	    WebElement StockRadioButton = driver.findElement(By.xpath("//input[@type='radio' and @name='stock' and @value='"+chooseStock+"']"));

	    if (!StockRadioButton.isSelected()) 
	    {
	    	StockRadioButton.click();
	    }   
	}
	
	public void selectFeaturedRadioButton(String chooseFeatured)
	{
	    WebElement FeaturedRadioButton = driver.findElement(By.xpath("//input[@type='radio'and @name='featured' and @value='"+chooseFeatured+"']"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", FeaturedRadioButton);
	    if (!FeaturedRadioButton.isSelected()) 
	    {
	    	FeaturedRadioButton.click();
	    }   
	}
	
	public void selectComboPackRadioButton(String chooseComboPack)
	{
	    WebElement ComboPackRadioButton = driver.findElement(By.xpath("//input[@type='radio' and @name='combo'and @value='"+chooseComboPack+"']"));

	    if (!ComboPackRadioButton.isSelected()) 
	    {
	    	ComboPackRadioButton.click();
	    }   
	}
	
	@FindBy(xpath="//button[@Type='submit' and contains(text(),'Save')]")WebElement SaveButton;
	public void clickSaveButton()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", SaveButton);
	    js.executeScript("arguments[0].click();", SaveButton);
//		SaveButton.click();
	}
	
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement ProductCreatedSuccessfullyMessage;
	public boolean verifyProductCreatedSuccessfullyMessageIsDisplayed()
	{
		return ProductCreatedSuccessfullyMessage.isDisplayed();
	}
	
/* ------------------------------------SearchProduct------------------------------------------------------------------*/
	
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
	public void clickSearchButton()
	{
		SearchButton.click();
	}
	
	@FindBy(xpath="//input[@name='un' and @placeholder='Title']")WebElement SearchTitleTextField;
	public void enterSearchTitle(String searchTitleValue)
	{
		SearchTitleTextField.sendKeys(searchTitleValue);
	}
	
	@FindBy(xpath="//input[@name='cd' and @placeholder='Product Code']")WebElement ProductCodeTextField;
	
	public void enterSearchProductCode(String searchProductCode)
	{
		ProductCodeTextField.sendKeys(searchProductCode);
	}
	
	@FindBy(id="cat_id")WebElement SearchCategoryDropdown;
	public void selectSearchCategory(String searchCategory)
	{
		Select select=new Select(SearchCategoryDropdown);
		select.selectByVisibleText(searchCategory);
	}
	
	@FindBy(xpath="//select[@id='sb']")WebElement SearchSubCategoryDropdown;
	public void selectSearchSubCategory(String searchSubCategory)
	{
		Select select=new Select(SearchSubCategoryDropdown);
		select.selectByVisibleText(searchSubCategory);
	}
	
	@FindBy(xpath="//button[@type='submit' and contains(text(),'Search')]")WebElement SearchSubmitButton;
	public void clickSearchSubmitButton()
	{
		SearchSubmitButton.click();
	} 
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr/td[1]")WebElement ProductTitleFromSearchResults;
	public String getProductTitleFromSearchResults()
	{
		return ProductTitleFromSearchResults.getText();
	}
	
	
}
