package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

/// Manual test cases VL01, VL03, VL07
public class LoginTests_happyScenario extends TestBase {

	@Test(description = "VL01 - Login Page Load")
	public void testLogin_LoginPageLoad() {
		Assert.assertTrue(homeObject.isHomeVisible(), "Home page is not visible");

		homeObject.openLoginPage();

		Assert.assertEquals(loginObject.loginMessageText(), "Login to your account");
		Assert.assertTrue(loginObject.isLoginFormVisible(),
				"Email Address, Password and 'Login' button are not all visible");
	}

	@Test(description = "VL03 - Valid Email and Valid Password")
	public void testLogin_ValidEmailAndValidPassword() {
		login(EXISTING_EMAIL, PASSWORD);

		Assert.assertTrue(homeObject.isLoggedIn(10), "'Logged in as username' is not visible");
		Assert.assertFalse(homeObject.loggedInUserName().isEmpty(), "The user name is not displayed");
	}

	@Test(description = "VL07 - Login using Enter Key")
	public void testLogin_UsingEnterKey() {
		openLoginPage();
		loginObject.typeEmail(EXISTING_EMAIL);
		loginObject.typePassword(PASSWORD);
		loginObject.pressEnterInPasswordField();

		Assert.assertTrue(homeObject.isLoggedIn(10), "Pressing 'Enter' did not log the user in");
	}
}
