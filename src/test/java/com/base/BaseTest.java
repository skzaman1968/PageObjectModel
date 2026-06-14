package com.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.config.ConfigReader;
import com.drivers.BrowserFactory;
import org.testng.annotations.Listeners;
import com.listeners.TestListener;


@Listeners(TestListener.class)
public class BaseTest {
	
	
	protected WebDriver driver;
	
	@BeforeMethod
	public void setup() {
		
		
		// Load properties file	
		ConfigReader.initProperties();
		
		//Read value from config
		String browser=ConfigReader.getProperty("browser");
		String url=ConfigReader.getProperty("url");
		
		//create browser instance
		driver=BrowserFactory.createDriver(browser);
		
		//open application
		driver.get(url);
		//maximize window
		driver.manage().window().maximize();
		
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	

}


/*
Full Flow
config.properties
        ↓
ConfigReader.initProperties()
        ↓
Properties object (loaded in memory)
        ↓
ConfigReader.getProperty("browser")
        ↓
BaseTest gets value (chrome)
        ↓
BrowserFactory.createDriver(chrome)
        ↓
Browser opens * 
  
  
 */










