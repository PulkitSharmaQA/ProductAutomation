package Test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.Base;
import Config.ConfigReader;
import Pages.LoginPage;

public class loginTest extends Base  {
	ConfigReader reader = new ConfigReader();

	//AllFileds Are Visible
	@Test(groups = {"regression"})
	public void visibilityOfAllFields() {
		LoginPage validLogin = new LoginPage(driver);
		Assert.assertTrue(validLogin.nameFiledVisibility());
		Assert.assertTrue(validLogin.passwordFiledVisibility());
		Assert.assertTrue(validLogin.loginBtnVisibility());
	}
	//User Able to login with Valid Credentials
	@Test(groups= {"smoke","regression"})
	public void testWithVaildCredentialas() throws IOException  {
		reader.readConfig();
		LoginPage validLogin = new LoginPage(driver);
		Assert.assertTrue( validLogin.loginWithValidCredentials(reader.getUserName(),reader.getPassword()));
		//****************url************
		String currentUrl = validLogin.urlContainsCredentials();
		Assert.assertTrue(validLogin.checkUrlValue(currentUrl));
		Assert.assertTrue(validLogin.urlContaisIdPassword("username", "password"));
	}
	
	//Negative Testing	
	@Test(groups = {"regression"},dataProvider = "data")
	public void testWithInvalidCredentials(String username,String password,String errorMsg) {
		LoginPage validLogin = new LoginPage(driver);
		
		String expectedError = validLogin.loginWithInvalidCredentials(username, password);
		Assert.assertEquals(errorMsg, expectedError);
		
	}
	
	//standard_user
	//secret_sauce
	@DataProvider(name = "data")
    public Object[][] getData() {

        return new Object[][]{
                {"abc","secret_sauce","Epic sadface: Username and password do not match any user in this service"},
                {"standard_user","abc","Epic sadface: Username and password do not match any user in this service"},
                {"","secret_sauce","Epic sadface: Username is required"},
                {"standard_user","","Epic sadface: Password is required"}
        };
    }
	
																												
	
	
	
	

}
