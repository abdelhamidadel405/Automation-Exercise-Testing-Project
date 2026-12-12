package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

/// Manual test cases EM01, EM02, EM06 (registering with an email that already exists)
public class RegisterTests_negativeScenario extends TestBase {

	private static final String EXISTING_EMAIL_MESSAGE = "Email Address already exist!";

	@Test(description = "EM01 - Existing Email with Same Name")
	public void testRegister_ExistingEmailWithSameName() {
		startRegister("Abdelhamid Adel", EXISTING_EMAIL);

		Assert.assertEquals(registerObject.failedMessageText(), EXISTING_EMAIL_MESSAGE);
		Assert.assertTrue(registerObject.isSignupFormVisible(), "The user is not on the 'Signup / Login' page");
	}

	@Test(description = "EM02 - Existing Email with Different Name")
	public void testRegister_ExistingEmailWithDifferentName() {
		startRegister("Another Tester", EXISTING_EMAIL);

		Assert.assertEquals(registerObject.failedMessageText(), EXISTING_EMAIL_MESSAGE);
		Assert.assertFalse(registerObject.isEnterAccountInformationDisplayed(1),
				"'ENTER ACCOUNT INFORMATION' page is displayed");
	}

	@Test(description = "EM06 - Correct Email after Error")
	public void testRegister_CorrectEmailAfterError() {
		startRegister("Abdelhamid Adel", EXISTING_EMAIL);
		Assert.assertEquals(registerObject.failedMessageText(), EXISTING_EMAIL_MESSAGE);

		registerObject.userCanRegister("Abdelhamid Adel", uniqueEmail("em06"));
		Assert.assertTrue(registerObject.isEnterAccountInformationDisplayed(10),
				"'ENTER ACCOUNT INFORMATION' page is not displayed");
	}
}
