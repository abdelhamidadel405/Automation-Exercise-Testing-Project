package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import utils.ProductInfo;

public class RecommendedItemsTests extends BaseTest {

    /** Steps 3-4: scroll to the bottom and verify "RECOMMENDED ITEMS". */
    private HomePage openRecommendedItems() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        Assert.assertTrue(home.isRecommendedItemsVisible(), "'RECOMMENDED ITEMS' is not visible");
        return home;
    }

    @Test(description = "RI1 - User can add a recommended product to the cart")
    public void RI1_addRecommendedToCart() {
        HomePage home = openRecommendedItems();
        ProductInfo product = home.getFirstRecommendedProduct();

        home.addRecommendedProduct(product.getId());
        CartPage cart = home.viewCartFromPopup();

        Assert.assertTrue(cart.isProductInCart(product.getId()), "Product is not displayed in the cart");
    }

    @Test(description = "RI2 - RECOMMENDED ITEMS section shows products with image, price, name and Add To Cart")
    public void RI2_recommendedSectionContent() {
        HomePage home = openRecommendedItems();

        Assert.assertTrue(home.areRecommendedProductsComplete(),
                "Some recommended products are missing image, price, name or 'Add To Cart'");
    }

    @Test(description = "RI3 - Cart details match the recommended product that was added")
    public void RI3_cartDetailsMatch() {
        HomePage home = openRecommendedItems();
        ProductInfo product = home.getFirstRecommendedProduct();

        home.addRecommendedProduct(product.getId());
        CartPage cart = home.viewCartFromPopup();

        Assert.assertTrue(cart.isProductInCart(product.getId()), "Product is not displayed in the cart");
        Assert.assertEquals(cart.getProductName(product.getId()), product.getName(), "Product name differs");
        Assert.assertEquals(cart.getProductPrice(product.getId()), product.getPrice(), "Product price differs");
        Assert.assertEquals(cart.getProductQuantity(product.getId()), "1", "Quantity should be 1");
        Assert.assertEquals(ProductInfo.toNumber(cart.getProductTotal(product.getId())), product.getPriceValue(),
                "Total should equal the price");
    }

    @Test(description = "RI4 - Adding the same recommended product twice increases its quantity")
    public void RI4_quantityIncreases() {
        HomePage home = openRecommendedItems();
        ProductInfo product = home.getFirstRecommendedProduct();

        home.addRecommendedProduct(product.getId());
        home.continueShoppingFromPopup();
        home.addRecommendedProduct(product.getId());
        CartPage cart = home.viewCartFromPopup();

        Assert.assertEquals(cart.getProductRowCount(), 1, "Product should be displayed once in the cart");
        Assert.assertEquals(cart.getProductQuantity(product.getId()), "2", "Quantity should be 2");
        Assert.assertEquals(ProductInfo.toNumber(cart.getProductTotal(product.getId())), product.getPriceValue() * 2,
                "Total should equal price x 2");
    }

    @Test(description = "RI5 - User stays on the home page after clicking Continue Shopping")
    public void RI5_continueShopping() {
        HomePage home = openRecommendedItems();
        ProductInfo product = home.getFirstRecommendedProduct();

        home.addRecommendedProduct(product.getId());
        home.continueShoppingFromPopup();

        Assert.assertTrue(home.isOnHomePage(), "User did not stay on the home page");

        CartPage cart = home.goToCart();
        Assert.assertTrue(cart.isProductInCart(product.getId()), "Product is not displayed in the cart");
    }
}
