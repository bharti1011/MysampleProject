package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Instagram {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "Users/bharathi/MY WORKSPACE--1/Selenium");
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("https://www.instagram.com/accounts/login/?hl=en) login page");
		//Locating element -- username
		WebElement usrname = driver.findElement(By.className("_aa4b _add6 _ac4d _ap35"));
		usrname.sendKeys("Rishi");
		//Locating element --  Password
		WebElement pswd = driver.findElement(By.className("_aa4b _add6 _ac4d _ap35"));
		pswd.sendKeys("Rishi");
		
	}

}
