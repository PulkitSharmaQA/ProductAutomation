package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utility.prodWaitUtility;

public class LoginPage {
	
	
	WebDriver driver;
	prodWaitUtility wait ;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new prodWaitUtility(driver);
	}
	
	By userNamefeild = By.id("user-name");
	By passwordFeild = By.id("password");
	By loginBtn = By.id("login-button");
	By heading = By.xpath("//div[@class='app_logo']");
	By errorMsg = By.xpath("//h3[@data-test = 'error']");
	
	
	public boolean nameFiledVisibility() {
		boolean visibilityOfNameFeild = wait.clickWaitForElement(userNamefeild).isDisplayed();
		return visibilityOfNameFeild;
	}
	public boolean passwordFiledVisibility() {
		boolean visibilityOfNameFeild = wait.clickWaitForElement(passwordFeild).isDisplayed();
		return visibilityOfNameFeild;
	}
	public boolean loginBtnVisibility() {
		boolean visibilityOfNameFeild = wait.clickWaitForElement(loginBtn).isDisplayed();
		return visibilityOfNameFeild;
	}
	//**************LOGIN***********
	public void login(String username, String password) {
		System.out.println("Driver received in LoginPage : " + driver);
		WebElement usernamefeild=wait.clickWaitForElement(userNamefeild);
		usernamefeild.click();
		usernamefeild.sendKeys(username);
		
		WebElement passwordfeild=wait.clickWaitForElement(passwordFeild);
		passwordfeild.click();
		passwordfeild.sendKeys(password);
		
		wait.clickWaitForElement(loginBtn).click(); 
	}
	
			
	public boolean loginWithValidCredentials(String username, String password) {
		login(username,password);
		boolean pegeHeading = wait.clickWaitForElement(heading).isDisplayed();
		return pegeHeading;	
		
	}
	//**********containssData***********
	public String urlContainsCredentials() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}
	//**********checkContais************
	public boolean checkUrlValue(String url) {
		String recentUrl=driver.getCurrentUrl();
		System.out.println(recentUrl);
		if(recentUrl.equals(url)) {
			return true;
		}
		else {
			return false ;
		}
		
	}  
	
	//******checkIFUrl Contains ID PASSWORD********
	public boolean urlContaisIdPassword(String username, String password ) {
		String recentUrl=driver.getCurrentUrl();
		System.out.println(recentUrl);
		if(recentUrl.contains(username) || recentUrl.contains(password) ) {
			return false;
		}
		else {
			return true;
		}
		
	}

	public String loginWithInvalidCredentials(String username, String password) {
		WebElement usernamefeild=wait.clickWaitForElement(userNamefeild);
		usernamefeild.click();
		usernamefeild.sendKeys(username);
		
		WebElement passwordfeild=wait.clickWaitForElement(passwordFeild);
		passwordfeild.click();
		passwordfeild.sendKeys(password);
		
		wait.clickWaitForElement(loginBtn).click(); 
		
		String error = wait.visibilityWaitForElement(errorMsg).getText();
		return error ; 
		
	}
	
	

}
