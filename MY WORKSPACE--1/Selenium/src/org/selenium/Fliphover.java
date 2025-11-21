package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Fliphover {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement elec = driver.findElement(By.xpath("//span[contains(text(),'Electronics')]"));
		WebElement realme = driver.findElement(By.className("CGMB7B"));
		WebElement product = driver.findElement(By.className("KzDlHZ"));
		Actions act = new Actions(driver);
		act.moveToElement(elec).moveToElement(realme).moveToElement(product).click().perform();	
	}

}
