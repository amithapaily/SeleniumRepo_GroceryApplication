package groceryApplication_TestScripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import groceryApplication_Base.GroceryApp_Base;
import groceryApplication_Constant.GroceryApp_Constant;
import groceryApplication_Pages.GroceryApp_HomePage;
import groceryApplication_Pages.GroceryApp_LoginPage;
import groceryApplication_Pages.GroceryApp_ManageDeliveryBoyPage;
import groceryApplication_Utilities.GroceryApp_ExcelUtilities;
import groceryApplication_Utilities.GroceryApp_RandomDataUtilities;

public class GroceryApp_ManageDeliveryBoyTest extends GroceryApp_Base
{
	@Test(description="User is trying to create a new delivery boy")
	public void verifyUserIsAbleToCreateNewDeliveryBoySuccessfully() throws IOException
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
		
		//Creating object of ManageDeliveryBoyPage
		GroceryApp_ManageDeliveryBoyPage manageDeliveryBoyPage=new GroceryApp_ManageDeliveryBoyPage(driver);
		
		//generating random data for adding new delivery boy using Faker class
		GroceryApp_RandomDataUtilities randomDataUtilities=new GroceryApp_RandomDataUtilities();
		String newDeliveryBoyName=randomDataUtilities.generateRandomName();
		String newDeliveryBoyEmail=randomDataUtilities.generateRandomEmail();
		String newDeliveryBoyPhone=randomDataUtilities.generateRandomPhoneNumber();
		String newDeliveryBoyAddress=randomDataUtilities.generateRandomAddress();
		String newDeliveryBoyUsername=randomDataUtilities.generateRandomUsername();
		String newDeliveryBoyPassword=randomDataUtilities.generateRandomPassword();
		
		//creating object of homepage
		GroceryApp_HomePage homepage=new GroceryApp_HomePage(driver);
		homepage.clickManageDeliveryBoyLink();
		
		manageDeliveryBoyPage.clickNewButton();
		manageDeliveryBoyPage.enterNewDeliveryBoyName(newDeliveryBoyName);
		manageDeliveryBoyPage.enterNewDeliveryBoyEmail(newDeliveryBoyEmail);
		manageDeliveryBoyPage.enterNewDeliveryBoyPhone(newDeliveryBoyPhone);
		manageDeliveryBoyPage.enterNewDeliveryBoyAddress(newDeliveryBoyAddress);
		manageDeliveryBoyPage.enterNewDeliveryBoyUsername(newDeliveryBoyUsername);
		manageDeliveryBoyPage.enterNewDeliveryBoyPassword(newDeliveryBoyPassword);
		manageDeliveryBoyPage.clickSaveButton();
		boolean isSuccessMessageDislayed=manageDeliveryBoyPage.verifyDeliveryBoyCreatedSuccessfullyMessageIsDisplayed();
		Assert.assertTrue(isSuccessMessageDislayed,GroceryApp_Constant.NEW_DELIVERY_BOY_CREATION_ERROR);	
	}
	@Test(description="User is trying to search an already created delivery boy")
	public void verifyUserIsAbleToSearchDeliveryBoySuccessfully() throws IOException, InterruptedException
	{
		//Creating object of LoginPage
		GroceryApp_LoginPage loginPage=new GroceryApp_LoginPage(driver);
		
		//Reading login data from excel file
		String userNameValue=GroceryApp_ExcelUtilities.readStringData(0,0,"LoginData");
		String passwordValue=GroceryApp_ExcelUtilities.readStringData(0,1,"LoginData");
		
		//Performing login operation
		loginPage.enterUserName(userNameValue);
		loginPage.enterPassword(passwordValue);
		loginPage.clickLoginButton();
		
		//Creating object of ManageDeliveryBoyPage
		GroceryApp_ManageDeliveryBoyPage manageDeliveryBoyPage=new GroceryApp_ManageDeliveryBoyPage(driver);
		
		//Reading search delivery boy data from excel file
		String searchDeliveryBoyName=GroceryApp_ExcelUtilities.readStringData(0,1,"ManageDeliveryBoyData");
		String searchDeliveryBoyEmail=GroceryApp_ExcelUtilities.readStringData(1,1,"ManageDeliveryBoyData");
		String searchDeliveryBoyPhone=GroceryApp_ExcelUtilities.readStringData(2,1,"ManageDeliveryBoyData");
//		System.out.println(searchDeliveryBoyPhone);
		
		//creating object of homepage
		GroceryApp_HomePage homepage=new GroceryApp_HomePage(driver);
		homepage.clickManageDeliveryBoyLink();
		
		manageDeliveryBoyPage.clickSearchButton();
		manageDeliveryBoyPage.enterSearchDeliveryBoyName(searchDeliveryBoyName);
		manageDeliveryBoyPage.enterSearchDeliveryBoyEmail(searchDeliveryBoyEmail);
		manageDeliveryBoyPage.enterSearchDeliveryBoyPhone(searchDeliveryBoyPhone);
		manageDeliveryBoyPage.clickSearchSubmitButton();
		Thread.sleep(5000);
		String actualDeliveryBoyName=manageDeliveryBoyPage.getDeliveryBoyNameFromSearchResults();
		Assert.assertEquals(actualDeliveryBoyName, searchDeliveryBoyName,GroceryApp_Constant.SEARCH_DELIVERY_BOY_NAME_ERROR);
		String actualDeliveryBoyEmail=manageDeliveryBoyPage.getDeliveryBoyEmailFromSearchResults();
		Assert.assertEquals(actualDeliveryBoyEmail, searchDeliveryBoyEmail,GroceryApp_Constant.SEARCH_DELIVERY_BOY_EMAIL_ERROR);
		String actualDeliveryBoyPhone=manageDeliveryBoyPage.getDeliveryBoyPhoneFromSearchResults();
		Assert.assertEquals(actualDeliveryBoyPhone, searchDeliveryBoyPhone,GroceryApp_Constant.SEARCH_DELIVERY_BOY_PHONE_ERROR);
	}

}
