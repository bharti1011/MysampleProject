package test.ctrl;

import java.util.Scanner;

public class LeftHalfPyr {
public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter the input for n:");
	int n=scan.nextInt();
	for (int i=1;i<=n;i++) {
		//leading spaces
		for(int j=1;j<=n-i;j++) {
			System.out.print(" ");
		}
		for(int k=1;k<=i;k++) {
			System.out.print("*");
		}
		System.out.println();
	}
}
}
