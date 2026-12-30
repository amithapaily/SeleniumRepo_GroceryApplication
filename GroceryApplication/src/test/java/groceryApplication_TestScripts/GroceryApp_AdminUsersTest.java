package groceryApplication_TestScripts;

import org.testng.annotations.Test;
import java.io.IOException;

import org.testng.Assert;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Constant.GroceryApp_Constant;
import groceryApplication_Pages.GroceryApp_AdminUsersPage;
import groceryApplication_Pages.GroceryApp_HomePage;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;
import groceryApplication_Utilities.GroceryApp_RandomDataUtilities;

public class GroceryApp_AdminUsersTest extends GroceryApp_Base
{
	
	GroceryApp_HomePage homePage;
	
	@Test(description="User is trying to create a new admin user")
	public void verifyUserIsAbleToCreateNewAdminUserSuccessfully() throws IOException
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
		//GroceryApp_HomePage homepage=new GroceryApp_HomePage(driver);
		homePage.clickAdminUsersLink();
		
		//Creating object of AdminUsersPage
		GroceryApp_AdminUsersPage adminUsersPage=new GroceryApp_AdminUsersPage(driver);
		
		//Reading data from excel file
//		String newAdminUsername=GroceryApp_ExcelUtilities.readStringData(0,1,"AdminUsersData");
//		String newAdminPassword=GroceryApp_ExcelUtilities.readStringData(1,1,"AdminUsersData");
		String newAdminUserType=GroceryApp_ExcelUtilities.readStringData(2,1,"AdminUsersData");

		//generating random username and password using Faker class
		GroceryApp_RandomDataUtilities randomDataUtilities=new GroceryApp_RandomDataUtilities();
		String newAdminUsername=randomDataUtilities.generateRandomUsername();
		String newAdminPassword=randomDataUtilities.generateRandomPassword();
		
		//Performing operation to create new admin user
		adminUsersPage.clickNewButton().enterNewUsername(newAdminUsername).enterNewPassword(newAdminPassword).selectUserType(newAdminUserType).clickSaveButton();
		boolean isSuccessMessageDislayed=adminUsersPage.verifyUserCreatedSuccessfullyMessageIsDisplayed();
		Assert.assertTrue(isSuccessMessageDislayed,GroceryApp_Constant.NEW_ADMIN_USER_CREATION_ERROR);
	}
	
	@Test(description="User is trying to search an already created admin user")
	public void verifyUserIsAbleToSearchAdminUserSuccessfully() throws IOException, InterruptedException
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
		//GroceryApp_HomePage homepage=new GroceryApp_HomePage(driver);
		homePage.clickAdminUsersLink();
		
		//Creating object of AdminUsersPage
		GroceryApp_AdminUsersPage adminUsersPage=new GroceryApp_AdminUsersPage(driver);
		
		//Reading data from excel file
		String searchUsername=GroceryApp_ExcelUtilities.readStringData(3,1,"AdminUsersData");
		String searchUserType=GroceryApp_ExcelUtilities.readStringData(4,1,"AdminUsersData");
		
		//performing operation to search admin user
		adminUsersPage.clickSearchButton().enterSearchUsername(searchUsername).selectSearchUserType(searchUserType).clickSearchSubmitButton();
		Thread.sleep(5000);
		String actualUsername=adminUsersPage.getSearchedUsernameFromFirstRow();
		Assert.assertEquals(actualUsername, searchUsername,GroceryApp_Constant.SEARCH_ADMIN_USER_ERROR);		
	}
}
