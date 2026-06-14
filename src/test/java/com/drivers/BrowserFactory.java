package com.drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {
	
	 private static WebDriver driver;
	public static WebDriver createDriver(String browser) {
		
				
	if("chrome".equalsIgnoreCase(browser)) {
		driver=new ChromeDriver();
	}
	else if("firefox".equalsIgnoreCase(browser)) {
		driver=new FirefoxDriver();
	}	
	 else if ("edge".equalsIgnoreCase(browser)) {
         driver = new EdgeDriver();
     } 
     else {
         throw new RuntimeException("Browser not supported: " + browser);
     }

     return driver;// Return the initialized WebDriver instance to the caller.
 }	
		
		
// 2. GET DRIVER (THIS WAS MISSING)
public static WebDriver getDriver() {
    return driver;
	
}
}
	
	
	


