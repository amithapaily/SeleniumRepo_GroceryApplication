package groceryApplication_Utilities;

import com.github.javafaker.Faker;

public class GroceryApp_RandomDataUtilities 
{
	Faker fakerObject=new Faker();
	public String generateRandomUsername()
	{
		return fakerObject.name().username();	
	}
	public String generateRandomPassword()
	{
		return fakerObject.internet().password();	
	}
	public String generateRandomFirstName()
	{
		return fakerObject.name().firstName();
	}
	public String generateRandomEmail()
	{
		return fakerObject.internet().emailAddress();
	}
	public String generateRandomPhoneNumber()
	{
		return fakerObject.phoneNumber().cellPhone();
	}
	public String generateRandomName()
	{
		return fakerObject.name().fullName();
	}
	public String generateRandomAddress()
	{
		return fakerObject.address().fullAddress();
	}
	public String generateRandomTitle()
	{
		return fakerObject.book().title();
	}
}
