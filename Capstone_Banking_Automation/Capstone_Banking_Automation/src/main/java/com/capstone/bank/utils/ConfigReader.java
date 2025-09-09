package com.capstone.bank.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties props;

    public static Properties load(String path) {
        if (props == null) {
            props = new Properties();
            try (FileInputStream fis = new FileInputStream(path)) {
                props.load(fis);
            } catch (IOException e) {
                throw new RuntimeException("Unable to load config: " + path, e);
            }
        }
        return props;
    }
}
