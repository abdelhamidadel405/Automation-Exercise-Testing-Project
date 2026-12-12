package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import data.UserData;

@Listeners(TestListener.class)
public class Checkout00CheckoutLoginTests_happyScenario extends TestBase {

    // Manual TC: CL1 (site TC16)
    @Test(priority = 1, description = "User can login first then checkout")
    public void loginBeforeCheckout() {
        UserData user = registerNewUser();
        home.logout();

        login.login(user.email, user.password);
        Assert.assertTrue(home.isLoggedIn(), "User is not logged in");

        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        Assert.assertTrue(checkout.isAddressDetailsDisplayed(), "Address Details not displayed");
        Assert.assertTrue(checkout.isReviewOrderDisplayed(), "Review Your Order not displayed");
    }

    // Manual TC: CL2
    @Test(priority = 2, description = "User can login from the checkout popup")
    public void loginFromCheckoutPopup() {
        UserData user = registerNewUser();
        home.logout();

        home.addProductToCart(1);
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isRegisterLoginPopupDisplayed(), "Register / Login popup was not displayed");
        cart.clickRegisterLogin();

        login.login(user.email, user.password);
        Assert.assertTrue(home.isLoggedIn(), "User is not logged in");

        home.clickCart();
        cart.proceedToCheckout();
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
    }

    // Manual TC: CL3 (site TC20)
    @Test(priority = 3, description = "Cart product is kept after login")
    public void cartProductIsKeptAfterLogin() {
        UserData user = registerNewUser();
        home.logout();

        home.addProductToCart(1);
        String expected = home.productName(1);
        home.closeCartPopup();

        home.clickSignupLogin();
        login.login(user.email, user.password);
        Assert.assertTrue(home.isLoggedIn(), "User is not logged in");

        home.clickCart();
        Assert.assertTrue(cart.productNames().contains(expected), "Product was lost after login");
    }
}

