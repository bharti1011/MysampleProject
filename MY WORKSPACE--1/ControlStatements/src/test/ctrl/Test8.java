package test.ctrl;

import java.util.Scanner;

public class Test8 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number1");
		int a = sc.nextInt();
		System.out.println("Enter number2");
		int b = sc.nextInt();
		
		for(int i=a;i<=b;i++) {
			System.out.println(i);
		}
	
	}

}
