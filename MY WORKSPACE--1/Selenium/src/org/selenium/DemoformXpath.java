package org.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoformXpath {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.automationtesting.in/Register.html");
		WebElement fname = driver.findElement(By.xpath("(//input[@type='text'])[1]"));
		fname.sendKeys("Rishi");
		WebElement lname = driver.findElement(By.xpath("(//input[@type='text'])[2]"));
		lname.sendKeys("Dinesh");
		WebElement address = driver.findElement(By.xpath("//textarea[@rows='3']"));
		address.sendKeys("Parvathy nagar, chennai");
		WebElement email = driver.findElement(By.xpath("//input[@type='email']"));
		email.sendKeys("rishi@gmail.com");
		WebElement ph = driver.findElement(By.xpath("//input[@type='tel']"));
		ph.sendKeys("7200122409");
		WebElement language = driver.findElement(By.id("msdd"));
		language.sendKeys("Tamil");
		WebElement skills = driver.findElement(By.id("Skills"));
		skills.sendKeys("Java");
		WebElement country = driver.findElement(By.id("countries"));
		country.sendKeys("India");
		Thread.sleep(2000);
		WebElement pswd = driver.findElement(By.xpath("//input[@id='firstpassword']"));
		pswd.sendKeys("12345");
		WebElement confirm = driver.findElement(By.xpath("//input[@id='secondpassword']"));
		confirm.sendKeys("12345");
		WebElement submit = driver.findElement(By.id("submitbtn"));
		submit.click();
		
		
		
		
		
		
	}

}
