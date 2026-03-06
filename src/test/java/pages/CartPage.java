package pages;

import com.microsoft.playwright.Page;

public class CartPage {

    Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public boolean verifyCartPageOpen() {

        return page.title().contains("Shopping Cart");
    }

    public boolean verifyItemInCart(String productName) {

        return page.locator("text=" + productName).isVisible();
    }

    public boolean verifyQuantity(String qty) {

        return page.locator("text=" + qty).isVisible();
    }
}