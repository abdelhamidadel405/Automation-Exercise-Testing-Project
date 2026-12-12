package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

/// 'New User Signup!' form, 'ENTER ACCOUNT INFORMATION', 'ACCOUNT CREATED!' and 'ACCOUNT DELETED!' pages
public class RegisterPage extends PageBase {

	public RegisterPage(WebDriver driver) {
		super(driver);
	}

	/// ---- 'New User Signup!' form ----
	@FindBy(css = "input[data-qa='signup-name']")
	WebElement nameTxt;

	@FindBy(css = "input[data-qa='signup-email']")
	WebElement emailTxt;

	@FindBy(css = "button[data-qa='signup-button']")
	WebElement signUpBtn;

	/// ---- 'Enter Account Information' form ----
	@FindBy(id = "id_gender1")
	WebElement genderRadioBtn;

	@FindBy(id = "password")
	WebElement passwordTxt;

	@FindBy(id = "days")
	WebElement daysList;

	@FindBy(id = "months")
	WebElement monthsList;

	@FindBy(id = "years")
	WebElement yearsList;

	@FindBy(id = "newsletter")
	WebElement newsLetterCheckBox;

	@FindBy(id = "optin")
	WebElement specialOffersCheckBox;

	@FindBy(id = "first_name")
	WebElement firstNameTxt;

	@FindBy(id = "last_name")
	WebElement lastNameTxt;

	@FindBy(id = "company")
	WebElement companyTxt;

	@FindBy(id = "address1")
	WebElement address1Txt;

	@FindBy(id = "address2")
	WebElement address2Txt;

	@FindBy(id = "country")
	WebElement countryList;

	@FindBy(id = "state")
	WebElement stateTxt;

	@FindBy(id = "city")
	WebElement cityTxt;

	@FindBy(id = "zipcode")
	WebElement zipCodeTxt;

	@FindBy(id = "mobile_number")
	WebElement mobileNumberTxt;

	@FindBy(css = "button[data-qa='create-account']")
	WebElement createAccountBtn;

	@FindBy(css = "a[data-qa='continue-button']")
	WebElement continueBtn;

	@FindBy(css = "a[href='/delete_account']")
	WebElement deleteAccountBtn;

	private static final By ENTER_ACCOUNT_MESSAGE = By.cssSelector("div.login-form h2.title b");
	private static final By SUCCESS_MESSAGE = By.cssSelector("h2[data-qa='account-created']");
	private static final By DELETE_SUCCESS_MESSAGE = By.cssSelector("h2[data-qa='account-deleted']");
	private static final By FAILED_MESSAGE = By.cssSelector(".signup-form p");

	/// ---- Signup form ----
	public void userCanRegister(String name, String email) {
		type(nameTxt, name);
		type(emailTxt, email);
		click(signUpBtn);
	}

	public boolean isSignupFormVisible() {
		return waitUntil(d -> isElementDisplayed(nameTxt) && isElementDisplayed(emailTxt)
				&& isElementDisplayed(signUpBtn), 10);
	}

	/// Message under the signup form ('' if no message appears within 3 seconds)
	public String failedMessageText() {
		return waitUntil(d -> isPresent(FAILED_MESSAGE), 3) ? driver.findElement(FAILED_MESSAGE).getText().trim() : "";
	}

	/// ---- Enter Account Information: all fields ----
	public void userCanEnterAccountInformation(String title, String password, String day, String month, String year,
			String firstName, String lastName, String company, String address1, String address2, String country,
			String state, String city, String zipCode, String mobileNumber) {

		if (title.equals("Mr.")) {
			click(genderRadioBtn);
		}

		type(passwordTxt, password);

		new Select(daysList).selectByVisibleText(day);
		new Select(monthsList).selectByVisibleText(month);
		new Select(yearsList).selectByVisibleText(year);

		click(newsLetterCheckBox);
		click(specialOffersCheckBox);

		type(firstNameTxt, firstName);
		type(lastNameTxt, lastName);
		type(companyTxt, company);
		type(address1Txt, address1);
		type(address2Txt, address2);

		new Select(countryList).selectByVisibleText(country);

		type(stateTxt, state);
		type(cityTxt, city);
		type(zipCodeTxt, zipCode);
		type(mobileNumberTxt, mobileNumber);

		click(createAccountBtn);
	}

	/// ---- Enter Account Information: mandatory fields only ----
	public void userCanEnterAccountInformation(String password, String firstName, String lastName, String address1,
			String country, String state, String city, String zipCode, String mobileNumber) {

		type(passwordTxt, password);
		type(firstNameTxt, firstName);
		type(lastNameTxt, lastName);
		type(address1Txt, address1);

		new Select(countryList).selectByVisibleText(country);

		type(stateTxt, state);
		type(cityTxt, city);
		type(zipCodeTxt, zipCode);
		type(mobileNumberTxt, mobileNumber);

		click(createAccountBtn);
	}

	public void userCanContinue() {
		click(continueBtn);
	}

	public void userCanDeleteAccount() {
		click(deleteAccountBtn);
	}

	/// ---- Which page are we on? ----
	public boolean isEnterAccountInformationDisplayed(int seconds) {
		return waitUntil(d -> headerEquals(d, ENTER_ACCOUNT_MESSAGE, "Enter Account Information"), seconds);
	}

	public boolean isAccountCreated(int seconds) {
		return waitUntil(d -> headerEquals(d, SUCCESS_MESSAGE, "Account Created!"), seconds);
	}

	public boolean isAccountDeleted(int seconds) {
		return waitUntil(d -> headerEquals(d, DELETE_SUCCESS_MESSAGE, "Account Deleted!"), seconds);
	}

	private boolean headerEquals(WebDriver d, By locator, String text) {
		List<WebElement> header = d.findElements(locator);
		return !header.isEmpty() && header.get(0).isDisplayed()
				&& header.get(0).getText().trim().equalsIgnoreCase(text);
	}
}
