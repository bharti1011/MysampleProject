package org.grp;

import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class B {
	@Test(groups="smoke")
	private void testB1() {
		System.out.println("B1");
	}
	@Test(groups="sanity")
	private void testB2() {
		System.out.println("B2");
	}
	@Test(groups="regression")
	private void testB3() {
		System.out.println("B3");
	}
	@Test
	private void testB4() {
		System.out.println("B4");
	}

}
