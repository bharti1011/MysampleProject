package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GreensMouse {
		public static void main(String[] args) {
			WebDriver driver = new ChromeDriver();
			driver.get("http://greenstech.in/selenium-course-content.html");
			driver.manage().window().maximize();
			WebElement course = driver.findElement(By.xpath("//div[@title='Courses']"));
			WebElement swtest = driver.findElement(By.xpath("//span[contains(text(),'Software Testing (12)')]"));
			WebElement selenium = driver.findElement(By.xpath("//span[contains(text(),'Selenium Certification Training')]"));
			Actions act = new Actions(driver);
			act.moveToElement(course).moveToElement(swtest).moveToElement(selenium).click().perform();
			
		}
}
