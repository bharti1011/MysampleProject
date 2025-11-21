package org.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Alerts4 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://retail.sbi.bank.in/");
		driver.manage().window().maximize();
		WebElement login = driver.findElement(By.xpath("//span[@class='classicTxt px-0']"));
		login.click();
		Actions act = new Actions(driver);
		act.contextClick(login).perform();
		Thread.sleep(3000);
		Alert a = driver.switchTo().alert();
		a.accept();
		
	}

}
