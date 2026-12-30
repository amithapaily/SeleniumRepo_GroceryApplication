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
	public groceryApp_ManageProductsPage clickNewButton()
	{
		NewButton.click();
		return this;
	}
	
	@FindBy(id="title")WebElement TitleTextField;
	public groceryApp_ManageProductsPage enterTitleField(String title)
	{
		TitleTextField.sendKeys(title);
		return this;
	}
	
	public groceryApp_ManageProductsPage selectProductType(String productType) 
	{
		WebElement productTypeRadioButton = driver.findElement(By.xpath("//input[@value='" + productType + "']"));

	    if (!productTypeRadioButton.isSelected()) 
	    {
	        productTypeRadioButton.click();
	    }
	    return this;
	}
	
	@FindBy(id="tag")WebElement TagTextField;
	public groceryApp_ManageProductsPage enterTagTextField(String tag)
	{
		TagTextField.sendKeys(tag);
		return this;
	}
	
	@FindBy(id="cat_id")WebElement CategoryDropdown;
	public groceryApp_ManageProductsPage selectCategory(String category)
	{
		Select select=new Select(CategoryDropdown);
		select.selectByVisibleText(category);
		return this;
	}
	
	@FindBy(xpath="//select[@id='sub_id']")WebElement SubCategoryDropdown;
	public groceryApp_ManageProductsPage selectSubCategory(String subCategory)
	{
		Select select=new Select(SubCategoryDropdown);
		select.selectByVisibleText(subCategory);
		return this;
	}
	
	@FindBy(xpath="//select[@id='grp_id']")WebElement GroupDropdown;
	public groceryApp_ManageProductsPage selectGroup(String group)
	{
		Select select=new Select(GroupDropdown);
		select.selectByVisibleText(group);
		return this;
	}
	
	public groceryApp_ManageProductsPage selectPriceType(String priceType) 
	{
		WebElement priceTypeRadioButton = driver.findElement(By.xpath("//input[@value='" + priceType + "']"));

	    if (!priceTypeRadioButton.isSelected()) 
	    {
	    	priceTypeRadioButton.click();
	    }
	    return this;
	}
	
	@FindBy(id="m_weight")WebElement WeightValueTextField;
	public groceryApp_ManageProductsPage enterWeightValue(String weightValue)
	{
		WeightValueTextField.sendKeys(weightValue);
		return this;
	}
	
	@FindBy(xpath="//select[@id='w_unit']")WebElement WeightUnitDropdown;
	public groceryApp_ManageProductsPage selectWeightUnit(String weightUnit)
	{
		Select select=new Select(WeightUnitDropdown);
		select.selectByVisibleText(weightUnit);
		return this;
	}
	
	@FindBy(id="max_weight")WebElement MaximumQuantityCanOrderTextField;
	public groceryApp_ManageProductsPage enterMaximumQuantityCanEnter(String maxQuantity)
	{
		MaximumQuantityCanOrderTextField.sendKeys(maxQuantity);
		return this;
	}
	
	@FindBy(id="w_price")WebElement PriceTextField;
	public groceryApp_ManageProductsPage enterPrice(String price)
	{
		PriceTextField.sendKeys(price);
		return this;
	}
	
	@FindBy(id="w_mrp")WebElement MRPTextField;
	public groceryApp_ManageProductsPage enterMrp(String mrp)
	{
		MRPTextField.sendKeys(mrp);
		return this;
	}
	
	@FindBy(id="w_stock")WebElement StockAvailabilityTextField;
	public groceryApp_ManageProductsPage enterStockAvailabiliy(String stockAvailability)
	{
		StockAvailabilityTextField.sendKeys(stockAvailability);
		return this;
	}
	
	@FindBy(id="w_pp")WebElement PurchasePriceTextField;
	public groceryApp_ManageProductsPage enterPurchasePrice(String purchasePrice)
	{
		PurchasePriceTextField.sendKeys(purchasePrice);
		return this;
	}
	
	public groceryApp_ManageProductsPage selectUnlimitedCheckBox(String unlimitedStockCheckBoxSelectionDecision)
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
	    return this;
	}
	
	@FindBy(xpath="//div[@class='note-editable card-block' and @role='textbox']")WebElement DescriptionTextField;
	public groceryApp_ManageProductsPage enterDescription(String description)
	{
		DescriptionTextField.sendKeys(description);
		return this;
	}
	
	public groceryApp_ManageProductsPage selectStockRadioButton(String chooseStock)
	{
	    WebElement StockRadioButton = driver.findElement(By.xpath("//input[@type='radio' and @name='stock' and @value='"+chooseStock+"']"));

	    if (!StockRadioButton.isSelected()) 
	    {
	    	StockRadioButton.click();	
	    }  
	    return this;
	}
	
	public groceryApp_ManageProductsPage selectFeaturedRadioButton(String chooseFeatured)
	{
	    WebElement FeaturedRadioButton = driver.findElement(By.xpath("//input[@type='radio'and @name='featured' and @value='"+chooseFeatured+"']"));
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", FeaturedRadioButton);
	    if (!FeaturedRadioButton.isSelected()) 
	    {
	    	FeaturedRadioButton.click();
	    }
	    return this;
	}
	
	public groceryApp_ManageProductsPage selectComboPackRadioButton(String chooseComboPack)
	{
	    WebElement ComboPackRadioButton = driver.findElement(By.xpath("//input[@type='radio' and @name='combo'and @value='"+chooseComboPack+"']"));

	    if (!ComboPackRadioButton.isSelected()) 
	    {
	    	ComboPackRadioButton.click();
	    } 
	    return this;
	}
	
	@FindBy(xpath="//button[@Type='submit' and contains(text(),'Save')]")WebElement SaveButton;
	public groceryApp_ManageProductsPage clickSaveButton()
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", SaveButton);
	    js.executeScript("arguments[0].click();", SaveButton);
//		SaveButton.click();
	    return this;
	}
	
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement ProductCreatedSuccessfullyMessage;
	public boolean verifyProductCreatedSuccessfullyMessageIsDisplayed()
	{
		return ProductCreatedSuccessfullyMessage.isDisplayed();
	}
	
/* ------------------------------------SearchProduct------------------------------------------------------------------*/
	
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement SearchButton;
	public groceryApp_ManageProductsPage clickSearchButton()
	{
		SearchButton.click();
		return this;
	}
	
	@FindBy(xpath="//input[@name='un' and @placeholder='Title']")WebElement SearchTitleTextField;
	public groceryApp_ManageProductsPage enterSearchTitle(String searchTitleValue)
	{
		SearchTitleTextField.sendKeys(searchTitleValue);
		return this;
	}
	
	@FindBy(xpath="//input[@name='cd' and @placeholder='Product Code']")WebElement ProductCodeTextField;
	
	public groceryApp_ManageProductsPage enterSearchProductCode(String searchProductCode)
	{
		ProductCodeTextField.sendKeys(searchProductCode);
		return this;
	}
	
	@FindBy(id="cat_id")WebElement SearchCategoryDropdown;
	public groceryApp_ManageProductsPage selectSearchCategory(String searchCategory)
	{
		Select select=new Select(SearchCategoryDropdown);
		select.selectByVisibleText(searchCategory);
		return this;
	}
	
	@FindBy(xpath="//select[@id='sb']")WebElement SearchSubCategoryDropdown;
	public groceryApp_ManageProductsPage selectSearchSubCategory(String searchSubCategory)
	{
		Select select=new Select(SearchSubCategoryDropdown);
		select.selectByVisibleText(searchSubCategory);
		return this;
	}
	
	@FindBy(xpath="//button[@type='submit' and contains(text(),'Search')]")WebElement SearchSubmitButton;
	public groceryApp_ManageProductsPage clickSearchSubmitButton()
	{
		SearchSubmitButton.click();
		return this;
	} 
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr/td[1]")WebElement ProductTitleFromSearchResults;
	public String getProductTitleFromSearchResults()
	{
		return ProductTitleFromSearchResults.getText();
	}
	
	
}
