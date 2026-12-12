package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

/// Manual test cases SU02, SU34, SU36
public class RegisterTests_happyScenario extends TestBase {

	@Test(description = "SU02 - Valid Name and Valid Email")
	public void testRegister_ValidNameAndValidEmail() {
		startRegister("Abdelhamid Adel", uniqueEmail("su02"));
		Assert.assertTrue(registerObject.isEnterAccountInformationDisplayed(10),
				"'ENTER ACCOUNT INFORMATION' page is not displayed");
	}

	@Test(description = "SU34 - Create Account with All Fields")
	public void testRegister_AllFieldsWithNewEmail() {
		goToEnterAccountInformationPage();

		registerObject.userCanEnterAccountInformation("Mr.", "Test@12345", "15", "May", "1999", "Abdelhamid", "Adel",
				"QA Team", "15 Tahrir Street", "Floor 3", "United States", "California", "Los Angeles", "90001",
				"2025550143");

		Assert.assertTrue(registerObject.isAccountCreated(10), "'ACCOUNT CREATED!' is not visible");
	}

	@Test(description = "SU36 - Delete Account")
	public void testRegister_DeleteAccount() {
		registerNewAccount();

		registerObject.userCanDeleteAccount();
		Assert.assertTrue(registerObject.isAccountDeleted(10), "'ACCOUNT DELETED!' is not displayed");

		registerObject.userCanContinue();
		Assert.assertTrue(homeObject.isHomeVisible(), "The user is not redirected to the Home Page");
		Assert.assertTrue(homeObject.isLoginOrRegisterLinkPresent(), "'Signup / Login' is not displayed (the user is not logged out)");
		Assert.assertFalse(homeObject.isLogoutPresent(), "'Logout' is still displayed");
	}
}
