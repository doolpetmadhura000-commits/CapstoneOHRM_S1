package com.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private File file;
    private Properties properties;
	
	public ConfigReader() {
		file = new File("E:\\Madhura_Selenium Demos\\StackDemo_CP\\src\\test\\resources\\config.properties");
		properties = new Properties();
		try{
			FileInputStream fis = new FileInputStream(file);
			properties.load(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String getProperty(String key) {
        return properties.getProperty(key);
    }
	
    public String getBaseUrl() {
        return properties.getProperty("url");
    }
    
	
}
