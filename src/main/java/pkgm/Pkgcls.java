package pkgm;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Pkgcls {
	Properties prop;
	public Properties praperties() {
		prop=new Properties();
		try (FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\configurations\\config.properties")) {
		prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
		
	}

}
