package c.s.q.oc.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
private WebDriver driver;
	
	
	By userEmailId_input=By.id("input-email");
	By password_input=By.id("input-password");
	By forgottenPassword_link=By.linkText("Forgotten Password");
	By login_btn=By.xpath("//input[@value='Login']");
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	//doLogoExists();
	public String getLoginPageTitle() {
		return driver.getTitle(); 
	}
	public String getLoginPageURL() {
		return driver.getCurrentUrl(); 
	}
	public boolean isForgotPwdLinkExists() {
		return driver.findElement(forgottenPassword_link).isDisplayed();
	}
	public String doLogin(String userName,String pwd) {
		driver.findElement(userEmailId_input).sendKeys(userName);
		driver.findElement(password_input).sendKeys(pwd);
		driver.findElement(login_btn).click();
		String accTitle=driver.getTitle();
		System.out.println("the acctual title is "+accTitle);
		return accTitle;
				
	}

}
