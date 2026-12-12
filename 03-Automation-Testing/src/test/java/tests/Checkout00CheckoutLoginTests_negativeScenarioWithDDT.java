package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import data.UserData;

@Listeners(TestListener.class)
public class Checkout00CheckoutLoginTests_negativeScenarioWithDDT extends TestBase {

    private static final String LOGIN_ERROR = "Your email or password is incorrect!";

    // Manual TC: CL5 + CL6 + CL7 (data driven)
    // third value: true  = the site must show the error message
    //              false = the browser blocks the form (user stays on the login page)
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
            { "notregistered_123@example.com", "Test@12345", true,  "non-registered email" },
            { "",                              "",           false, "empty email and password" },
            { "mohamed@",                      "Test@12345", false, "invalid email format" },
        };
    }

    @Test(priority = 1, dataProvider = "invalidLoginData", description = "Invalid login data is rejected")
    public void invalidLoginIsRejected(String email, String password, boolean errorMessageExpected, String caseName) {
        home.clickSignupLogin();
        login.login(email, password);

        if (errorMessageExpected) {
            Assert.assertEquals(login.getLoginError(), LOGIN_ERROR, caseName);
        }
        Assert.assertTrue(login.urlContains("/login"), "User left the login page: " + caseName);
        Assert.assertFalse(home.isLoggedInNow(), "User was logged in: " + caseName);
    }

    // Manual TC: CL4
    @Test(priority = 2, description = "Login with a wrong password is rejected")
    public void wrongPasswordIsRejected() {
        UserData user = registerNewUser();
        home.logout();

        login.login(user.email, "Wrong@999");
        Assert.assertEquals(login.getLoginError(), LOGIN_ERROR);
        Assert.assertFalse(home.isLoggedInNow(), "User was logged in with a wrong password");
    }

    // Manual TC: CL8
    @Test(priority = 3, description = "Checkout asks for login after logout")
    public void checkoutAfterLogoutAsksForLogin() {
        registerNewUser();
        home.logout();

        home.addProductToCart(1);
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isRegisterLoginPopupDisplayed(), "Register / Login popup was not displayed");
        Assert.assertFalse(cart.urlContains("/checkout"), "Checkout page was opened without login");
    }

    // Manual TC: CL9
    @Test(priority = 4, description = "Guest cannot open checkout without login")
    public void guestCannotOpenCheckout() {
        home.addProductToCart(1);
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isRegisterLoginPopupDisplayed(), "Register / Login popup was not displayed");
        Assert.assertFalse(cart.urlContains("/checkout"), "Checkout page was opened for a guest");
    }
}

