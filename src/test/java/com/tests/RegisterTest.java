package com.tests;

import org.testng.annotations.Test;

import com.base.BaseTest;
import com.pages.RegisterPage;

public class RegisterTest extends BaseTest {
	
	@Test
	public void testRegister() throws Exception {
		
		RegisterPage registerPage=new RegisterPage(driver);
		
		registerPage.enterFirstName("Sarker");
		Thread.sleep(2000);
		registerPage.enterLastName("Kamruzzaman");
		Thread.sleep(2000);
		registerPage.enterEmail("skzaman1968@gmail.com");
		Thread.sleep(2000);
		registerPage.selectGenderMale();
		Thread.sleep(2000);
		registerPage.enterUserNumber("6827169256");
		Thread.sleep(2000);
		registerPage.enterDateOfBirth("01 Jan 1990");
		Thread.sleep(2000);
		registerPage.enterSubjects("Maths");
		Thread.sleep(2000);
	    //registerPage.selectHobbies();
	    registerPage.uploadPic("C:\\Users\\user\\Documents\\Pic.jpg");
	    Thread.sleep(2000);
	    registerPage.enterAddress("7403 Volar CT");
	    Thread.sleep(2000);
	    registerPage.selectState("NCR");
	    Thread.sleep(2000);
	    registerPage.clickSubmit();
	
	
	
	

}
}