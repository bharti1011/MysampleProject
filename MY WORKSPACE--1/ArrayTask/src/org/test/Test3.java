package org.test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Test3 {
	public static void main(String[] args) {
		int a[]={10,10,20,50,60,80,60,50};
		List<Integer> li = new ArrayList<>();
		li.removeAll(li);
		System.out.println(a);
	}

}
