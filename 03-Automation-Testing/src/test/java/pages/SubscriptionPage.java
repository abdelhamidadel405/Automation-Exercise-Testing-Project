import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SubscriptionPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By emailInput = By.id("susbscribe_email");
    private By subscribeButton = By.id("subscribe");
    private By successMessage = By.cssSelector("#success-subscribe .alert-success");

    public SubscriptionPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void scrollToSubscription() {
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", input);
    }

    public void enterEmail(String email) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        input.clear();
        input.sendKeys(email);
    }

    public void clickSubscribe() {
        wait.until(ExpectedConditions.elementToBeClickable(subscribeButton)).click();
    }

    public void subscribe(String email) {
        scrollToSubscription();
        enterEmail(email);
        clickSubscribe();
    }

    public boolean isSuccessMessageVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).getText().trim();
    }

    public String getEmailValidationMessage() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        return input.getDomProperty("validationMessage");
    }
}