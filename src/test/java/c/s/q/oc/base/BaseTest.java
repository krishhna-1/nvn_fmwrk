package c.s.q.oc.base;


import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import c.s.q.oc.factory.DataFactory;
import c.s.q.oc.pages.LoginPage;

public class BaseTest {
	WebDriver driver;
	DataFactory df;
	protected Properties prop;
	protected LoginPage loginPage;
	@BeforeTest
	public void setup() {
		df=new DataFactory();
		prop=df.initProp();
		driver=df.initDriver(prop);
		loginPage=new LoginPage(driver);
	}
	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
