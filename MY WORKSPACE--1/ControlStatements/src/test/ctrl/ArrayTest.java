package test.ctrl;

import java.util.Scanner;

public class ArrayTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] number = new int[5];
		number[0] = sc.nextInt();
		number[1] =sc.nextInt();
		number[2] =sc.nextInt();
		number[3] =sc.nextInt();
		number[4] = sc.nextInt();
		System.out.println(number[0]+number[1]+number[2]+number[3]+number[4]);
		
		
	}

}
