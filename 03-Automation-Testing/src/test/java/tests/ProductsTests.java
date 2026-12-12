package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class ProductsTests extends BaseTest {

    private final By productsLink       = By.cssSelector("a[href='/products']");
    private final By pageTitle          = By.cssSelector(".features_items h2.title");
    private final By productCards       = By.cssSelector(".features_items .product-image-wrapper");
    private final By firstViewProduct   = By.cssSelector("a[href='/product_details/1']");
    private final By productInfo        = By.cssSelector(".product-information");
    private final By productName        = By.cssSelector(".product-information h2");
    private final By quantityInput      = By.id("quantity");
    private final By detailsAddToCart   = By.cssSelector("button.cart");
    private final By searchInput        = By.id("search_product");
    private final By searchButton       = By.id("submit_search");
    private final By productNames       = By.cssSelector(".features_items .productinfo p");
    private final By categorySidebar    = By.id("accordian");
    private final By womenCategory      = By.cssSelector("a[href='#Women']");
    private final By womenDress         = By.cssSelector("a[href='/category_products/1']");
    private final By menCategory        = By.cssSelector("a[href='#Men']");
    private final By menTshirts         = By.cssSelector("a[href='/category_products/3']");
    private final By firstAddToCart     = By.cssSelector(".features_items a.add-to-cart");
    private final By cartModal          = By.id("cartModal");
    private final By viewCartInModal    = By.cssSelector("#cartModal a[href='/view_cart']");
    private final By cartRows           = By.cssSelector("#cart_info_table tbody tr");
    private final By cartProductNames   = By.cssSelector(".cart_description h4 a");

    private void openProductsPage() {
        safeClick(productsLink);
        waitUrlContains("/products");
        waitVisible(pageTitle);
    }

    private void waitForCartPopupIfAny() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(cartModal));
        } catch (TimeoutException ignored) {            // no popup - the test will check the cart itself
        }
    }


        @Test(priority = 1, description = "Products page opens and shows 'All Products'")
    public void verifyAllProductsPageOpens() {
        openProductsPage();
        Assert.assertTrue(driver.getCurrentUrl().contains("/products"));
        Assert.assertEquals(driver.findElement(pageTitle).getText().trim().toUpperCase(), "ALL PRODUCTS");
    }

    @Test(priority = 2, description = "Products list is displayed and not empty")
    public void verifyProductsListIsDisplayed() {
        openProductsPage();
        List<WebElement> products = driver.findElements(productCards);
        Assert.assertTrue(products.size() > 0, "No products displayed");
    }


    @Test(priority = 3, description = "View Product opens the product details page")
    public void verifyViewProductOpensDetails() {
        openProductsPage();
        safeClick(firstViewProduct);
        waitVisible(productInfo);
        Assert.assertTrue(driver.getCurrentUrl().contains("/product_details/1"));
    }

    @Test(priority = 4, description = "Details page shows name, category, price, availability, condition, brand")
    public void verifyProductDetailsAreVisible() {
        openProductsPage();
        safeClick(firstViewProduct);
        String info = waitVisible(productInfo).getText();

        Assert.assertFalse(driver.findElement(productName).getText().isEmpty(), "Product name is empty");
        Assert.assertTrue(info.contains("Category:"),     "Category missing");
        Assert.assertTrue(info.contains("Rs."),           "Price missing");
        Assert.assertTrue(info.contains("Availability:"), "Availability missing");
        Assert.assertTrue(info.contains("Condition:"),    "Condition missing");
        Assert.assertTrue(info.contains("Brand:"),        "Brand missing");
    }


    @Test(priority = 5, description = "Search with a valid keyword shows matching products")
    public void verifySearchWithValidKeyword() {
        openProductsPage();
        String keyword = "Blue Top";
        driver.findElement(searchInput).sendKeys(keyword);
        safeClick(searchButton);
        waitUrlContains("search=");

        Assert.assertEquals(waitVisible(pageTitle).getText().trim().toUpperCase(), "SEARCHED PRODUCTS");
        List<WebElement> results = driver.findElements(productNames);
        Assert.assertTrue(results.size() > 0, "No search results");
        boolean found = results.stream()
                .anyMatch(n -> n.getText().toLowerCase().contains(keyword.toLowerCase()));
        Assert.assertTrue(found, "Searched product not found in results");
    }

    @Test(priority = 6, description = "Search with a keyword that does not exist shows no products")
    public void verifySearchWithInvalidKeyword() {
        openProductsPage();
        driver.findElement(searchInput).sendKeys("xyz123notfound");
        safeClick(searchButton);
        waitUrlContains("search=");
        waitVisible(pageTitle);
        Assert.assertEquals(driver.findElements(productCards).size(), 0);
    }


    @Test(priority = 7, description = "Category sidebar is visible on the home page")
    public void verifyCategorySidebarIsVisible() {
        Assert.assertTrue(waitVisible(categorySidebar).isDisplayed());
    }

    @Test(priority = 8, description = "Women > Dress shows the Women - Dress products page")
    public void verifyWomenDressCategory() {
        safeClick(womenCategory);
        safeClick(womenDress);
        waitUrlContains("/category_products/");
        String title = cleanText(waitVisible(pageTitle));       
        Assert.assertEquals(title, "WOMEN - DRESS PRODUCTS");
        Assert.assertTrue(driver.findElements(productCards).size() > 0);
    }

    @Test(priority = 9, description = "Men > Tshirts shows the Men - Tshirts products page")
    public void verifyMenTshirtsCategory() {
        safeClick(menCategory);
        safeClick(menTshirts);
        waitUrlContains("/category_products/");
        String title = cleanText(waitVisible(pageTitle));       
        Assert.assertEquals(title, "MEN - TSHIRTS PRODUCTS");
        Assert.assertTrue(driver.findElements(productCards).size() > 0);
    }


    @Test(priority = 10, description = "Add to cart adds the product to the cart")
    public void verifyAddToCartAddsProduct() {
        openProductsPage();
        String expectedName = waitVisible(productNames).getText().trim();

        safeClick(firstAddToCart);
        String popup = waitVisible(cartModal).getText().toLowerCase();
        Assert.assertTrue(popup.contains("added to cart"), "'Added to cart' popup message not displayed");

        safeClick(viewCartInModal);
        waitUrlContains("/view_cart");

        List<WebElement> cartNames = driver.findElements(cartProductNames);
        Assert.assertEquals(cartNames.size(), 1, "Cart should contain exactly one product");
        Assert.assertEquals(cartNames.get(0).getText().trim(), expectedName,
                "The product in the cart is not the product that was added");
    }

    @Test(priority = 11, description = "Quantity 0 must not be added to the cart")
    public void verifyQuantityZeroIsRejected() {
        openProductsPage();
        safeClick(firstViewProduct);
        waitVisible(productInfo);

        WebElement qty = driver.findElement(quantityInput);
        qty.clear();
        qty.sendKeys("0");
        safeClick(detailsAddToCart);
        waitForCartPopupIfAny();

        driver.get(BASE_URL + "/view_cart");
        int rows = driver.findElements(cartRows).size();
        Assert.assertEquals(rows, 0, "BUG: the product was added to the cart with quantity 0");
    }

    @Test(priority = 12, description = "Search with special characters is handled without any crash")
    public void verifySearchWithSpecialCharacters() {
        openProductsPage();
        driver.findElement(searchInput).sendKeys("@#$%^&");
        safeClick(searchButton);
        waitUrlContains("search=");

        assertNoServerError();
        Assert.assertEquals(waitVisible(pageTitle).getText().trim().toUpperCase(), "SEARCHED PRODUCTS");
        Assert.assertEquals(driver.findElements(productCards).size(), 0, "Products were returned for special characters");
    }

    @Test(priority = 13, description = "Non-existing product ID is handled without any crash")
    public void verifyNonExistingProductId() {
        driver.get(BASE_URL + "/product_details/99999");

        assertNoServerError();
        List<WebElement> names = driver.findElements(productName);
        boolean productShown = !names.isEmpty() && !names.get(0).getText().trim().isEmpty();
        Assert.assertFalse(productShown, "A product was displayed for a non-existing ID");
    }

    @Test(priority = 14, description = "Non-existing category ID is handled without any crash")
    public void verifyNonExistingCategoryId() {
        driver.get(BASE_URL + "/category_products/999");

        assertNoServerError();
        Assert.assertEquals(driver.findElements(productCards).size(), 0, "Products were displayed for a non-existing category");
    }
}
