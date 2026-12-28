package groceryApplication_TestScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Constant.GroceryApp_Constant;
import groceryApplication_Pages.GroceryApp_HomePage;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Pages.groceryApp_ManageProductsPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;

public class GroceryApp_ManageProductsTest extends GroceryApp_Base
{
	@Test
	public void verifyUserIsAbleToCreateNewProductSuccessfully() throws IOException, InterruptedException
	{
		//Creating object of LoginPage
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		//Reading data from excel file
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		//Performing login operation
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		
		//Creating object of HomePage
		GroceryApp_HomePage homePage=new GroceryApp_HomePage(driver);
		homePage.clickManageProductsLink();
		
		//Creating object of ManageProductsPage
		groceryApp_ManageProductsPage manageProductsPage=new groceryApp_ManageProductsPage(driver);
		
		//fetching data from excel to create a new product
		String title=GroceryApp_ExcelUtilities.readStringData(0,1,"ManageProductsData");
		String productType=GroceryApp_ExcelUtilities.readStringData(1,1,"ManageProductsData");
		String tag=GroceryApp_ExcelUtilities.readStringData(2,1,"ManageProductsData");
		String category=GroceryApp_ExcelUtilities.readStringData(3,1,"ManageProductsData");
		String subCategory=GroceryApp_ExcelUtilities.readStringData(4,1,"ManageProductsData");
		String group=GroceryApp_ExcelUtilities.readStringData(5,1,"ManageProductsData");
		String priceType=GroceryApp_ExcelUtilities.readStringData(6,1,"ManageProductsData");
		String weightValue=GroceryApp_ExcelUtilities.readStringData(7,1,"ManageProductsData");
		String weightUnit=GroceryApp_ExcelUtilities.readStringData(8,1,"ManageProductsData");
		String maxQuantity=GroceryApp_ExcelUtilities.readStringData(9,1,"ManageProductsData");
		String price=GroceryApp_ExcelUtilities.readStringData(10,1,"ManageProductsData");
		String mrp=GroceryApp_ExcelUtilities.readStringData(11,1,"ManageProductsData");
		String stockAvailability=GroceryApp_ExcelUtilities.readStringData(12,1,"ManageProductsData");
		String purchasePrice=GroceryApp_ExcelUtilities.readStringData(13,1,"ManageProductsData");
		String unlimitedStockCheckBoxSelectionDecision=GroceryApp_ExcelUtilities.readStringData(14,1,"ManageProductsData");
		String description=GroceryApp_ExcelUtilities.readStringData(15,1,"ManageProductsData");
		String chooseStock=GroceryApp_ExcelUtilities.readStringData(16,1,"ManageProductsData");
		String chooseFeatured=GroceryApp_ExcelUtilities.readStringData(17,1,"ManageProductsData");
		String chooseComboPack=GroceryApp_ExcelUtilities.readStringData(18,1,"ManageProductsData");
		
		
		
		manageProductsPage.clickNewButton();
		manageProductsPage.enterTitleField(title);
		manageProductsPage.selectProductType(productType);
		manageProductsPage.enterTagTextField(tag);
		manageProductsPage.selectCategory(category);
		Thread.sleep(1000);
		manageProductsPage.selectSubCategory(subCategory);
		Thread.sleep(1000);
		manageProductsPage.selectGroup(group);
		manageProductsPage.selectPriceType(priceType);
		manageProductsPage.enterWeightValue(weightValue);
		manageProductsPage.selectWeightUnit(weightUnit);
		manageProductsPage.enterMaximumQuantityCanEnter(maxQuantity);
		manageProductsPage.enterPrice(price);
		manageProductsPage.enterMrp(mrp);
		manageProductsPage.enterStockAvailabiliy(stockAvailability);
		manageProductsPage.enterPurchasePrice(purchasePrice);
		manageProductsPage.selectUnlimitedCheckBox(unlimitedStockCheckBoxSelectionDecision);
		manageProductsPage.enterDescription(description);
		manageProductsPage.selectStockRadioButton(chooseStock);
		manageProductsPage.selectFeaturedRadioButton(chooseFeatured);
		manageProductsPage.selectComboPackRadioButton(chooseComboPack);
		manageProductsPage.clickSaveButton();
		boolean isSuccessMessageDislayed=manageProductsPage.verifyProductCreatedSuccessfullyMessageIsDisplayed();
		Assert.assertTrue(isSuccessMessageDislayed,GroceryApp_Constant.NEW_PRODUCT_CREATION_ERROR);
	}
	
	@Test
	public void verifyUserIsAbleToSearchProductSuccessfully() throws IOException, InterruptedException
	{
		//Creating object of LoginPage
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		//Reading data from excel file
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		//Performing login operation
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		
		//Creating object of HomePage
		GroceryApp_HomePage homePage=new GroceryApp_HomePage(driver);
		homePage.clickManageProductsLink();
		
		//Creating object of ManageProductsPage
		groceryApp_ManageProductsPage manageProductsPage=new groceryApp_ManageProductsPage(driver);
		
		//fetching data from excel to create a new product
		String searchTitleValue=GroceryApp_ExcelUtilities.readStringData(19,1,"ManageProductsData");
		String searchProductCode=GroceryApp_ExcelUtilities.readStringData(20,1,"ManageProductsData");
		String searchCategory=GroceryApp_ExcelUtilities.readStringData(21,1,"ManageProductsData");
		String searchSubCategory=GroceryApp_ExcelUtilities.readStringData(22,1,"ManageProductsData");
		
		manageProductsPage.clickSearchButton();
		manageProductsPage.enterSearchTitle(searchTitleValue);
		manageProductsPage.enterSearchProductCode(searchProductCode);
		manageProductsPage.selectSearchCategory(searchCategory);
		Thread.sleep(1000);
		manageProductsPage.selectSearchSubCategory(searchSubCategory);
		manageProductsPage.clickSearchSubmitButton();
		Thread.sleep(5000);
		String actualSearchTitle=manageProductsPage.getProductTitleFromSearchResults();
		Assert.assertTrue(actualSearchTitle.contains(searchTitleValue),GroceryApp_Constant.SEARCH_PRODUCT_ERROR);
	}
}
