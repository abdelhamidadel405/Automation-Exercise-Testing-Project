package tests;

import java.util.concurrent.atomic.AtomicInteger;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

/// The parent of all test classes: opens/closes the browser and has helper methods
public class TestBase {
	protected WebDriver driver;
	protected HomePage homeObject;
	protected LoginPage loginObject;
	protected RegisterPage registerObject;

	protected static final String BASE_URL = "https://automationexercise.com/";
	protected static final String USER_NAME = "Abdelhamid Adel";
	protected static final String PASSWORD = "123456";

	/// The registered account used by the login / existing-email tests (it was created during the manual testing)
	protected static final String EXISTING_EMAIL = "abdelhamid123@test.com";

	/// Demo mode: how long the browser stays open after the test ends, so you can see the result (0 = no wait)
	protected static final int END_PAUSE_MS = 4000;

	/// True only when the current test created a new account (only such accounts are deleted after the test)
	protected boolean createdAccount;

	private static final AtomicInteger counter = new AtomicInteger();

	/// Before every test: open a new browser and go to the website
	@BeforeMethod
	public void openWebsite() {
		createdAccount = false;
		driver = createDriver();
		homeObject = new HomePage(driver);
		loginObject = new LoginPage(driver);
		registerObject = new RegisterPage(driver);
		driver.get(BASE_URL);
	}

	/// After every test: delete the account ONLY if this test created it, then close the browser
	@AfterMethod(alwaysRun = true)
	public void closeWebsite() {
		try {
			Thread.sleep(END_PAUSE_MS);
			if (createdAccount && homeObject.isDeleteAccountPresent()) {
				registerObject.userCanDeleteAccount();
				registerObject.isAccountDeleted(5);
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (Exception e) {
			System.out.println("Cleanup skipped: " + e.getMessage());
		} finally {
			driver.quit();
		}
	}

	protected static WebDriver createDriver() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized", "--disable-notifications");
		options.setPageLoadStrategy(PageLoadStrategy.EAGER);
		return new ChromeDriver(options);
	}

	/// A new email that was never registered before
	protected static String uniqueEmail(String prefix) {
		return "abdelhamid.qa." + prefix + "." + System.currentTimeMillis() + counter.incrementAndGet()
				+ "@example.com";
	}

	/// From the Home Page click 'Signup / Login' (like a real user, without reloading the website)
	protected void openLoginPage() {
		homeObject.openLoginPage();
		Assert.assertTrue(loginObject.isLoginFormVisible(), "'Signup / Login' page is not displayed");
	}

	protected void startRegister(String name, String email) {
		openLoginPage();
		registerObject.userCanRegister(name, email);
	}

	protected void login(String email, String password) {
		openLoginPage();
		loginObject.userCanLogin(email, password);
	}

	/// Opens the 'ENTER ACCOUNT INFORMATION' page with a new email
	protected void goToEnterAccountInformationPage() {
		startRegister(USER_NAME, uniqueEmail("new"));
		Assert.assertTrue(registerObject.isEnterAccountInformationDisplayed(10),
				"'ENTER ACCOUNT INFORMATION' page is not displayed");
	}

	/// Registers a new account with the mandatory fields and clicks 'Continue' (the user ends up logged in)
	protected void registerNewAccount() {
		goToEnterAccountInformationPage();
		registerObject.userCanEnterAccountInformation(PASSWORD, "Abdelhamid", "Adel", "15 Tahrir Street",
				"United States", "California", "Los Angeles", "90001", "2025550143");
		Assert.assertTrue(registerObject.isAccountCreated(10), "'ACCOUNT CREATED!' is not displayed");
		createdAccount = true;
		registerObject.userCanContinue();
		Assert.assertTrue(homeObject.isLoggedIn(10), "The user is not logged in after account creation");
	}

}
