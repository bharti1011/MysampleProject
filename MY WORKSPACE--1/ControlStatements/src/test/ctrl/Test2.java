package test.ctrl;

import java.util.Scanner;

public class Test2 {
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int a = sc.nextInt();
	if (a%3==0 && a%5==0){
		System.out.println("Number is divisible by both 3 & 5");
	}
	else {
		System.out.println("Number is not divisible by 3 & 5");
	}
	}		
}
