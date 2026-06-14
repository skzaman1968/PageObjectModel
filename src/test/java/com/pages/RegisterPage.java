package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	
	
	WebDriver driver;
	
	// create constructor to initialize driver
	public RegisterPage(WebDriver driver) {
	 this.driver=driver;
	
		
	}
	
	// Locators
	
	By firstName=By.id("firstName");
	By lastName=By.id("lastName");
	By email=By.id("userEmail");
	By genderMale=By.id("gender-radio-1");
	By userNumber=By.id("userNumber");
	By dateOfBirth=By.id("dateOfBirthInput");
	By subjects=By.id("subjectsInput");
	By hobbies=By.id("hobbies-checkbox-2");
	By uploadPicture=By.id("uploadPicture");
	By currentAddress=By.id("currentAddress");
	By state=By.id("react-select-3-input");
	By sbmitButton=By.id("submit");
	
	
	// Action methods
	
	public void enterFirstName(String fname) {
		driver.findElement(firstName).sendKeys(fname);
	}
	
	public void enterLastName(String lname) {
		driver.findElement(lastName).sendKeys(lname);
	}
	
	public void enterEmail(String mail) {
		driver.findElement(email).sendKeys(mail);
	}
	
	public void selectGenderMale() {
		driver.findElement(genderMale).click();
	}
	
	public void enterUserNumber(String number) {
		driver.findElement(userNumber).sendKeys(number);
	}
	
	public void enterDateOfBirth(String dob) {
		driver.findElement(dateOfBirth).sendKeys(dob);
	}
	
	public void enterSubjects(String subject) {
		driver.findElement(subjects).sendKeys(subject);
	}
	
	public void selectHobbies() {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(hobbies));
	}
	
	public void uploadPic(String pic) {
		driver.findElement(uploadPicture).sendKeys(pic);
	}
	
	public void enterAddress(String address) {
		driver.findElement(currentAddress).sendKeys(address);
	}
	public void selectState(String stateName) {
		driver.findElement(state).sendKeys(stateName);
	}
	public void clickSubmit() {
		driver.findElement(sbmitButton).click();
	}
	
}

/*
"Before using Selenium's Select class, verify that the dropdown is implemented with a <select> tag. 



*/