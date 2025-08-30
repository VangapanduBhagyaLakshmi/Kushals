package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	
	
	public String getDataFromPropertyFile (String key) throws IOException {
		FileInputStream fis =new FileInputStream("./src/test/resources/CommonData.properties");
		Properties prop=new Properties();
	    prop.load(fis);
	    String data = prop.getProperty(key);
	    return data;
	   
	}

	
//
//	public String getDataFromPropertyFilePhno (String key) throws IOException {
//		FileInputStream fis =new FileInputStream("./src/test/resources/CommonData1.properties");
//		Properties prop=new Properties();
//	    prop.load(fis);
//	    String data = prop.getProperty(key);
//	    return data;
//	   
//	}
}
