package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class Checkout00OrderReviewTests_negativeScenario extends TestBase {

    // Manual TC: OR12
    @Test(priority = 1, description = "Checkout is not possible with an empty cart")
    public void checkoutIsNotPossibleWithEmptyCart() {
        cart.open();
        Assert.assertEquals(cart.productsCount(), 0, "Cart should be empty");
        Assert.assertFalse(cart.isCheckoutButtonDisplayed(), "Proceed To Checkout is displayed for an empty cart");
    }

    // Manual TC: OR11
    @Test(priority = 2, description = "A very long comment is handled without any crash")
    public void veryLongCommentIsHandled() {
        registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");

        checkout.enterComment("Please deliver in the morning. ".repeat(33));   // about 1000 characters
        checkout.clickPlaceOrder();
        assertNoServerError();
        Assert.assertTrue(checkout.isPaymentPageOpened(), "Payment page was not opened");
    }
}

