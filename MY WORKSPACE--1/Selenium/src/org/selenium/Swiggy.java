package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swiggy {
	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "Users/bharathi/MY WORKSPACE--1/Selenium");
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("https://www.swiggy.com/");
		//Locating element --  location
		WebElement location = driver.findElement(By.id("location"));
		location.sendKeys("Anna nagar");
		}
}
