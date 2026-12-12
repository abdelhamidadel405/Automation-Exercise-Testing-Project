package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import data.UserData;

@Listeners(TestListener.class)
public class Checkout00CheckoutRegistrationTests_negativeScenario extends TestBase {

    // Manual TC: CR5
    @Test(priority = 1, description = "Existing email cannot be used to register")
    public void existingEmailIsRejected() {
        UserData user = registerNewUser();
        home.logout();

        home.clickSignupLogin();
        login.signup("Another Name", user.email);
        Assert.assertEquals(login.getSignupError(), "Email Address already exist!");
    }

    // Manual TC: CR6 + CR7 (data driven)
    @DataProvider(name = "invalidSignupData")
    public Object[][] invalidSignupData() {
        return new Object[][] {
            { "",       "",                         "empty name and email" },
            { "Mohamed Sallam", "mohamed@",           "invalid email format" },
            { "",       "valid_user@example.com",   "empty name" },
        };
    }

    @Test(priority = 2, dataProvider = "invalidSignupData", description = "Invalid signup data is rejected")
    public void invalidSignupDataIsRejected(String name, String email, String caseName) {
        home.clickSignupLogin();
        login.signup(name, email);
        Assert.assertFalse(login.urlContains("/signup"), "User moved to account information page: " + caseName);
    }

    // Manual TC: CR8
    @Test(priority = 3, description = "Account cannot be created with empty mandatory fields")
    public void emptyMandatoryFieldsAreRejected() {
        UserData user = UserData.newUser();
        home.clickSignupLogin();
        login.signup(user.name, user.email);

        register.clickCreateAccount();        // nothing is filled
        Assert.assertFalse(register.isAccountCreated(), "Account was created with empty mandatory fields");
        Assert.assertTrue(register.urlContains("/signup"), "User left the account information page");
    }

    // Manual TC: CR10
    @Test(priority = 4, description = "Deleted account cannot login")
    public void deletedAccountCannotLogin() {
        UserData user = registerNewUser();
        home.deleteAccount();
        Assert.assertTrue(register.isAccountDeleted(), "ACCOUNT DELETED! was not displayed");
        accountDeleted = true;

        home.open();
        home.clickSignupLogin();
        login.login(user.email, user.password);
        Assert.assertEquals(login.getLoginError(), "Your email or password is incorrect!");
    }
}

