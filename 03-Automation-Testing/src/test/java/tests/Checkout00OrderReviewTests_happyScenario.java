package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.PageBase;

@Listeners(TestListener.class)
public class Checkout00OrderReviewTests_happyScenario extends TestBase {

    // Manual TC: OR1
    @Test(priority = 1, description = "Product details are displayed in Review Your Order")
    public void productDetailsAreDisplayedInReview() {
        registerNewUser();
        home.addProductToCart(1);
        String expectedName = home.productName(1);
        home.viewCartFromPopup();
        cart.proceedToCheckout();
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");

        Assert.assertEquals(checkout.productNames().size(), 1, "Review should contain one product");
        Assert.assertEquals(checkout.productNames().get(0), expectedName);
        Assert.assertFalse(checkout.productPrices().get(0).isEmpty(), "Price is empty");
        Assert.assertEquals(checkout.productQuantities().get(0), "1");
        Assert.assertFalse(checkout.productTotals().get(0).isEmpty(), "Total is empty");
    }

    // Manual TC: OR2
    @Test(priority = 2, description = "Review Your Order matches the Cart")
    public void reviewMatchesCart() {
        registerNewUser();
        home.addProductToCart(1);
        home.closeCartPopup();
        home.addProductToCart(1);            // quantity 2
        home.viewCartFromPopup();

        List<String> cartNames = cart.productNames();
        List<String> cartQuantities = cart.productQuantities();
        List<String> cartTotals = cart.productTotals();

        cart.proceedToCheckout();
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        Assert.assertEquals(checkout.productNames(), cartNames, "Names are different");
        Assert.assertEquals(checkout.productQuantities(), cartQuantities, "Quantities are different");
        Assert.assertEquals(checkout.productTotals(), cartTotals, "Totals are different");
    }

    // Manual TC: OR3
    @Test(priority = 3, description = "Total amount equals the sum of all product totals")
    public void totalAmountEqualsSumOfProducts() {
        registerNewUser();
        addProductsAndProceedToCheckout(1, 2);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");

        List<String> totals = checkout.productTotals();
        Assert.assertEquals(totals.size(), 2, "Review should contain two products");
        int sum = 0;
        for (String t : totals) {
            sum += PageBase.toNumber(t);
        }
        Assert.assertEquals(PageBase.toNumber(checkout.totalAmount()), sum, "Total Amount is not the sum of the products");
    }

    // Manual TC: OR4
    @Test(priority = 4, description = "Comment can be added and Place Order opens the payment page")
    public void placeOrderWithComment() {
        registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");

        checkout.enterComment("Please deliver in the morning");
        checkout.clickPlaceOrder();
        Assert.assertTrue(checkout.isPaymentPageOpened(), "Payment page was not opened");
    }

    // Manual TC: OR5
    @Test(priority = 5, description = "Order can be placed without a comment")
    public void placeOrderWithoutComment() {
        registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");

        checkout.clickPlaceOrder();
        Assert.assertTrue(checkout.isPaymentPageOpened(), "Payment page was not opened");
    }
}

