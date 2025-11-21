package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Printing {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.greenstechnologys.com/");
		WebElement para = driver.findElement(By.xpath("//p[contains(text(),'is a leading Training and Placements company in Ch')]"));
		String print = para.getText();
		System.out.println(print);
	
		
	}

}
