package org.sample;

import java.util.Date;

import org.base.BaseClass;
import org.openqa.selenium.support.PageFactory;
import org.pom.LoginPage;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SampleLogin extends BaseClass {
	public SampleLogin() {
		PageFactory.initElements(driver, this);	}
	@BeforeClass
	private void beforeClass() {
		System.out.println("Before class");
	}
	@BeforeMethod
	private void beforeMethod() {
		Date d = new Date();
		System.out.println("Starting time: "+d);
	}
	@AfterClass
	private void afterClass() {
		System.out.println("After class");
	}
	@AfterMethod
	private void afterMethod() {
		Date d = new Date();
		System.out.println("Ending time: "+d);
	}
//	@Test
//	private void test1() {
//		//registration
//		System.out.println("Registration successful");
//	}
	
	@Test
	private void test2() {
		//login
		//Hard asset --> static methods
		urlLaunch("https://www.facebook.com/");
		String url = getCurrentUrl();
		boolean con = url.contains("facebook");
		LoginPage l = new LoginPage();
		sendKeys(l.getTxtuser(), "Rishi");
		String att = getAttribute(l.getTxtuser());
		Assert.assertEquals(att, "Rishi","verify username");
		sendKeys(l.getTextpass(), "123456");
		String att1 = getAttribute(l.getTextpass());
		Assert.assertEquals(att1, "123456", "Verfiy password");
		click(l.getLoginBtn());
		String url1 = getCurrentUrl();
		boolean con1 = url1.contains("two");
		Assert.assertTrue(con1, "verify loginbutton");
		System.out.println("Login successful");
		
	}

}
