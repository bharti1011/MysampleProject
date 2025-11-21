package org.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		WebElement button = driver.findElement(By.xpath("//button[@onclick=\"alertbox()\"]"));
		button.click();
		Thread.sleep(2000);
		//Alerts
		Alert a = driver.switchTo().alert();
		String text = a.getText();
		System.out.println(text);
		//to click ok button
		
		a.accept();
		Thread.sleep(2000);
		
	}

}
