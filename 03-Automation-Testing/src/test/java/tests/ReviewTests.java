package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.TestData;

public class ReviewTests extends BaseTest {

    /** Steps 3-6: Products -> ALL PRODUCTS -> View Product -> "Write Your Review". */
    private ProductDetailsPage openFirstProductDetails() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isHomePageVisible(), "Home page is not visible");

        ProductsPage products = home.goToProducts();
        Assert.assertTrue(products.isAllProductsVisible(), "ALL PRODUCTS page is not visible");

        ProductDetailsPage details = products.clickFirstViewProduct();
        Assert.assertTrue(details.isWriteYourReviewVisible(), "'Write Your Review' is not visible");
        return details;
    }

    @Test(description = "AR1 - Add a review with valid name, email and review text")
    public void AR1_validReview() {
        ProductDetailsPage details = openFirstProductDetails();

        details.fillReview(TestData.CONTACT_NAME, TestData.EMAIL, TestData.REVIEW_TEXT);
        details.clickSubmit();

        Assert.assertTrue(details.isSuccessMessageVisible(), "Success message is not visible");
        Assert.assertEquals(details.getSuccessMessageText(), TestData.SUCCESS_REVIEW);
    }

    @Test(description = "AR2 - Review text can contain numbers and special characters")
    public void AR2_specialCharactersReview() {
        ProductDetailsPage details = openFirstProductDetails();

        details.fillReview(TestData.CONTACT_NAME, TestData.EMAIL, TestData.REVIEW_SPECIAL);
        details.clickSubmit();

        Assert.assertTrue(details.isSuccessMessageVisible(), "Success message is not visible");
        Assert.assertEquals(details.getSuccessMessageText(), TestData.SUCCESS_REVIEW);
    }

    @Test(description = "AR3 - Review cannot be submitted with a blank name")
    public void AR3_blankName() {
        ProductDetailsPage details = openFirstProductDetails();

        details.fillReview("", TestData.EMAIL, TestData.REVIEW_TEXT);
        details.clickSubmit();

        Assert.assertFalse(details.isSuccessMessageShownWithin(3),
                "BUG: review was submitted with a blank name");
    }

    @Test(description = "AR4 - Review cannot be submitted with an invalid email format")
    public void AR4_invalidEmail() {
        ProductDetailsPage details = openFirstProductDetails();

        details.fillReview(TestData.CONTACT_NAME, TestData.INVALID_EMAIL, TestData.REVIEW_TEXT);
        details.clickSubmit();

        Assert.assertFalse(details.isSuccessMessageShownWithin(3),
                "BUG: review was submitted with an invalid email");
    }

    @Test(description = "AR5 - Review cannot be submitted with a blank review")
    public void AR5_blankReview() {
        ProductDetailsPage details = openFirstProductDetails();

        details.fillReview(TestData.CONTACT_NAME, TestData.EMAIL, "");
        details.clickSubmit();

        Assert.assertFalse(details.isSuccessMessageShownWithin(3),
                "BUG: review was submitted with a blank review text");
    }
}
