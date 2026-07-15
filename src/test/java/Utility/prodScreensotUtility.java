package Utility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class prodScreensotUtility {
	WebDriver driver;
	public void getScreensot() throws IOException {
		TakesScreenshot sc = (TakesScreenshot)driver;
		File src = sc.getScreenshotAs(OutputType.FILE);
		File path = new File(System.getProperty("user.dir") 
				+ File.separator + "productionScreensots");
		String fullPath = path.getAbsolutePath() +
				File.separator + System.currentTimeMillis() + ".jpeg";
		
		Files.copy(src, new File(fullPath));
				
	}

}
