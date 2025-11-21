package test.ctrl;

import java.util.Scanner;

public class Test7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a =sc.nextInt();
		int b = sc.nextInt();
		String result = (a>b)?"a is greater":"b is greater";
		System.out.println(result);
	}

}
