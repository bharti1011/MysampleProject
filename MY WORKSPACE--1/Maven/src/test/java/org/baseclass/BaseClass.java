package org.baseclass;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static WebDriver launchBrowser(String browser) {
		
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver= new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
		}
		else {
			System.out.println("Invalid Browser");
		}
		return driver;
	}
	public static void browserLaunch(String browser) {
		
		switch(browser) {
		
		case "chrome":
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			break;

		case "edge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;
			
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;
		default:
			System.err.println("Invalid browser");
			break;
	}
	}
	
	//browser launch
	public static WebDriver chromeLaunch() {
		WebDriverManager.chromedriver().setup();
		return driver = new ChromeDriver();
		
	}
	
	//url launch
	public static void urlLaunch(String url) {
		driver.get(url);
		driver.manage().window().maximize();
		
	}
	
	//implicitly wait
	public static void implicitlyWait(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
		
	}
	
	//getcurrent URL
	public static String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
	
	//get Title
	public static String getTitle() {
		return driver.getTitle();
	}
	
	//sendkeys
	public static void sendKeys(WebElement e, String value) {
		e.sendKeys(value);
	}
	
	//getAttribute
	public static String getAttribute(WebElement e) {
		String attribute = e.getAttribute("value");
		return attribute;
	}
	
	//getText
	public static String getText(WebElement e) {
		String text = e.getText();
		return text;
	}
	
	//Actions 
	//moveToElement
	public static void moveToElement(WebElement target) {
		Actions act = new Actions(driver);
		act.moveToElement(target).build().perform();
		
	}
	//dragAndDrop
	public static void dragAndDrop(WebElement src, WebElement des)  {
		Actions act = new Actions(driver);
		act.dragAndDrop(src,des).build().perform();
	}
	
	//Select
	//SelectByIndex
	public static void selectByIndex(WebElement e, int index) {
		Select s = new Select(e);
		s.selectByIndex(index);
	}
	//deSelectByIndex
	public static void deSelectByIndex(WebElement e, int index) {
		Select s = new Select(e);
		s.deselectByIndex(index);
	}
	//click
	public static void click(WebElement e) {
		e.click();
	}
	//quit
	public static void quitBrowser() {
		driver.quit();
	}
	
	

}
