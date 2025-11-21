package org.sample;

import java.time.Duration;
import java.util.Date;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Junit_Selenium {
	
	public static WebDriver driver;
	
	@BeforeClass
	public static void beforeClass() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		System.out.println("Before class");
	}
	
	@AfterClass
	public static void afterClass() {
		driver.quit();
		System.out.println("After class");
		
	}
	
	@Before
	public void before() {
		Date d= new Date();
		System.out.println("Starting time: "+d);
	}
	
	@After
	public void after() {
		Date d = new Date();
		System.out.println("Ending time: "+d);
	}
	
	@Test
	
	public void test1() {
		//registration
		driver.get("https://www.facebook.com/");
		WebElement regbtn = driver.findElement(By.xpath("(//a[@role='button'])[2]"));
		regbtn.click();
		WebElement fname = driver.findElement(By.xpath("//input[@type='text']"));
		fname.sendKeys("Rishi");
		WebElement lname = driver.findElement(By.name("lastname"));
		lname.sendKeys("Dinesh");
		WebElement email = driver.findElement(By.name("reg_email__"));
		email.sendKeys("1234567890");
		WebElement pass = driver.findElement(By.name("reg_passwd__"));
		pass.sendKeys("12345");
		WebElement signbtn = driver.findElement(By.name("websubmit"));
		signbtn.click();
		System.out.println("Test case 1");
		
	}
	@Test
	public void test2() {
		//login
		
		driver.get("https://www.facebook.com/");
		WebElement email = driver.findElement(By.name("email"));
		email.sendKeys("Rishi");
		WebElement pass = driver.findElement(By.name("pass"));
		pass.sendKeys("12345");
		WebElement loginbtn = driver.findElement(By.name("login"));
		loginbtn.click();
	}
	
	

}
