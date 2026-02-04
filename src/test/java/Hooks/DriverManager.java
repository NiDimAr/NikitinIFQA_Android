package Hooks;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.net.URL;
import java.time.Duration;

public class DriverManager {
    protected AndroidDriver driver;
    private static final String APPIUM_URL ="http://127.0.0.1:4723/";

@BeforeEach
    protected void setUp() throws Exception {
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setCapability("platformName", ConfigReader.config.platformName());
        uiAutomator2Options.setCapability("deviceName", ConfigReader.config.deviceName());
        uiAutomator2Options.setCapability("platformVersion", ConfigReader.config.platformVersion());
        uiAutomator2Options.setCapability("automationName", ConfigReader.config.automationName());
        uiAutomator2Options.setCapability("appPackage", ConfigReader.config.appPackage());
        uiAutomator2Options.setCapability("appActivity", ConfigReader.config.appActivity());
                driver = new AndroidDriver(new URL(APPIUM_URL),uiAutomator2Options);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @AfterEach
    protected void tearDown() {
        driver.quit();
    }

}