package org.sample;
import java.util.Scanner;
public class Student {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the Student ID");
		short studentId=s.nextShort();
		System.out.println("Student ID is "+studentId);
		System.out.println("Enter the student name");
		String studentName=s.next();
		System.out.println("Student name is "+studentName);
		System.out.println("Enter the Student Email");
		String studentEmail=s.next();
		System.out.println("Student Email is "+studentEmail);
		System.out.println("Enter the Student phone no");
		long studentPhone=s.nextLong();
		System.out.println("Student phone no is "+studentPhone);
		System.out.println("Enter the student Department");
		String dept=s.next();
		System.out.println("Student Department is "+dept);
		System.out.println("Enter the student Gender");
		String gender=s.next();
		System.out.println("Student gender is "+gender);
		System.out.println("Enter the student city");
		String city=s.next();
		System.out.println("Student city is "+city);
	
		
	}

}
