package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class AmazonCartTest extends BaseTest {

    @Test
    public void verifyAmazonCartFlow() {

        HomePage home = new HomePage(page);
        SearchResultsPage results = new SearchResultsPage(page);
        ProductPage product = new ProductPage(page);
        CartPage cart = new CartPage(page);

        home.searchProduct("HP smart tank");

        Assert.assertTrue(results.verifySearchResults(), "Search results not displayed");

        results.selectSmartTank589();

        Assert.assertTrue(product.verifyProductPage(), "Product page not opened");

        product.selectQuantity("2");

        product.addToCart();

        Assert.assertTrue(product.verifySubtotal(), "Subtotal not visible");

        product.goToCart();

        Assert.assertTrue(cart.verifyCartPageOpen(), "Cart page not opened");

        Assert.assertTrue(cart.verifyItemInCart("Smart Tank 589"), "Item not found in cart");

        Assert.assertTrue(cart.verifyQuantity("2"), "Incorrect quantity");
    }
}