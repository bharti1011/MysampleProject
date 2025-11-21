package test.ctrl;

import java.util.Scanner;

public class TableInput {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the table number you want me to print:");
		int table = scan.nextInt();
		
		for(int i=1;i<=10;i++) {
			System.out.println(i + "*table=" + i*table);
				
			}
		}
		
	}
