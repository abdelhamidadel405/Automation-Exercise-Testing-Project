package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/// The 'Login to your account' form
public class LoginPage extends PageBase {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(css = ".login-form h2")
	WebElement loginMessage;

	@FindBy(css = "input[data-qa='login-email']")
	WebElement emailTxt;

	@FindBy(css = "input[data-qa='login-password']")
	WebElement passwordTxt;

	@FindBy(css = "button[data-qa='login-button']")
	WebElement loginBtn;

	private static final By FAILED_MESSAGE = By.cssSelector(".login-form p");

	public void userCanLogin(String email, String password) {
		type(emailTxt, email);
		type(passwordTxt, password);
		click(loginBtn);
	}

	public void typeEmail(String email) {
		type(emailTxt, email);
	}

	public void typePassword(String password) {
		type(passwordTxt, password);
	}

	public void pressEnterInPasswordField() {
		passwordTxt.sendKeys(Keys.ENTER);
	}

	public String loginMessageText() {
		wait.until(ExpectedConditions.visibilityOf(loginMessage));
		return loginMessage.getText().trim();
	}

	public boolean isLoginFormVisible() {
		return waitUntil(d -> isElementDisplayed(emailTxt) && isElementDisplayed(passwordTxt)
				&& isElementDisplayed(loginBtn), 10);
	}

	/// Message under the login form ('' if no message appears within 3 seconds)
	public String failedMessageText() {
		return waitUntil(d -> isPresent(FAILED_MESSAGE), 3) ? driver.findElement(FAILED_MESSAGE).getText().trim() : "";
	}
}
