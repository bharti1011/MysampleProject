package org.selenium;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsHandling {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.snapdeal.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebElement search = driver.findElement(By.name("keyword"));
		search.sendKeys("iphone 7", Keys.ENTER);
		
		WebElement iphone = driver.findElement(By.className("product-title"));
		iphone.click();
		
		
		//Fetch the window ID's
		
		String parentid = driver.getWindowHandle();
		System.out.println(parentid);
		
		Set<String> allID = driver.getWindowHandles();
		System.out.println(allID);
		
		//Switching to parent window
		
		Thread.sleep(2000);
		driver.switchTo().window(parentid);
		
//		int count = 1;
//		for(String eachId:allID) {
//			if(count==2) {
//				driver.switchTo().window(eachId);
//			}
//		}
		
		List<String> li = new ArrayList<>(allID);
		driver.switchTo().window(li.get(1));
		
		Thread.sleep(2000);
		driver.findElement(By.className("intialtext")).click();
				
	}

}
