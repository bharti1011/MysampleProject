package org.sample;

import java.util.Date;

import org.baseclass.BaseClass;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.pom.LoginPage;
import org.pom.RegistrationPage;

public class Junit_Baseclass extends BaseClass {
	
	public Junit_Baseclass(WebDriver driver) {
		super(driver);
	}
	public static WebDriver driver;
	@BeforeClass
	public static void beforeClass() {
		browserLaunch("chrome");
		implicitlyWait(20);
		System.out.println("Before Class");
	}
	@AfterClass
	public static void afterClass() {
		quitBrowser();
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
		urlLaunch("https://www.facebook.com/");
		RegistrationPage rp = new RegistrationPage();
		click(rp.createButton());
		sendKeys(rp.getFname(), "Rishi");
		sendKeys(rp.getLname(), "Dinesh");
		sendKeys(rp.getDay(), "24");
		sendKeys(rp.getMonth(), "september");
		sendKeys(rp.getYear(), "1990");
		click(rp.getGender());
		sendKeys(rp.getEmail(), "9176831423");
		sendKeys(rp.getPass(), "Rishi12345");
		click(rp.getSubmitbtn());
		System.out.println("Test 1 executed");
		
	}
	@Test
	public void test2() {
		//login
		urlLaunch("https://www.facebook.com/");
		LoginPage lp = new LoginPage();
		sendKeys(lp.getTxtuser(), "Rishi");
		sendKeys(lp.getTextpass(), "12345");
		click(lp.getLoginBtn());
		quitBrowser();
		System.out.println("Test 2 executed");
		
	}
}
