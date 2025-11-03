package c.s.q.oc.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import c.s.q.oc.errors.AppErrors;
import c.s.q.oc.exceptions.BrowserExceptions;

public class DataFactory {
	protected WebDriver driver;
	Properties prop;
	
	public WebDriver initDriver(Properties prop) {
		String browserName=prop.getProperty("browser");
		System.out.println("given broser is "+browserName);
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver=new ChromeDriver();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			break;
		case "safari":
			driver=new SafariDriver();
			break;
		case "edge":
			driver=new EdgeDriver();
			break;
		default:
			System.out.println(AppErrors.INVALID_BROWSER_MSG+browserName+" is given");
			throw new BrowserExceptions("INVALID BROWSER "+browserName);
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(prop.getProperty("url"));
		return driver;
	}
	
	public Properties initProp() {
		prop=new Properties();
		try {
			FileInputStream fi=new FileInputStream(".\\src\\test\\resources\\configurations\\config.properties");
			prop.load(fi);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			throw new BrowserExceptions("prop files is not initalised");
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

}
