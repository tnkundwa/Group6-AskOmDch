package awesomecucumber.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyUtils {

    public static Properties propertyLoader(String filePath) {
        Properties properties = new Properties();

        try {
            properties.load(new FileInputStream(filePath));
        } catch (Exception e) {
            throw new RuntimeException("Could not load properties file: " + filePath);
        }

        return properties;
    }
}

