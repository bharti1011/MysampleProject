package org.sample;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebDriver;
import org.pom.LoginPage;

public class Sample1 extends BaseClass {
	
	public Sample1(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) {
		
		chromeLaunch();
		urlLaunch("https://www.facebook.com/");
		implicitlyWait(20);
		System.out.println(getCurrentUrl());
		System.out.println(getTitle());
		
		LoginPage lp = new LoginPage();
		sendKeys(lp.getTxtuser(), "Rishi");
		sendKeys(lp.getTextpass(), "12345");
		click(lp.getLoginBtn());
		quitBrowser();
		
	}

}
