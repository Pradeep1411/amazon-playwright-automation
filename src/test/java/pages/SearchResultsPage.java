package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class SearchResultsPage {

    Page page;

    public SearchResultsPage(Page page) {
        this.page = page;
    }

    public boolean verifySearchResults() {

        Locator results = page.locator("div[data-component-type='s-search-result']");
        return results.count() > 0;
    }

    public void selectSmartTank589() {

        page.locator("text=Smart Tank 589").first().click();
    }
}