package org.Test4;

public class A extends B{
	public A() {
		super(12);
		System.out.println("Default cons..");
	}
	public static void main(String[] args) {
		A a=new A();
	}

}
