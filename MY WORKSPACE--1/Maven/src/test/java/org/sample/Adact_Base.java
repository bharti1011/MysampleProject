package org.sample;

import java.util.Date;

import org.baseclass.BaseClass;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.pom.*;

public class Adact_Base extends BaseClass {
	
	public static WebDriver driver;
	@BeforeClass
	public static void beforeClass() {
		launchBrowser("chrome");
		//implicitlyWait(20);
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
//	@Test
//	public void test1() throws InterruptedException {
//		//registration
//		urlLaunch("https://adactinhotelapp.com/");
//		Adact_reg reg = new Adact_reg();
//		click(reg.RegBtn());
//		sendKeys(reg.UserName(), "Bharthee");
//		sendKeys(reg.Password(), "123456");
//		sendKeys(reg.ConfirmPassword(), "123456");
//		sendKeys(reg.FullName(), "bharthi");
//		sendKeys(reg.Email(), "bharathi.r278@gmail.com");
//		Thread.sleep(7000);
//		click(reg.Terms());
//		click(reg.SubmitBtn());
//		click(reg.LoginBtn());
//		System.out.println("Testcase 1 executed successfully");	
//	}
	@Test
	public void test2() {
		//login
		urlLaunch("https://adactinhotelapp.com/");
		AdactLogin l = new AdactLogin();
		sendKeys(l.uName(), "Bharthee");
		sendKeys(l.pass(), "123456");
		click(l.loginBtn());
		System.out.println("Testcase 2 executed successfully");	

	}
	@Test
	public void test3() {
		//search hotel
		SearchHotel sh = new SearchHotel();
		selectByIndex(sh.searchLocation(),4);
		selectByIndex(sh.searchHotel(), 2);
		selectByIndex(sh.roomType(), 3);
		selectByIndex(sh.noofRooms(),1);
		sendKeys(sh.checkIn(), "18/11/2025");
		sendKeys(sh.checkOut(), "20/11/2025");
		selectByIndex(sh.adult(), 2);
		selectByIndex(sh.child(), 0);
		click(sh.submitBtn());
		System.out.println("Testcase 3 executed successfully");
		
	}
	@Test
	public void test4() throws InterruptedException {
		//Select hotel
		SelectHotel sel = new SelectHotel();
		click(sel.selectHotel());
		click(sel.continueBtn());
		Thread.sleep(4000);	
		System.out.println("Testcase 4 executed successfully");

	}
	@Test
	public void text5() {
		//book hotel
		BookHotel b = new BookHotel();
		sendKeys(b.firstName(), "Rishi");
		sendKeys(b.lastName(), "Dinesh");
		sendKeys(b.address(), "Chennai");
		sendKeys(b.creditNum(), "12345678912345");
		selectByIndex(b.ccType(), 2);
		selectByIndex(b.expMonth(),3);
		selectByIndex(b.expYear(), 9);
		sendKeys(b.cvv(), "213");
		click(b.bookBtn());
		System.out.println("Testcase 5 executed successfully");
		
	}
	
	@Test
	public void test6() throws InterruptedException {
		// printing order no
		ConfirmPage cp = new ConfirmPage();
		Thread.sleep(6000);
		String order = getAttribute(cp.orderPrint());
		System.out.println("Booking order no: "+order);
		Thread.sleep(6000);
		System.out.println("Testcase 6 executed successfully");
	}
		
	}
