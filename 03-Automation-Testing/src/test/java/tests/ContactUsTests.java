package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;
import utils.TestData;

public class ContactUsTests extends BaseTest {

    /** Steps 3-5: verify home, open Contact Us, verify "GET IN TOUCH". */
    private ContactUsPage openContactUs() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible(), "Home page is not visible");

        ContactUsPage contact = home.goToContactUs();
        Assert.assertTrue(contact.isGetInTouchVisible(), "'GET IN TOUCH' is not visible");
        return contact;
    }

    @Test(description = "CU1 - Submit the contact form with a file attached")
    public void CU1_submitWithFile() {
        ContactUsPage contact = openContactUs();

        contact.fillForm(TestData.CONTACT_NAME, TestData.EMAIL, TestData.CONTACT_SUBJECT, TestData.CONTACT_MESSAGE);
        contact.uploadFile(TestData.SAMPLE_FILE);
        contact.clickSubmit();
        contact.acceptAlert();                                   // click "OK" on the popup

        Assert.assertTrue(contact.isSuccessMessageVisible(), "Success message is not visible");
        Assert.assertEquals(contact.getSuccessMessageText(), TestData.SUCCESS_CONTACT);

        HomePage home = contact.clickHome();
        Assert.assertTrue(home.isOnHomePage(), "User did not land on the home page");
    }

    @Test(description = "CU2 - Submit the contact form without uploading a file")
    public void CU2_submitWithoutFile() {
        ContactUsPage contact = openContactUs();

        contact.fillForm(TestData.CONTACT_NAME, TestData.EMAIL, TestData.CONTACT_SUBJECT, TestData.CONTACT_MESSAGE);
        contact.clickSubmit();
        contact.acceptAlert();

        Assert.assertTrue(contact.isSuccessMessageVisible(), "Success message is not visible");
        Assert.assertEquals(contact.getSuccessMessageText(), TestData.SUCCESS_CONTACT);

        HomePage home = contact.clickHome();
        Assert.assertTrue(home.isOnHomePage(), "User did not land on the home page");
    }

    @Test(description = "CU3 - Form cannot be submitted with a blank name")
    public void CU3_blankName() {
        ContactUsPage contact = openContactUs();

        contact.fillForm("", TestData.EMAIL, TestData.CONTACT_SUBJECT, TestData.CONTACT_MESSAGE);
        contact.uploadFile(TestData.SAMPLE_FILE);
        contact.clickSubmit();
        contact.acceptPopupIfAny();

        Assert.assertFalse(contact.isSuccessMessageShownWithin(3),
                "BUG: form was submitted with a blank name");
    }

    @Test(description = "CU4 - Form cannot be submitted with an invalid email format")
    public void CU4_invalidEmail() {
        ContactUsPage contact = openContactUs();

        contact.fillForm(TestData.CONTACT_NAME, TestData.INVALID_EMAIL, TestData.CONTACT_SUBJECT, TestData.CONTACT_MESSAGE);
        contact.uploadFile(TestData.SAMPLE_FILE);
        contact.clickSubmit();
        contact.acceptPopupIfAny();

        Assert.assertFalse(contact.isSuccessMessageShownWithin(3),
                "BUG: form was submitted with an invalid email");
    }

    @Test(description = "CU5 - Form is not submitted when the confirmation popup is cancelled")
    public void CU5_cancelPopup() {
        ContactUsPage contact = openContactUs();

        contact.fillForm(TestData.CONTACT_NAME, TestData.EMAIL, TestData.CONTACT_SUBJECT, TestData.CONTACT_MESSAGE);
        contact.uploadFile(TestData.SAMPLE_FILE);
        contact.clickSubmit();
        contact.dismissAlert();                                  // click "Cancel" on the popup

        Assert.assertFalse(contact.isSuccessMessageShownWithin(3), "Form was submitted after Cancel");
        Assert.assertTrue(contact.isStillOnContactPage(), "User left the Contact Us page");
    }
}
