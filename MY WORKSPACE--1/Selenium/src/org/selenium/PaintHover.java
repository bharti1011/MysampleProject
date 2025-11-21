package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PaintHover {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.homedepot.com/ ");
		driver.manage().window().maximize();
		WebElement shop = driver.findElement(By.xpath("//p[contains(text(),'Shop All')]"));
		WebElement dept = driver.findElement(By.xpath("//span[contains(text(),'Shop By Department')]"));
		WebElement paint = driver.findElement(By.xpath("//span[contains(text(),'Paint')]"));
		WebElement interior = driver.findElement(By.xpath("//span[contains(text(),'Interior Paint')]"));
		WebElement ceiling = driver.findElement(By.xpath("//span[contains(text(),'Ceiling Paint')]"));
		Actions act =  new Actions(driver);
		act.moveToElement(shop).moveToElement(dept).moveToElement(paint).moveToElement(interior).moveToElement(ceiling).click().perform();
	}

}
