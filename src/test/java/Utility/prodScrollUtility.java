package Utility;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class prodScrollUtility {
	WebDriver driver;
	JavascriptExecutor js;

	public prodScrollUtility(WebDriver driver, JavascriptExecutor js) {
		this.driver = driver;
		this.js = (JavascriptExecutor) driver;
	}

	public void scrollToElment(WebElement elememnt) {

		js.executeScript("arguments[0].scrollIntoView(true);", elememnt);

	}

	public void clickOnElement(WebElement elememnt) {

		js.executeScript("arguments[0].click();", elememnt);

	}

}
