package config;

import org.aeonbits.owner.ConfigFactory;

public class ConfigReader {
    public static final DataConfig config;

    static {
        config = ConfigFactory.create(DataConfig.class);
        validateConfig(config);
    }

    private static void validateConfig(DataConfig config) {
        if (config.articleName() == null || config.articleName().isEmpty()) {
            throw new IllegalStateException("article.name не задан в application.properties");
        }
    }
}
