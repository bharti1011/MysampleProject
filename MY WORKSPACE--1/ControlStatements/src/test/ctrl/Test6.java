package test.ctrl;

import java.util.Scanner;

public class Test6 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter your salary");
	int salary = sc.nextInt();
	System.out.println("Enter your age");
	int age = sc.nextInt();
	
	if(salary>=20000 || age<=25) {
		System.out.println("Enter the required loan amount");
		int loan = sc.nextInt();
		
		if(loan<=50000) {
			System.out.println("You are eligible for loan");	
		}
		else {
			System.out.println("Maximum loan amount is 50000");
		}
	}
	
}
}
