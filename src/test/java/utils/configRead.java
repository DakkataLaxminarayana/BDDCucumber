package utils;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configRead {
	
	public static Properties properties;
	
	public static Properties init_prop() {
		properties  = new Properties();
		 try {
			 FileInputStream ip = new FileInputStream("src\\test\\resources\\ConfigFiles\\config.properties");
			 properties.load(ip);
		 }catch (IOException  e) {
			 e.printStackTrace();
		}
		return properties;
		
	}

}
