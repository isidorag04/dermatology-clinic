/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuration {

    private static Configuration instance;
    private final Properties configuration;

    private Configuration() {
        configuration = new Properties();

        try (FileInputStream fis
                = new FileInputStream("config/config.properties")) {

            configuration.load(fis);

        } catch (IOException ex) {
            throw new RuntimeException(
                    "Ne mogu da učitam config.properties",
                    ex
            );
        }
    }

    public static Configuration getInstance() {
        if (instance == null) {
            instance = new Configuration();
        }

        return instance;
    }

    public String getProperty(String key) {
        return configuration.getProperty(key);
    }
}
