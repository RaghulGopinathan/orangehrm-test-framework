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
        }
        catch (Exception e)
        {
            System.out.println("Exception occured!");
        }
        return prop;
    }

}
