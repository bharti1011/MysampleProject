package org.test;

import java.util.ArrayList;
import java.util.List;

public class Test8 {
	public static void main(String[] args) {
		List<Integer> li = new ArrayList<>();
		li.add(105);
		li.add(205);
		li.add(305);
		li.add(405);
		li.add(505);
		li.add(605);
		li.add(705);
		li.add(805);
		int index=0;
		//enhanced for loop
		for(int value : li) {
			
			System.out.println("Index value of" + index + ":" +value);
			index++;
		}

	}

}
