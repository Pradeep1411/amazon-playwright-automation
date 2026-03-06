package pages;

import com.microsoft.playwright.Page;

public class ProductPage {

    Page page;

    String quantityDropdown = "#quantity";
    String addToCartBtn = "#add-to-cart-button";
    String cartSubtotal = "#attach-accessory-cart-subtotal";

    public ProductPage(Page page) {
        this.page = page;
    }

    public boolean verifyProductPage() {

        return page.title().contains("Smart Tank 589");
    }

    public void selectQuantity(String qty) {

        page.selectOption(quantityDropdown, qty);
    }

    public void addToCart() {

        page.click(addToCartBtn);
    }

    public boolean verifySubtotal() {

        return page.locator("text=Subtotal").isVisible();
    }

    public void goToCart() {

        page.click("text=Go to Cart");
    }
}