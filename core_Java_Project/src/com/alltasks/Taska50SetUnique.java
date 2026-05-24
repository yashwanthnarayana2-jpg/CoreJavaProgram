package com.alltasks;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Taska50SetUnique {

	public static void main(String[] args) {
		 Set<Integer> s= new LinkedHashSet<>();
		 s.add(10);
		 s.add(20);
		 s.add(30);
		 s.add(40);
		 s.add(50);
		 Set<Integer> s1= new TreeSet<>();
		 s1.add(10);
		 s1.add(20);
		 s1.add(60);
		 s1.add(70);
		 s1.add(80);
		 s.retainAll(s1);
		 System.out.println(s);
		 
		 
	}
}
