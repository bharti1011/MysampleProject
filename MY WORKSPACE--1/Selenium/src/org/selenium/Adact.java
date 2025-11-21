package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Adact {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "Users/bharathi/MY WORKSPACE--1/Selenium");
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("http://adactinhotelapp.com/");
		//Locating Element -- Username
		WebElement usrname = driver.findElement(By.id("username"));
		usrname.sendKeys("Rishu");
		//Locating Element -- Username
		WebElement pswd = driver.findElement(By.id("password"));
		pswd.sendKeys("1234");
	}

}
