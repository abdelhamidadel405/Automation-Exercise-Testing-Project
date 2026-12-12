package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginSignupPage;
import utils.TestData;

public class LogoutTests extends BaseTest {

    /** Steps 3-8 shared by every test: verify home, open login, log in, verify "Logged in as". */
    private HomePage loginWithValidCredentials() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible(), "Home page is not visible");

        LoginSignupPage loginPage = home.goToSignupLogin();
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "'Login to your account' is not visible");

        loginPage.login(TestData.EMAIL, TestData.PASSWORD);
        Assert.assertTrue(home.isLoggedInAsVisible(), "'Logged in as username' is not visible");
        Assert.assertTrue(home.getLoggedInAsText().toLowerCase().contains(TestData.USERNAME.toLowerCase()),
                "Wrong username in header: " + home.getLoggedInAsText());
        return home;
    }

    @Test(description = "LO1 - User can log out successfully after logging in with valid credentials")
    public void LO1_logoutSuccessfully() {
        HomePage home = loginWithValidCredentials();

        LoginSignupPage loginPage = home.clickLogout();

        Assert.assertTrue(loginPage.isOnLoginPage(), "User was not navigated to the login page");
        Assert.assertTrue(loginPage.isLoginTitleVisible(), "'Login to your account' is not visible after logout");
    }

    @Test(description = "LO2 - Header options change after logout")
    public void LO2_headerChangesAfterLogout() {
        HomePage home = loginWithValidCredentials();

        LoginSignupPage loginPage = home.clickLogout();

        Assert.assertTrue(loginPage.isSignupLoginVisible(), "'Signup / Login' is not displayed after logout");
        Assert.assertTrue(loginPage.isLogoutAbsent(), "'Logout' is still displayed");
        Assert.assertTrue(loginPage.isLoggedInAsAbsent(), "'Logged in as' is still displayed");
    }

    @Test(description = "LO3 - Browser Back button after logout must not restore the logged-in session")
    public void LO3_backButtonDoesNotRestoreSession() {
        HomePage home = loginWithValidCredentials();

        LoginSignupPage loginPage = home.clickLogout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "User was not navigated to the login page");

        driver.navigate().back();

        Assert.assertTrue(home.isSignupLoginVisible(), "'Signup / Login' is not visible after Back");
        Assert.assertTrue(home.isLoggedInAsAbsent(), "'Logged in as' is visible after Back (session restored!)");
    }

    @Test(description = "LO4 - User can log in again with the same credentials after logout")
    public void LO4_loginAgainAfterLogout() {
        HomePage home = loginWithValidCredentials();

        LoginSignupPage loginPage = home.clickLogout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "User was not navigated to the login page");

        loginPage.login(TestData.EMAIL, TestData.PASSWORD);

        Assert.assertTrue(home.isLoggedInAsVisible(), "'Logged in as username' is not visible after logging in again");
    }

    @Test(description = "LO5 - Protected pages are not accessible after logout")
    public void LO5_protectedPagesAfterLogout() {
        HomePage home = loginWithValidCredentials();

        LoginSignupPage loginPage = home.clickLogout();
        Assert.assertTrue(loginPage.isOnLoginPage(), "User was not navigated to the login page");

        loginPage.goToCart();

        Assert.assertTrue(loginPage.isSignupLoginVisible(), "'Signup / Login' is not displayed on the cart page");
        Assert.assertTrue(loginPage.isLoggedInAsAbsent(), "Username is displayed on the cart page");
        Assert.assertTrue(loginPage.isLogoutAbsent(), "'Logout' is displayed on the cart page");
    }
}
