package org.suite;

import org.junit.Test;

import org.junit.Assert;
public class A {
	@Test
	public void Test1() {
		System.out.println("Test A1");
	}
	@Test
	public void Test2() {
		Assert.assertTrue("Verify username", false);
		System.out.println("Test A2");
	}

}
