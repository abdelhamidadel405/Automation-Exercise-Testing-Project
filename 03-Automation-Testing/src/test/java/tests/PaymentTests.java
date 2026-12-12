import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTests extends BaseTest {

    private final String userEmail = "ahmedmo@example.com";
    private final String userPassword = "AhmedMo";

    @Test(priority = 1)
    public void testValidPayment() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        page.enterCommentAndPlaceOrder("Please deliver on time");
        page.fillPaymentDetails("Ahmed Mo", "4111111111111111", "311", "12", "2028");
        page.clickPayAndConfirm();
        Assert.assertTrue(page.isOrderPlacedVisible());
        Assert.assertEquals(page.getOrderPlacedText(), "ORDER PLACED!");
    }

    @Test(priority = 2)
    public void testPaymentMissingNameOnCard() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        page.enterCommentAndPlaceOrder("Test");
        page.fillPaymentDetails("", "4111111111111111", "311", "12", "2028");
        page.clickPayAndConfirm();
        Assert.assertFalse(page.getNameOnCardValidationMessage().isEmpty());
    }

    @Test(priority = 3)
    public void testPaymentLettersInCardNumberBug() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        page.enterCommentAndPlaceOrder("Test");
        page.fillPaymentDetails("Ahmed Mo", "abcdefghijklmnop", "311", "12", "2028");
        page.clickPayAndConfirm();
        Assert.assertFalse(page.isOrderPlacedVisible());
    }

    @Test(priority = 4)
    public void testPaymentExpiredDateAndInvalidMonthBug() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        page.enterCommentAndPlaceOrder("Test");
        page.fillPaymentDetails("Ahmed Mo", "4111111111111111", "311", "13", "2020");
        page.clickPayAndConfirm();
        Assert.assertFalse(page.isOrderPlacedVisible());
    }

    @Test(priority = 5)
    public void testPaymentLettersInCvcBug() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        page.enterCommentAndPlaceOrder("Test");
        page.fillPaymentDetails("Ahmed Mo", "4111111111111111", "ab", "12", "2028");
        page.clickPayAndConfirm();
        Assert.assertFalse(page.isOrderPlacedVisible());
    }
}