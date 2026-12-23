package com.orangehrm.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public static Properties getProp() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            prop.load(fis);
            // Values from Jenkins (environment variables or -D options) replace the file's values
            for (String key : prop.stringPropertyNames()) {
                String sysValue = System.getProperty(key);                                   // e.g. -Dpassword=...
                String envValue = System.getenv(key.toUpperCase().replace('.', '_'));        // e.g. PASSWORD=...
                if (sysValue != null && !sysValue.isBlank()) {
                    prop.setProperty(key, sysValue);
                } else if (envValue != null && !envValue.isBlank()) {
                    prop.setProperty(key, envValue);
                }
            }
        }
        catch (Exception e)
        {
            System.out.println("Exception occured!");
        }
        return prop;
    }

}
