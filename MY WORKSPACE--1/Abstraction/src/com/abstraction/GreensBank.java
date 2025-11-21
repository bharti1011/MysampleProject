package com.abstraction;

public class GreensBank implements RbiBank, SbiBank {
	public void salary() {
		System.out.println("Salary is 5%");
	}
public void savings() {
}
public void current() {
	System.out.println("Current is 6%");
}
public void fixed() {
	System.out.println("Fixed is 10%");
}
private void deposit() {
	System.out.println("Deposit is 8%");
}
public static void main(String[] args) {
	GreensBank g=new GreensBank();
	g.salary();
	g.current();
	g.fixed();
	g.deposit();
	g.savings();
	System.out.println();
	
	RbiBank r=new GreensBank();
	r.current();
	r.fixed();
	r.savings();
	System.out.println();
	
	SbiBank s=new GreensBank();
	s.salary();
	s.savings();
}

}
