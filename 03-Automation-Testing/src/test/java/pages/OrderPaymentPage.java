import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPaymentPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By loginEmailInput = By.cssSelector("input[data-qa='login-email']");
    private By loginPasswordInput = By.cssSelector("input[data-qa='login-password']");
    private By loginButton = By.cssSelector("button[data-qa='login-button']");

    private By addToCartBtn = By.cssSelector("button.cart");
    private By viewCartModalLink = By.cssSelector("#cartModal a[href='/view_cart']");
    private By proceedToCheckoutBtn = By.cssSelector("a.check_out");
    private By checkoutLoginModalLink = By.cssSelector("#checkoutModal a[href='/login']");

    private By commentTextArea = By.name("message");
    private By placeOrderBtn = By.cssSelector("a[href='/payment']");

    private By nameOnCardInput = By.cssSelector("input[data-qa='name-on-card']");
    private By cardNumberInput = By.cssSelector("input[data-qa='card-number']");
    private By cvcInput = By.cssSelector("input[data-qa='cvc']");
    private By expiryMonthInput = By.cssSelector("input[data-qa='expiry-month']");
    private By expiryYearInput = By.cssSelector("input[data-qa='expiry-year']");
    private By payButton = By.cssSelector("button[data-qa='pay-button']");

    private By orderPlacedHeading = By.cssSelector("h2[data-qa='order-placed']");
    private By downloadInvoiceBtn = By.cssSelector("a[href*='/download_invoice/']");
    private By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public OrderPaymentPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login(String email, String password) {
        driver.get("https://automationexercise.com/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmailInput)).sendKeys(email);
        driver.findElement(loginPasswordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public void addBlueTopToCartAndOpenCart() {
        driver.get("https://automationexercise.com/product_details/1");
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(viewCartModalLink)).click();
    }

    public void clickProceedToCheckout() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutBtn));
        btn.click();
    }

    public boolean isCheckoutLoginModalVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutLoginModalLink)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterCommentAndPlaceOrder(String comment) {
        WebElement commentBox = wait.until(ExpectedConditions.visibilityOfElementLocated(commentTextArea));
        commentBox.clear();
        if (comment != null && !comment.isEmpty()) {
            commentBox.sendKeys(comment);
        }
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(placeOrderBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public void fillPaymentDetails(String name, String cardNumber, String cvc, String month, String year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameOnCardInput)).sendKeys(name);
        driver.findElement(cardNumberInput).sendKeys(cardNumber);
        driver.findElement(cvcInput).sendKeys(cvc);
        driver.findElement(expiryMonthInput).sendKeys(month);
        driver.findElement(expiryYearInput).sendKeys(year);
    }

    public void clickPayAndConfirm() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(payButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public boolean isOrderPlacedVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlacedHeading)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getOrderPlacedText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlacedHeading)).getText().trim();
    }

    public void clickDownloadInvoice() {
        wait.until(ExpectedConditions.elementToBeClickable(downloadInvoiceBtn)).click();
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public String getCardNumberValidationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumberInput)).getDomProperty("validationMessage");
    }

    public String getNameOnCardValidationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nameOnCardInput)).getDomProperty("validationMessage");
    }

    public String getCvcValidationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cvcInput)).getDomProperty("validationMessage");
    }
}