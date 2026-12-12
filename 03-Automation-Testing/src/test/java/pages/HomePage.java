package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/// The Home Page and the header links
public class HomePage extends PageBase {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = "a[href='/login']")
	WebElement loginOrRegisterBtn;

	private static final By SLIDER = By.id("slider");
	private static final By SIGNUP_LOGIN = By.cssSelector("a[href='/login']");
	private static final By LOGOUT = By.cssSelector("a[href='/logout']");
	private static final By DELETE_ACCOUNT = By.cssSelector("a[href='/delete_account']");
	private static final By LOGGED_IN_AS = By.xpath("//a[contains(.,'Logged in as')]");
	private static final By LOGGED_IN_NAME = By.xpath("//a[contains(.,'Logged in as')]/b");

	public void openLoginPage() {
		click(loginOrRegisterBtn);
	}

	public void openRegisterPage() {
		click(loginOrRegisterBtn);
	}

	public boolean isHomeVisible() {
		return waitUntil(d -> isPresent(SLIDER), 10);
	}

	/// True if 'Logged in as username' appears within the given seconds
	public boolean isLoggedIn(int seconds) {
		return waitUntil(d -> isPresent(LOGGED_IN_AS), seconds);
	}

	public String loggedInUserName() {
		return driver.findElement(LOGGED_IN_NAME).getText().trim();
	}

	public boolean isLoginOrRegisterLinkPresent() {
		return isPresent(SIGNUP_LOGIN);
	}

	public boolean isLogoutPresent() {
		return isPresent(LOGOUT);
	}

	public boolean isDeleteAccountPresent() {
		return isPresent(DELETE_ACCOUNT);
	}
}
