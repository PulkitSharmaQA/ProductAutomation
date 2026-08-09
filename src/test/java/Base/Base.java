package Base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Config.ConfigReader;

public class Base {
	protected WebDriver driver;
	WebDriverManager manager;
	ConfigReader reader;
	
	@BeforeMethod(alwaysRun = true)
	public void setup() throws IOException {
		System.out.println("========== BEFORE METHOD ==========");

		reader = new ConfigReader();
		reader.readConfig();				
		String url = reader.getURl();
		driver = new ChromeDriver();
		WebDriverManager.setDriver(driver);
		WebDriverManager.getDriver().get(url);
		WebDriverManager.getDriver().manage().window().maximize();
		
	}
	
	@AfterMethod
	public void tearDown() {
		WebDriverManager.getDriver().quit();
		WebDriverManager.removeDriver();
		
	}

}
