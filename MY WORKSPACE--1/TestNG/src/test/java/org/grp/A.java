package org.grp;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class A {
	@Test(groups="smoke")
	private void testA1() {
		System.out.println("A1");
	}
	@Test(groups="sanity")
	private void testA2() {
		System.out.println("A2");
	}
	@Test(groups="regression")
	private void testA3() {
		System.out.println("A3");
	}
	@Test
	private void testA4() {
		System.out.println("A4");
	}
	@Test(groups="smoke")
	private void testA5() {
		System.out.println("A5");
	}
	@Test(groups="smoke")
	private void testA6() {
		System.out.println("A6");
	}
	@Test(groups="sanity")
	private void testA7() {
		System.out.println("A7");
	}
	@Test(groups="regression")
	private void testA8() {
		System.out.println("A8");
	}

}
