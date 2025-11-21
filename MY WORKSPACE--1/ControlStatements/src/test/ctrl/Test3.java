package test.ctrl;

import java.util.Scanner;

public class Test3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int score = sc.nextInt();
		if(score == 50) {
			System.out.println("You need to improve");
		}
		if(score>50 && score<70) {
			System.out.println("Good job");
		}
		if(score>70) {
			System.out.println("Excellent performance");
		}
	}

}
