package org.Amazon.Test.Login;

public class Employee {
	public void empID() {
		System.out.println("Employee ID is 123");
	}
	public void empName() {
		System.out.println("Employee name is Rishi");
	}
	public static void main(String[] args) {
		Employee e=new Employee();
		e.empID();
		e.empName();
		Company c1=new Company();
		c1.compId();
		c1.compName();
	}
}
