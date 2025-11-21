package org.sample;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.pom.LoginPage;
import org.pom.RegistrationPage;

public class Annotation_MainClass extends BaseClass {
	
	public Annotation_MainClass(WebDriver driver) {
		super(driver);
	}
	
	public static void main(String[] args) {
		launchBrowser("chrome");
		urlLaunch("https://www.facebook.com/");
		implicitlyWait(20);
		System.out.println(getCurrentUrl());
		System.out.println(getTitle());
		
		//Calling registration pom 
		RegistrationPage rp = new RegistrationPage();
		click(rp.createButton());
		sendKeys(rp.getFname(), "Rishi");
		sendKeys(rp.getLname(), "Dinesh");
		sendKeys(rp.getDay(), "24");
		sendKeys(rp.getMonth(), "september");
		sendKeys(rp.getYear(), "1990");
		click(rp.getGender());
		sendKeys(rp.getEmail(), "9176831423");
		sendKeys(rp.getPass(), "Rishi12345");
		click(rp.getSubmitbtn());
		
		//calling login pom
		LoginPage lp = new LoginPage();
		sendKeys(lp.getTxtuser(), "Rishi");
		sendKeys(lp.getTextpass(), "12345");
		click(lp.getLoginBtn());
		quitBrowser();
		
	}

}
