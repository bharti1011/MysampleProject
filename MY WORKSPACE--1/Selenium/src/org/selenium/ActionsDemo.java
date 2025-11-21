package org.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement home = driver.findElement(By.xpath("//span[contains(text(),'Home & Kitchen')]"));
		home.click();
		WebElement furniture = driver.findElement(By.xpath("//span[@class='TSD49J'][6]"));
		WebElement bath = driver.findElement(By.xpath("//a[@title='Bath Towels']"));
		//mouse over
		Actions act = new Actions(driver);
		act.moveToElement(furniture).moveToElement(bath).click().perform();		
		
	}

}
