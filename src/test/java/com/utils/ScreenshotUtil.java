package com.utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtil {
	
	
	  public static void captureScreenshot(
	            WebDriver driver,
	            String testName) {

	        try {

	            String timestamp =
	                    LocalDateTime.now()
	                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

	            File src =
	                    ((TakesScreenshot) driver)
	                    .getScreenshotAs(OutputType.FILE);

	            File dest =
	                    new File("screenshots/"
	                    + testName + "_" + timestamp + ".png");

	            FileHandler.copy(src, dest);

	            System.out.println("Screenshot saved: " + dest.getAbsolutePath());

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


