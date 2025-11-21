package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbXpath {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		WebElement username = driver.findElement(By.xpath("//input[@type='text']"));
		username.sendKeys("Rishi");
		WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
		password.sendKeys("123456");
		WebElement login = driver.findElement(By.xpath("//button[@value='1']"));
		login.click();
		
		
				
	}

}
