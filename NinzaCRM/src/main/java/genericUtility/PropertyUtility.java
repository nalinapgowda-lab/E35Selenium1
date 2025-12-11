package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtility {
	
	public String toReadDataFromPropertiesfile(String key) throws IOException {
		FileInputStream fis = new FileInputStream("./src\\main\\resources\\commonData.properties");
		Properties pro = new Properties();
		pro.load(fis);
		String value = pro.getProperty(key);
		return value;
	}

}
