package tests;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import data.UserData;

@Listeners(TestListener.class)
public class Checkout00AddressVerificationTests extends TestBase {

    private void assertContainsUserAddress(String addressText, UserData u, String section) {
        String text = addressText.toLowerCase();
        List<String> expected = Arrays.asList(u.firstName, u.lastName, u.company, u.address1, u.address2,
                u.city, u.state, u.zipcode, u.country, u.mobile);
        for (String value : expected) {
            Assert.assertTrue(text.contains(value.toLowerCase()),
                    section + " address does not contain: " + value + " | actual: " + addressText);
        }
    }

    // Manual TC: AV1 (site TC23)
    @Test(priority = 1, description = "Delivery address matches the registration address")
    public void deliveryAddressMatchesRegistration() {
        UserData user = registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        assertContainsUserAddress(checkout.deliveryAddress(), user, "Delivery");
    }

    // Manual TC: AV2 (site TC23)
    @Test(priority = 2, description = "Billing address matches the registration address")
    public void billingAddressMatchesRegistration() {
        UserData user = registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        assertContainsUserAddress(checkout.billingAddress(), user, "Billing");
    }

    // Manual TC: AV3
    @Test(priority = 3, description = "Delivery and billing addresses are the same")
    public void deliveryAndBillingAddressesAreTheSame() {
        registerNewUser();
        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        Assert.assertEquals(checkout.deliveryLines(), checkout.billingLines());
    }

    // Manual TC: AV4
    @Test(priority = 4, description = "Address of an existing account is displayed")
    public void addressOfExistingAccountIsDisplayed() {
        UserData user = registerNewUser();
        home.logout();
        login.login(user.email, user.password);
        Assert.assertTrue(home.isLoggedIn(), "User is not logged in");

        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened");
        assertContainsUserAddress(checkout.deliveryAddress(), user, "Delivery");
    }

    // Manual TC: AV5 + AV6 + AV7 (data driven)
    @DataProvider(name = "addressCases")
    public Object[][] addressCases() {
        String longAddress = "Very Long Street Name Number 1234567890 ".repeat(5).trim();   // about 200 characters
        return new Object[][] {
            { "special characters", "5 Street #12, Apt. 3 & Co.", "Block B" },
            { "empty address 2",    "12 Tahrir Street",           ""        },
            { "very long address",  longAddress,                  "Apt 5"   },
        };
    }

    @Test(priority = 5, dataProvider = "addressCases", description = "Unusual addresses are displayed correctly")
    public void unusualAddressIsDisplayedCorrectly(String caseName, String address1, String address2) {
        UserData user = UserData.newUser();
        user.address1 = address1;
        user.address2 = address2;
        registerNewUser(user);

        addProductsAndProceedToCheckout(1);
        Assert.assertTrue(checkout.isDisplayed(), "Checkout page was not opened: " + caseName);
        assertNoServerError();
        Assert.assertTrue(checkout.deliveryAddress().contains(address1),
                caseName + ": address is not displayed as entered | actual: " + checkout.deliveryAddress());
    }
}

