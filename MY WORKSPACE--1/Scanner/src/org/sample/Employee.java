package org.sample;
import java.util.Scanner;
public class Employee {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the Employee ID");
		short empId =s.nextShort();
		System.out.println("Employee ID is "+empId);
		System.out.println("Enter the Employee Name");
		String empName =s.next();
		System.out.println("Employee Name is "+empName);
		System.out.println("Enter the Employee Email");
		String email =s.next();
		System.out.println("Employee Email is "+email);
		System.out.println("Enter the Employee phone number");
		long empPhone =s.nextLong();
		System.out.println("Employee phone number is "+empPhone);
		System.out.println("Enter the Employee Salary");
		float salary =s.nextFloat();
		System.out.println("Employee ID is "+salary);
		System.out.println("Enter the Employee gender");
		String gender =s.next();
		System.out.println("Employee ID is "+gender);
		System.out.println("Enter the Employee city");
		String city =s.next();
		System.out.println("Employee ID is "+city);
		
		
	}

}
