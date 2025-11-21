package test.ctrl;

import java.util.Scanner;

public class Test4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int m1 = sc.nextInt();
		int m2 = sc.nextInt();
		int m3 = sc.nextInt();
		int m4 = sc.nextInt();
		int m5 = sc.nextInt();
		int average = (m1+m2+m3+m4+m5)/5;
		if (average<35) {
			System.out.println("Additional class is required");
		}
		else {
			System.out.println("You are good to go");
		}
		}

}
