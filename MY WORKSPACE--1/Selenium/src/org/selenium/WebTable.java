package org.selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.guru99.com/test/write-xpath-table.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//Printing the table data in console
		
		System.out.println("----Print table in console---");
		WebElement tbl = driver.findElement(By.tagName("table"));
		System.out.println(tbl.getText());
		
		//Printing values in first row
		
		System.out.println("---Print first row-----");
		
		WebElement firstrow = driver.findElement(By.tagName("tr"));
		System.out.println(firstrow.getText());
		
	}

}
