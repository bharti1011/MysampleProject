package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookTest {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("https://www.facebook.com/");
		//Locating Element --Username
		WebElement usrname = driver.findElement(By.id("email"));
		usrname.sendKeys("Rishi");
		//Locating Element -- Password
		WebElement pswd = driver.findElement(By.id("pass"));
		pswd.sendKeys("12345");		
	}
}
