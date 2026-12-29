package groceryApplication_TestScripts;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;

import org.testng.Assert;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Constant.GroceryApp_Constant;
import groceryApplication_Pages.GroceryApp_HomePage;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;

public class GroceryApp_LoginTest extends GroceryApp_Base
{
	GroceryApp_HomePage homepage;
	
	@Test(priority=1, description="User is trying to login with valid username and password")
	public void verifyUserLoginWithValidCredentials() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		loginPage.enterUserName(userNameValue).enterPassword(passwordValue);
		homepage=loginPage.clickLoginButton();
		boolean dashboardIsDisplayed=loginPage.verifyDashboardIsDisplayed();
		Assert.assertTrue(dashboardIsDisplayed,GroceryApp_Constant.VALID_CREDENTIAL_ERROR);
	}
	
//below testcase is modified for fetching data from data provider.hence commented the excel data fetching codes.	
	@Test(priority=2,description="User is trying to login with invalid username and password",retryAnalyzer=groceryApplication_Retry.groceryApp_Retry.class, dataProvider="LoginData")
	public void verifyUserLoginWithInvalidCredentials(String userNameValue, String  passwordValue) throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
//		String userNameValue=GroceryApp_ExcelUtilities.readStringData(1,0,"LoginData");
//		String passwordValue=GroceryApp_ExcelUtilities.readStringData(1,1,"LoginData");
		
		loginPage.enterUserName(userNameValue).enterPassword(passwordValue).clickLoginButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,GroceryApp_Constant.INVALID_CREDENTIAL_ERROR);
	}
	
	@Test(priority=3,description="User is trying to login with invalid username and valid password",groups= {"smoke"})
	public void verifyUserLoginWithInvalidUsernameAndValidPassword() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(2,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(2,1,"LoginData");
		
		loginPage.enterUserName(userNameValue).enterPassword(passwordValue).clickLoginButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,GroceryApp_Constant.INVALID_USERNAME_ERROR);
	}
	
	
	@Test(priority=4,description="User is trying to login with valid username and invalid password",groups= {"smoke"})
	public void verifyUserLoginWithValidUsernameAndInvalidPassword() throws IOException
	{
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(3,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(3,1,"LoginData");
		
		loginPage.enterUserName(userNameValue).enterPassword(passwordValue).clickLoginButton();
		String actualResult=loginPage.getLoginPageTitle();
		String expectedResult="7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult,GroceryApp_Constant.INVALID_PASSWORD_ERROR);
	}
	
	
//other than fetching data from excel, we can use data provider annotation for getting data.	
//here return type is of type object. and we are creating two sets of data, so we gave 2 sets of square brackets.	
	@DataProvider(name="LoginData")
	public Object[][] getDataFromDataProvider()	
	{
		return new Object[][]
				{
					new Object[] {"user","userpassword"},
					new Object[] {"user1","password1"}						
				};
	}
}
