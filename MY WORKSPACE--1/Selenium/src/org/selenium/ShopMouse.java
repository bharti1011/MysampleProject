package org.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ShopMouse {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.shopclues.com/wholesale.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		WebElement sports = driver.findElement(By.xpath("//a[contains(text(),'Sports & More')]"));
		WebElement weight = driver.findElement(By.xpath("//a[contains(text(),'Weight Gainers')]"));
		
		Actions act = new Actions(driver);
		act.moveToElement(sports).moveToElement(weight).click().perform();
	}
	

}
