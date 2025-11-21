package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class propertyUtility {
	public String toReadDataFromPropertyfile(String keys) throws IOException {
	FileInputStream file = new FileInputStream("./src\\test\\resources\\commonData.properties");
	Properties prop=new Properties();
	prop.load(file);
	String value=prop.getProperty(keys);
	return value;
	}

}
