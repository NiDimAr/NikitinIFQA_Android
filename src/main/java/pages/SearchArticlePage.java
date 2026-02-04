package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchArticlePage {

    private final AndroidDriver driver;
    private final By ButtonSkip = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private final By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");
    private final By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");
    private final By firstResult = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private final By articleTitle = AppiumBy.xpath("(//android.view.View[@content-desc=\"Appium\"])[1]");

    public SearchArticlePage(AndroidDriver driver) {
        this.driver = driver;
    }



    public void searchForArticle(String articleName) {
        driver.findElement(ButtonSkip).click();
        driver.findElement(searchContainer).click();
        driver.findElement(searchInput).sendKeys(articleName);
        driver.findElement(firstResult).click();
    }

    public boolean isArticleOpened() {
        return driver.findElement(articleTitle).isDisplayed();
    }
}