package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import Config.ConfigReader;

public class Base {
	WebDriver driver;
	WebDriverManager manager;
	ConfigReader reader;

	@BeforeMethod
	public void setup() {
		String url = reader.getURl();
		driver = new ChromeDriver();
		manager.setDriver(driver);
		manager.getDriver().get(url);
		manager.getDriver().manage().window().maximize();
		
	}
	
	@AfterMethod
	public void tearDown() {
		manager.getDriver().quit();
		manager.removeDriver();
	}

}
