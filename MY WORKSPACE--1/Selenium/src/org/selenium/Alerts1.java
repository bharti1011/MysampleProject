package org.selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		WebElement cancel = driver.findElement(By.xpath("//a[@href='#CancelTab']"));
		cancel.click();
		WebElement confirm = driver.findElement(By.xpath("//button[@onclick='confirmbox()']"));
		confirm.click();
		Alert a = driver.switchTo().alert();
		a.accept();
		
		
		
		
		
		
	}
}
