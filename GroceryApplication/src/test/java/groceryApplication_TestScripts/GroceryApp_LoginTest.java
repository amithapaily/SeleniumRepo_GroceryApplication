package groceryApplication_TestScripts;

import org.testng.annotations.Test;
import java.io.IOException;

import org.testng.Assert;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;

public class GroceryApp_LoginTest extends GroceryApp_Base
{
	@Test(priority=1, description="User is trying to login with valid username and password")
	public void verifyUserLoginWithValidCredentials() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		boolean dashboardIsDisplayed=loginPage.verifyDashboardIsDisplayed();
		Assert.assertTrue(dashboardIsDisplayed,"User is unable to login with valid credentials");
	}
	
	@Test(priority=2,description="User is trying to login with invalid username and password")
	public void verifyUserLoginWithInvalidCredentials() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(1,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(1,1,"LoginData");
		
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,"User is able to login with invalid credentials");
	}
	
	@Test(priority=3,description="User is trying to login with invalid username and valid password",groups= {"smoke"})
	public void verifyUserLoginWithInvalidUsernameAndValidPassword() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(2,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(2,1,"LoginData");
		
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,"User is able to login with invalid username");
	}
	
	
	@Test(priority=4,description="User is trying to login with valid username and invalid password",groups= {"smoke"})
	public void verifyUserLoginWithValidUsernameAndInvalidPassword() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(3,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(3,1,"LoginData");
		
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,"User is able to login with invalid password");
	}
}
