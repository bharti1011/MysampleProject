package org.emp;

public class Employee {
	private void empID() {
		System.out.println("Employee ID is 12345");
	}
	private void empName() {
		System.out.println("Employee name is rishi");

	}
	private void empDob() {
		System.out.println("Employee DOB is 24/09/2018");

	}
	private void empPhone() {
		System.out.println("Employee Phone number is 1234567890");

	}
	private void empEmail() {
		System.out.println("Employee Email is rishi24@gmail.com");

	}
    private void empAddress() {
		System.out.println("Employee address is chennai");

	}
	public static void main(String[] args) {
		Employee e=new Employee();
		e.empID();
		e.empName();
		e.empDob();
		e.empPhone();
		e.empEmail();
		e.empAddress();
	}
}

