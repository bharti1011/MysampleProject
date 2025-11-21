package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HDFC {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "Users/bharathi/MY WORKSPACE--1/Selenium");
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("https://netbanking.hdfcbank.com/netbanking/");
		//Locating Element by name -- userid
		driver.findElement(By.name("fldLoginUserId"));
		
	}

}
