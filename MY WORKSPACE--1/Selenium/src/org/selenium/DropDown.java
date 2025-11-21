package org.selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		WebElement button = driver.findElement(By.xpath("(//a[@role='button'])[2]"));
		button.click();
		WebElement year = driver.findElement(By.id("year"));
		Select s = new Select(year);
		
		//Select by index
		s.selectByIndex(10);
		
		//select by value
		Thread.sleep(3000);
		s.selectByValue("2018");
		
		//select by visible text
		Thread.sleep(3000);
		s.selectByVisibleText("2025");
		
		//is multiple
		boolean multiple = s.isMultiple();
		System.out.println(multiple);
		
		List<WebElement> options = s.getOptions();
		WebElement opt1 = options.get(10);
		System.out.println(opt1.getText());
		
		//Printing years using for loop
		
		for(int i=0;i<options.size();i++) {
			WebElement opt2 = options.get(i);
			System.out.println(opt2.getText());
			
		}
		
		//using enhanced forloop
		
		for(WebElement x:options) {
			System.out.println(x.getText());			
			
		}		
		
	}

}
