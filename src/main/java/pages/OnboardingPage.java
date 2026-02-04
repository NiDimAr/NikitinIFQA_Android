package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class OnboardingPage {
    private final By nextButton = AppiumBy.id("org.wikipedia:id/fragment_onboarding_forward_button");
    private final By getStartedButton = AppiumBy.id("org.wikipedia:id/acceptButton");
    private final By searchContainer = AppiumBy.id("org.wikipedia:id/search_container");

    private final AndroidDriver driver;

    public void completeOnboarding() {
        clickNext();
        clickNext();
        clickNext();
        clickGetStarted();
    }

    public OnboardingPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void clickNext() {
        driver.findElement(nextButton).click();
    }

    public void clickGetStarted() {
        driver.findElement(getStartedButton).click();
    }
    public boolean isMainScreenDisplayed() {
        return driver.findElement(searchContainer).isDisplayed();
    }
}
