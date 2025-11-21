package org.sample;

import org.baseclass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Sample extends BaseClass {
	
	public Sample(WebDriver driver) {
		super(driver);
	}

	public static void main(String[] args) {
		chromeLaunch();
		urlLaunch("https://www.facebook.com/");
		implicitlyWait(20);
		System.out.println(getCurrentUrl());
		System.out.println(getTitle());
		WebElement txtuser = driver.findElement(By.id("email"));
		sendKeys(txtuser, "Rishi");
		WebElement txtpass = driver.findElement(By.id("pass"));
		sendKeys(txtpass, "12345");
		WebElement btn = driver.findElement(By.name("login"));
		click(btn);
		quitBrowser();
		
		
	}	

}
