package org.sample;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class sample {
	
	@BeforeClass
	private void beforeClass() {
		System.out.println("Before class");
	}
	@BeforeMethod
	private void beforeMethod() {
		System.out.println("Before Method");
	}
	@AfterClass
	private void afterClass() {
		System.out.println("After class");
	}
	@AfterMethod
	private void afterMethod() {
		System.out.println("After method");
	}
	@Test
	private void test1() {
		System.out.println("Testcase 1");
	}
	@Test 
	private void test2() {
		System.out.println("Testcase 2");
	}
	@Test(priority=1)
	private void test3() {
		System.out.println("Testcase 3");
	}

}
