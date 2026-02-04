package config;

import org.aeonbits.owner.Config;

@Config.Sources("classpath:application.properties")
public interface DataConfig extends Config {
    @Key("platformName")
    String platformName();

    @Key("deviceName")
    String deviceName();

    @Key("platformVersion")
    String platformVersion();

    @Key("automationName")
    String automationName();

    @Key("appPackage")
    String appPackage();

    @Key("appActivity")
    String appActivity();

    @Key("article.name")
    String articleName();
}
