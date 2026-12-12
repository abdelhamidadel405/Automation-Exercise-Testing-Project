package pages;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/// The parent of all pages: it holds the driver and the helper methods shared by every page
public class PageBase {
	protected WebDriver driver;
	protected WebDriverWait wait;

	/// Demo mode: a short pause after every action so you can watch the browser (set to 0 for full speed)
	public static final int ACTION_PAUSE_MS = 2000;

	public PageBase(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		/// connects every @FindBy field in the page with its real element
		PageFactory.initElements(driver, this);
	}

	/// Wait for the element, scroll to it and click (JS click if an ad covers it)
	protected void click(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		} catch (ElementClickInterceptedException e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		}
		pause();
	}

	/// Clear the field then type the text
	protected void type(WebElement element, String text) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		if (text != null && !text.isEmpty()) {
			element.sendKeys(text);
		}
		pause();
	}

	protected void pause() {
		try {
			Thread.sleep(ACTION_PAUSE_MS);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	/// Wait up to the given seconds for a condition. Returns true/false instead of throwing an error
	protected boolean waitUntil(Function<WebDriver, Boolean> condition, int seconds) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(condition);
		} catch (TimeoutException e) {
			return false;
		}
	}

	/// Is an element with this locator displayed right now?
	protected boolean isPresent(By locator) {
		List<WebElement> elements = driver.findElements(locator);
		try {
			return !elements.isEmpty() && elements.get(0).isDisplayed();
		} catch (StaleElementReferenceException e) {
			return false;
		}
	}

	protected boolean isElementDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (NoSuchElementException | StaleElementReferenceException e) {
			return false;
		}
	}
}
