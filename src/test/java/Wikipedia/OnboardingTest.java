package Wikipedia;

import Hooks.DriverManager;
import org.junit.jupiter.api.Test;
import pages.OnboardingPage;

public class OnboardingTest extends DriverManager {

    @Test
    void completeOnboardingTest() {
        OnboardingPage onboardingPage = new OnboardingPage(driver);
        onboardingPage.completeOnboarding();
        assert onboardingPage.isMainScreenDisplayed() : "Главный экран не открылся после онбординга";
    }
}
