package groceryApplication_TestScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Constant.GroceryApp_Constant;
import groceryApplication_Pages.GroceryApp_HomePage;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Pages.GroceryApp_ManagePagesPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;
import groceryApplication_Utilities.GroceryApp_RandomDataUtilities;

public class GroceryApp_ManagePagesTest extends GroceryApp_Base
{
	
	//GroceryApp_LoginPage loginPage;
	GroceryApp_HomePage homePage;
	
	@Test	
	public void verifyIfUserIsAbleToCreateNewPageSuccessfully() throws IOException
	{
		//Creating object of LoginPage
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		//Reading data from excel file
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		//Performing login operation
		loginPage.enterUserName(userNameValue).enterPassword(passwordValue);
		homePage=loginPage.clickLoginButton();
		
		//Creating object of HomePage
		//GroceryApp_HomePage homePage=new GroceryApp_HomePage(driver);
		homePage.clickManagePagesLink();
		
		//Creating object of ManagePagesPage
		GroceryApp_ManagePagesPage managePagesPage=new GroceryApp_ManagePagesPage(driver);
		
		//fetching data from excel to create a new product
		//String pageTitle=GroceryApp_ExcelUtilities.readStringData(0,1,"ManagePagesData");
		GroceryApp_RandomDataUtilities randomDataUtilities=new GroceryApp_RandomDataUtilities();
		String pageTitle=randomDataUtilities.generateRandomTitle();
		String pageDescription=GroceryApp_ExcelUtilities.readStringData(1,1,"ManagePagesData");
		String pageName="PageName_"+pageTitle;
		//String pageName=GroceryApp_ExcelUtilities.readStringData(2,1,"ManagePagesData");
		
		managePagesPage.clickNewButton().enterTitleOfPage(pageTitle).enterDescription(pageDescription).enterPageName(pageName).clickSaveButton();
		String expectedUrl="https://groceryapp.uniqassosiates.com/admin/page/add";
		String currentUrl=managePagesPage.getCurrentUrl();
		Assert.assertEquals(currentUrl,expectedUrl,GroceryApp_Constant.NEW_PAGE_CREATION_ERROR);	
	}
	
	@Test
	public void verifyIfUserIsAbleSearchPageSuccessfully() throws IOException, InterruptedException
	{
		//Creating object of LoginPage
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		//Reading data from excel file
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		//Performing login operation
		loginPage.enterUserName(userNameValue).enterPassword(passwordValue);
		homePage=loginPage.clickLoginButton();
		
		//Creating object of HomePage
		//GroceryApp_HomePage homePage=new GroceryApp_HomePage(driver);
		homePage.clickManagePagesLink();
		
		//Creating object of ManagePagesPage
		GroceryApp_ManagePagesPage managePagesPage=new GroceryApp_ManagePagesPage(driver);
		
		//fetching data from excel to create a new product
		String searchTitle=GroceryApp_ExcelUtilities.readStringData(3,1,"ManagePagesData");
		
		managePagesPage.clickSearchButton().enterSearchTitle(searchTitle).clickSearchSubmitButton();
		Thread.sleep(1500);
		String actualSearchedPageTitle=managePagesPage.getPageTitleFromSearchResults();
		Assert.assertEquals(actualSearchedPageTitle, searchTitle,GroceryApp_Constant.SEARCH_PAGE_ERROR);
	}
}
