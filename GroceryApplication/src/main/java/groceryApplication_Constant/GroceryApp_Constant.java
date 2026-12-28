package groceryApplication_Constant;

public class GroceryApp_Constant 
{
	public static final String CONFIG_FILE=System.getProperty("user.dir")+"/src/main/resources/config.properties";
	public static final String EXCEL_FILE=System.getProperty("user.dir")+"/src/test/resources/GroceryAppTestData.xlsx";
	
	public static final String VALID_CREDENTIAL_ERROR="User is unable to login with valid credentials";
	public static final String INVALID_CREDENTIAL_ERROR="User is able to login with invalid credentials";
	public static final String INVALID_USERNAME_ERROR="User is able to login with invalid username";
	public static final String INVALID_PASSWORD_ERROR="User is able to login with invalid password";
	
	public static final String LOGOUT_ERROR="User is unable to logout successfully";
	
	public static final String NEW_ADMIN_USER_CREATION_ERROR="New Admin User is not created successfully";
	public static final String SEARCH_ADMIN_USER_ERROR="Searched Admin User is not displayed in the first row of the table";
	
	public static final String NEW_DELIVERY_BOY_CREATION_ERROR="New Delivery Boy is not created successfully";
	public static final String SEARCH_DELIVERY_BOY_NAME_ERROR="Searched Delivery Boy Name is not displayed in the table";
	public static final String SEARCH_DELIVERY_BOY_EMAIL_ERROR="Searched Delivery Boy Email is not displayed in the table";
	public static final String SEARCH_DELIVERY_BOY_PHONE_ERROR="Searched Delivery Boy Phone is not displayed in the table";
	
	public static final String NEW_PAGE_CREATION_ERROR="Expected and actual url is not same" ;
	public static final String SEARCH_PAGE_ERROR="Page Tile in search title is not matching with the expected title";
	
	public static final String NEW_PRODUCT_CREATION_ERROR="New Product is not created successfully";
	public static final String SEARCH_PRODUCT_ERROR="Searched product title is not displayed in search results";
	
}
