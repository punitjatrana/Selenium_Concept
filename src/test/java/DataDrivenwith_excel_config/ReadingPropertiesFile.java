package DataDrivenwith_excel_config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {
		//location of properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties");
		
		//loading properties file
		Properties poj=new Properties();
		poj.load(file);
		
		//Reading data from properties file
		String url=poj.getProperty("apurl");
		String email=poj.getProperty("email");
		String pwd=poj.getProperty("password");
		String orid=poj.getProperty("orderid");
		String custid=poj.getProperty("customerid");
		
		//System.out.println(url+" "+email+" "+pwd+" "+orid+" "+custid);
		//Reading all the keys from properties file
		
//		Set<String> keys=poj.stringPropertyNames();
//		System.out.println(keys);
		
		Set<Object> Keys =poj.keySet();
		System.out.println(Keys);
	Collection<Object> values = poj.values();
	System.out.println(values);
	
	file.close();

	}

}
