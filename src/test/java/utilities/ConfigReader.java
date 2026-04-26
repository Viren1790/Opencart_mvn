package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import utilities.ConfigReader;
import java.util.Properties;

public class ConfigReader {

    Properties prop; // ✅ declare

    // Constructor
    public ConfigReader() {
        try {
            FileInputStream file = new FileInputStream(
                System.getProperty("user.dir") + "/src/test/resources/config.properties"
            );

            prop = new Properties(); // ✅ initialize
            prop.load(file);         // ✅ load file

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getEmail() {
        return prop.getProperty("email");
    }

    public String getPassword() {
        return prop.getProperty("password");
    }
}