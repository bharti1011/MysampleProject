package org.suite;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class A {
	@Test
	private void testA1() {
		System.out.println("Test A1");
	}
	@Test
	private void testA2() {
		Assert.assertTrue(false, "Verify password");
		System.out.println("Test A2");
	}
	@Test
	private void testA3() {
		System.out.println("Test A3");
	}

}
