package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import data.UserData;

@Listeners(TestListener.class)
public class Checkout00CheckoutRegistrationTests_happyScenario extends TestBase {

    // Manual TC: CR1 (site TC14)
    @Test(priority = 1, description = "User can register from the checkout popup")
    public void registerWhileCheckout() {
        home.addProductToCart(1);
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isRegisterLoginPopupDisplayed(), "Register / Login popup was not displayed");
        cart.clickRegisterLogin();

        UserData user = UserData.newUser();
        currentUser = user;
        login.signup(user.name, user.email);
        register.fillAccountInformation(user);
        register.clickCreateAccount();
        Assert.assertTrue(register.isAccountCreated(), "ACCOUNT CREATED! was not displayed");
        register.clickContinue();
        Assert.assertTrue(home.isLoggedIn(), "User is not logged in");

        home.clickCart();
        cart.proceedToCheckout();
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        Assert.assertTrue(checkout.isAddressDetailsDisplayed(), "Address Details not displayed");
        Assert.assertTrue(checkout.isReviewOrderDisplayed(), "Review Your Order not displayed");
    }

    // Manual TC: CR2
    @Test(priority = 2, description = "Continue On Cart keeps the user on the Cart page")
    public void continueOnCartKeepsUserOnCartPage() {
        home.addProductToCart(1);
        String expected = home.productName(1);
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isRegisterLoginPopupDisplayed(), "Popup was not displayed");

        cart.clickContinueOnCart();
        Assert.assertTrue(cart.urlContains("/view_cart"), "User left the Cart page");
        Assert.assertTrue(cart.productNames().contains(expected), "Product is not displayed in the cart");
    }

    // Manual TC: CR3
    @Test(priority = 3, description = "Cart product is kept after registration")
    public void cartProductIsKeptAfterRegistration() {
        home.addProductToCart(1);
        String expected = home.productName(1);
        home.closeCartPopup();
        home.addProductToCart(1);            // quantity becomes 2
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(cart.isRegisterLoginPopupDisplayed(), "Popup was not displayed");
        cart.clickRegisterLogin();

        UserData user = UserData.newUser();
        currentUser = user;
        login.signup(user.name, user.email);
        register.fillAccountInformation(user);
        register.clickCreateAccount();
        Assert.assertTrue(register.isAccountCreated(), "ACCOUNT CREATED! was not displayed");
        register.clickContinue();

        home.clickCart();
        Assert.assertEquals(cart.productNames().size(), 1, "Cart should contain one product row");
        Assert.assertEquals(cart.productNames().get(0), expected);
        Assert.assertEquals(cart.productQuantities().get(0), "2", "Quantity was not kept");
    }

    // Manual TC: CR4 (site TC15)
    @Test(priority = 4, description = "User can register first then checkout")
    public void registerBeforeCheckout() {
        registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        Assert.assertTrue(checkout.isAddressDetailsDisplayed(), "Address Details not displayed");
        Assert.assertTrue(checkout.isReviewOrderDisplayed(), "Review Your Order not displayed");
    }

    // Manual TC: CR9
    @Test(priority = 5, description = "Account can be deleted after registration")
    public void deleteAccountAfterRegistration() {
        registerNewUser();
        home.deleteAccount();
        Assert.assertTrue(register.isAccountDeleted(), "ACCOUNT DELETED! was not displayed");
        accountDeleted = true;
    }
}

