package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

/// Manual test cases IL01, IL02, IL05
public class LoginTests_negativeScenario extends TestBase {

	private static final String LOGIN_ERROR_MESSAGE = "Your email or password is incorrect!";

	/// The login must fail with 'Your email or password is incorrect!'
	private void assertLoginFailsWithErrorMessage(String email, String password) {
		login(email, password);

		Assert.assertEquals(loginObject.failedMessageText(), LOGIN_ERROR_MESSAGE);
		Assert.assertFalse(homeObject.isLoggedIn(1), "The user is logged in");
	}

	@Test(description = "IL01 - Valid Email and Wrong Password")
	public void testLogin_ValidEmailAndWrongPassword() {
		assertLoginFailsWithErrorMessage(EXISTING_EMAIL, "Wrong@999");
	}

	@Test(description = "IL02 - Unregistered Email and Any Password")
	public void testLogin_UnregisteredEmail() {
		assertLoginFailsWithErrorMessage("abdelhamid.notfound@example.com", PASSWORD);
	}

	@Test(description = "IL05 - SQL Injection in Password")
	public void testLogin_SqlInjectionInPassword() {
		assertLoginFailsWithErrorMessage(EXISTING_EMAIL, "' OR '1'='1");
	}
}
