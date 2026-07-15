package Utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class prodSwitchUtility {
	
	
	WebDriver driver;
	
	public void switchWindows() {
		String parentWindow = driver.getWindowHandle();
		
		Set<String> childWindow = driver.getWindowHandles();
		for(String window : childWindow) {
			if(!window.equals(parentWindow)) {
				driver.switchTo().window(window);
			}
		}
		
	}

}
