package config;

import java.util.Optional;
import java.util.Properties;

public class AppConfig {
    private final Properties properties;

    public AppConfig(Properties properties) {
        this.properties = properties;
    }

    public Optional<String> getOptional(String key) {
        return Optional.ofNullable(properties.getProperty(key));
    }

    public String getWithDefault(String key, String defaultValue) {
        return getOptional(key).orElse(defaultValue);
    }

    public int getIntWithDefault(String key, int defaultValue) {
        return getOptional(key)
                .map(Integer::parseInt)
                .orElse(defaultValue);
    }
}
