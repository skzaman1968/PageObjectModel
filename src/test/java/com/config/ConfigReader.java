package com.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	
	  private static Properties prop;

	    public static void initProperties() {

	        try {
	            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");

	            prop = new Properties();
	            prop.load(fis);        

	        } catch (IOException e) {
	            e.printStackTrace();
	            throw new RuntimeException("Unable to load config.properties");
	        }
	    }

	    public static String getProperty(String key) {
	        return prop.getProperty(key);
	    }
	
	
	
	
	
	
	
	
	
	
	
	
	

}
