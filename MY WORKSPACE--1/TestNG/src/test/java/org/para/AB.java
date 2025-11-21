package org.para;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class AB {
	@Parameters({"username","password"})
	@Test
	private void test1(String name, String pass) {
		System.out.println(name);
		System.out.println(pass);
		System.out.println("Testcase 1 executed successfully");
	}
	
	@Parameters("password")
	@Test
	private void test2(String pass) {
		System.out.println(pass);
		System.out.println("Testcase 2 executed successfully");
	}

}
