package org.Amazon.Test.Login;

public class Company {
	public void compId() {
		System.out.println("company ID is KLN");
	}
	public void compName() {
		System.out.println("Company Name is Amazon");
	}
	public static void main(String[] args) {
		Company c=new Company();
		c.compId();
		c.compName();
		c.compId();
		c.compId();
	}

}
