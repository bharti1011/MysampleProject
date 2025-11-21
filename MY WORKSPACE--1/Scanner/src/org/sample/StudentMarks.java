package org.sample;
import java.util.Scanner;
public class StudentMarks {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Scanner s1=new Scanner(System.in);
		System.out.println("Enter the Student ID");
		short studentId =s.nextShort();
		System.out.println("student ID is "+studentId);
		System.out.println("Enter the Student Name");
		String studentName =s.next();
		System.out.println("Student Name is "+studentName);
		System.out.println("Enter the Mark 1");
		short mark1 =s.nextShort();
		System.out.println("Mark1 is "+mark1);
		System.out.println("Enter the Mark 2");
		short mark2 =s.nextShort();
		System.out.println("Mark2 is "+mark2);
		System.out.println("Enter the Mark 3");
		short mark3=s.nextShort();
		System.out.println("Mark3 is "+mark3);
		System.out.println("Enter the Mark 4");
		short mark4 =s.nextShort();
		System.out.println("Mark4 is "+mark4);
		System.out.println("Enter the Mark 5");
		short mark5 =s.nextShort();
		System.out.println("Mark5 is "+mark5);
		//Total & average
		
		int total=mark1+mark2+mark3+mark4+mark5;
		double average=total/5;
		//display result
		
		System.out.println("Total marks = "+total);
		System.out.println("Average = "+average);
	}
}
