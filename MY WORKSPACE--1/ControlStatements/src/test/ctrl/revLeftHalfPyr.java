package test.ctrl;

import java.util.Scanner;

public class revLeftHalfPyr {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the input for n:");
		int n=scan.nextInt();
		for (int i=1;i<=n;i++) {
			//leading spaces
			for(int j=1;j<=i-1;j++) {
				System.out.print(" ");
			}
			//printing stars
			for(int j=1;j<=n;j--) {
				System.out.print("*");
			}
			System.out.println();
			
		}
	}

}
