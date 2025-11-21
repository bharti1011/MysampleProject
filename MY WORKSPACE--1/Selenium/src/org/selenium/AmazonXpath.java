package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonXpath {
	public static void main(String[] args) {
		//Browser Launch
		WebDriver driver = new ChromeDriver();
		//URL Launch
		driver.get("https://www.amazon.in/");
		//Locating search & inputting iphone search
		WebElement search = driver.findElement(By.xpath("//input[@type='text']"));
		search.sendKeys("iphone");
		
	}

}
