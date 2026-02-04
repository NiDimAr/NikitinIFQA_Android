package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SaveArticlePage {
    private final By ButtonSkip = AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private final By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");
    private final By searchInput = AppiumBy.id("org.wikipedia:id/search_src_text");
    private final By firstResult = AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private final By saveButton = AppiumBy.accessibilityId("Save");
    private final By gotItButton = AppiumBy.id("org.wikipedia:id/onboarding_button");
    private final By savedTab = AppiumBy.accessibilityId("Saved");
    private final By Tap =AppiumBy.id("org.wikipedia:id/item_title");
    private  By savedArticleByTitle(String title) {
        return AppiumBy.xpath(
                "//android.widget.TextView[@resource-id='org.wikipedia:id/page_list_item_title' and @text='" + title + "']"
        );
    }

    private final AndroidDriver driver;

    public SaveArticlePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void saveArticle(String articleName) {
        driver.findElement(ButtonSkip).click();
        driver.findElement(searchContainer).click();
        driver.findElement(searchInput).sendKeys(articleName);
        driver.findElement(firstResult).click();
        driver.findElement(saveButton).click();

        if (isElementPresent(gotItButton)) {
            driver.findElement(gotItButton).click();
        }
    }

    public void openSaved() {
        driver.navigate().back();
        driver.navigate().back();
        driver.navigate().back();
        driver.findElement(savedTab).click();
    }

    public boolean isArticleInSaved(String title) {
        driver.findElement(Tap).click();
        return driver.findElement(savedArticleByTitle(title)).isDisplayed();
    }

    private boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }
}