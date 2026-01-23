package awesomecucumber.utils;

import java.util.Properties;

public class ConfigLoader {

    private static ConfigLoader instance;
    private final Properties properties;

    private ConfigLoader() {
        properties = PropertyUtils.propertyLoader(
                "src/test/resources/stage_config.properties"
        );
    }

    public static ConfigLoader getInstance() {
        if (instance == null) {
            instance = new ConfigLoader();
        }
        return instance;
    }

    public String getBaseUrl() {
        return properties.getProperty("baseUrl");
    }
}

