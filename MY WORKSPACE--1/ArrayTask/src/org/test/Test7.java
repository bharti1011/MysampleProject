package org.test;

import java.util.ArrayList;
import java.util.List;

public class Test7 {
	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(105);
		li.add(205);
		li.add(305);
		li.add(405);
		li.add(505);
		li.add(605);
		for(int i=0;i<=li.size()-1;i++) {
			System.out.println("Element index:" +i + ":" + li.get(i));
		}
		
		
		
	}

}
