package org.selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Drop1 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demoqa.com/automation-practice-form/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("state")).click();
		List<WebElement> stateoptions = driver.findElements(By.xpath("//div[text()='Select State']"));
		System.out.println("Printing even states");
		for(int i =0; i< stateoptions.size(); i++) {
			if((i+1)%2 == 0) {
			System.out.println(stateoptions.get(i).getText());
			}
		}
		
		
	}

}
