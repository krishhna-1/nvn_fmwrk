package c.s.q.oc.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import c.s.q.oc.base.BaseTest;
import c.s.q.oc.constants.AppConstants;

public class LoginPageTest extends BaseTest {

	@Test
	public void loginPageTest() {
	String acctualTitle=loginPage.getLoginPageTitle();
	Assert.assertEquals(acctualTitle,AppConstants.LOGIN_PAGE_TITLE);
	}
	@Test
	public void loginPageURLTest() {
		String acctualURL=loginPage.getLoginPageURL();
		Assert.assertTrue(acctualURL.contains(AppConstants.LOGIN_PAGE_FRACTION_URL));
	}
	@Test
	public void forgotPwdLinkExistsTest() {
		Assert.assertTrue(loginPage.isForgotPwdLinkExists());
	}
	@Test(priority = Integer.MAX_VALUE)
	public void loginTest() {
		String accTitle=loginPage.doLogin(prop.getProperty("usrName"),
				prop.getProperty("pwd"));
		Assert.assertEquals(accTitle, AppConstants.MY_ACCOUNT_PAGE_TITLE);
	}
}
