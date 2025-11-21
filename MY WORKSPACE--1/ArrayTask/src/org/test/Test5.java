package org.test;

import java.util.ArrayList;
import java.util.List;

public class Test5 {
	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(10);
		li.add(20);
		li.add(30);
		li.add(90);
		li.add(10);
		li.add(10);
		li.add(10);
		li.add(40);
		li.add(50);

		int findex = li.indexOf(10);
		System.out.println(findex);
		int lindex = li.lastIndexOf(10);
		System.out.println(lindex);
		int index = li.indexOf(50);
		System.out.println(index);


		
		
		
		
	}

}
