package Pages;

import org.openqa.selenium.WebDriver;

import Utility.prodScrollUtility;
import Utility.prodWaitUtility;

public class practice {
	
	WebDriver driver;
	prodWaitUtility wait ;
	prodScrollUtility scroll;
	ProductPage product;
	int counter = - 1;
	
	public practice(WebDriver driver) {
		this.driver = driver;
		this.wait = new prodWaitUtility(driver);
		this.scroll = new prodScrollUtility(driver);
		this.product = new ProductPage(driver);
	}

}
