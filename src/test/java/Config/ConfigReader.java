package Config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	Properties prop = new Properties();
	
	
	public void readConfig() {
		InputStream input = getClass().getClassLoader().getResourceAsStream("config/config.properties");
		
		try {
			prop.load(input);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String getBrowser() {
		return prop.getProperty("browser").trim();
	}
	public String getURl() {
		return prop.getProperty("url").trim();
	}
	

}
