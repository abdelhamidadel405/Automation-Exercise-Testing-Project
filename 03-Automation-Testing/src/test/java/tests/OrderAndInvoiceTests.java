import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderAndInvoiceTests extends BaseTest {

    private final String userEmail = "ahmedmo@example.com";
    private final String userPassword = "AhmedMo";

    @Test(priority = 1)
    public void testOrderConfirmationAndInvoiceDownload() throws Exception {
        File invoiceFile = new File(downloadDir + File.separator + "invoice.txt");
        if (invoiceFile.exists()) {
            invoiceFile.delete();
        }

        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        page.enterCommentAndPlaceOrder("Order confirmation test");
        page.fillPaymentDetails("Ahmed Mo", "4111111111111111", "311", "12", "2028");
        page.clickPayAndConfirm();

        Assert.assertTrue(page.isOrderPlacedVisible());
        Assert.assertEquals(page.getOrderPlacedText(), "ORDER PLACED!");

        page.clickDownloadInvoice();

        int tries = 0;
        while (!invoiceFile.exists() && tries < 20) {
            Thread.sleep(500);
            tries++;
        }

        Assert.assertTrue(invoiceFile.exists());
        String content = new String(Files.readAllBytes(invoiceFile.toPath()), StandardCharsets.UTF_8);
        Assert.assertTrue(content.contains("Your total purchase amount is"));
        Assert.assertTrue(content.contains("Thank you"));
    }

    @Test(priority = 2)
    public void testGuestCheckoutShowsLoginModal() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.addBlueTopToCartAndOpenCart();
        page.clickProceedToCheckout();
        Assert.assertTrue(page.isCheckoutLoginModalVisible());
    }

    @Test(priority = 3)
    public void testInvalidInvoiceIdReturns404() {
        driver.get(baseUrl + "/download_invoice/abc");
        Assert.assertTrue(driver.getPageSource().contains("404") || driver.getPageSource().contains("Page not found"));
    }

    @Test(priority = 4)
    public void testEmptyCartCheckoutAccessBug() {
        OrderPaymentPage page = new OrderPaymentPage(driver, wait);
        page.login(userEmail, userPassword);
        driver.get(baseUrl + "/checkout");
        Assert.assertFalse(driver.getCurrentUrl().contains("/checkout"));
    }

    @Test(priority = 5)
    public void testGuestDownloadInvoiceDirectUrlBug() throws Exception {
        File invoiceFile = new File(downloadDir + File.separator + "invoice.txt");
        if (invoiceFile.exists()) {
            invoiceFile.delete();
        }

        driver.get(baseUrl + "/download_invoice/900");
        Thread.sleep(3000);
        Assert.assertFalse(invoiceFile.exists());
    }
}