package org.suite;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class B {
	@Test
	private void testB1() {
		Assert.assertTrue(false, "verify username");
		System.out.println("Test B1");
	}
	@Test
	private void testB2() {
		System.out.println("Test B2");
	}
	@Test
	private void testB3() {
		System.out.println("Test B3");
	}

}
