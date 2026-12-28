package groceryApplication_TestScripts;

import org.testng.annotations.Test;
import java.io.IOException;

import org.testng.Assert;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Constant.GroceryApp_Constant;
import groceryApplication_Pages.GroceryApp_HomePage;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;

public class GroceryApp_HomeTest extends GroceryApp_Base
{
	@Test(description="User is trying to logout of the application")
	public void verifyUserIsAbleToLogOutSucessfully() throws IOException
	{
		//Creating object of LoginPage and HomePage
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		GroceryApp_HomePage homePage=new GroceryApp_HomePage(driver);
		
		//Reading data from excel file
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		//Performing login operation
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		
		//Performing logout operation
		homePage.clickAdminIcon();
		homePage.clickLogoutButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,GroceryApp_Constant.LOGOUT_ERROR);
	}
}
