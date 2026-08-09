package Config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	Properties prop = new Properties();
	
	
	public void readConfig() throws IOException {
		InputStream inputfile = getClass().getClassLoader().getResourceAsStream("Config/Config");
		
		
		prop.load(inputfile);
	}
	
	public String getBrowser() {
		return prop.getProperty("browser").trim();
	}
	public String getURl() {
		return prop.getProperty("url").trim();
	}
	public String getUserName() {
		return prop.getProperty("username");
	}
	public String getPassword() {
		return prop.getProperty("password");
	}
	

}
