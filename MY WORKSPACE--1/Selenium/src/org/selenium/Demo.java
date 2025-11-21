package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static void main(String[] args) {
		//only for version 3
		System.setProperty("Webdriver.chrome.driver", "Users/bharathi/MY WORKSPACE--1/Selenium");
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("http://demo.automationtesting.in/Register.html");
		//Locating element -- First name
		WebElement firstname = driver.findElement(By.className("form-control ng-pristine"));
		firstname.sendKeys("Sivabharathi");
		//Locating element -- First name
		WebElement lastname = driver.findElement(By.className("form-control ng-pristine ng-invalid"));
		lastname.sendKeys("P");
		
	}

}
