package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClearTripXpath {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.cleartrip.com/trains");
		WebElement from = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
		from.sendKeys("Chennai");
		WebElement to = driver.findElement(By.xpath("(//input[@type='text'])[2]"));
		to.sendKeys("Dindigul");
		WebElement search = driver.findElement(By.xpath("//button[@id='trainFormButton']"));
		search.click();
		
		
	}

}
