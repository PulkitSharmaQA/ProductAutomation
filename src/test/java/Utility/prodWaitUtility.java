package Utility;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class prodWaitUtility {
	
	WebDriver driver;
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	
	
	public WebElement visibilityWaitForElement(By element) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	public List<WebElement>  visibilityWaitForMultipleElement(By element) {
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(element));
	}
	
	public WebElement clickWaitForElement(By element) {
		return  wait.until(ExpectedConditions.elementToBeClickable(element));
	}
		
	
	

}
