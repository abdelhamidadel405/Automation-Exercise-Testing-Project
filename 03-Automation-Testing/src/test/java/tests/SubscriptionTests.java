import org.testng.Assert;
import org.testng.annotations.Test;

public class SubscriptionTests extends BaseTest {

    @Test(priority = 1)
    public void testValidSubscription() {
        SubscriptionPage subPage = new SubscriptionPage(driver, wait);
        subPage.subscribe("ahmedmo" + System.currentTimeMillis() + "@example.com");
        Assert.assertTrue(subPage.isSuccessMessageVisible());
        Assert.assertEquals(subPage.getSuccessMessageText(), "You have been successfully subscribed!");
    }

    @Test(priority = 2)
    public void testSubscriptionUppercaseEmail() {
        SubscriptionPage subPage = new SubscriptionPage(driver, wait);
        subPage.subscribe("AHMEDMO" + System.currentTimeMillis() + "@EXAMPLE.COM");
        Assert.assertTrue(subPage.isSuccessMessageVisible());
    }

    @Test(priority = 3)
    public void testSubscriptionEmptyEmail() {
        SubscriptionPage subPage = new SubscriptionPage(driver, wait);
        subPage.subscribe("");
        Assert.assertFalse(subPage.getEmailValidationMessage().isEmpty());
    }

    @Test(priority = 4)
    public void testSubscriptionEmailWithSpace() {
        SubscriptionPage subPage = new SubscriptionPage(driver, wait);
        subPage.subscribe("ahmed mo@example.com");
        Assert.assertFalse(subPage.getEmailValidationMessage().isEmpty());
    }

    @Test(priority = 5)
    public void testSubscriptionDoubleAt() {
        SubscriptionPage subPage = new SubscriptionPage(driver, wait);
        subPage.subscribe("ahmed@@example.com");
        Assert.assertFalse(subPage.getEmailValidationMessage().isEmpty());
    }

    @Test(priority = 6)
    public void testSubscriptionWithoutTldBug() {
        SubscriptionPage subPage = new SubscriptionPage(driver, wait);
        subPage.subscribe("ahmed@example");
        Assert.assertFalse(subPage.isSuccessMessageVisible());
    }
}