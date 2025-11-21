package org.Const;

public class A {
	public A() {
		this("JAVA");
		System.out.println("Default const..");
	}

	public A(int a) {
		this(3456.5678f);
		System.out.println("id");
	}
	public A(String name) {
		this(12);
		System.out.println(name);
	}
	public A(float sal) {
		System.out.println(sal);
	}
	public static void main(String[] args) {
		A a = new A();
	}
	

}
