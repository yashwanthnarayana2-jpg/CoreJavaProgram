package com.collection;
import java.util.NavigableSet;
import java.util.TreeSet;

public class TestNavigableSet {

	public static void main(String[] args) {
		NavigableSet<Integer> ss = new TreeSet<>();
		 ss.add(9);
		 ss.add(4);
		 ss.add(5);
		 ss.add(7);
		 ss.add(5);
		 ss.add(2);
		 System.out.println(ss);
		 System.out.println(ss.lower(4));//ele>4
		 System.out.println(ss.higher(7));//7<ele
		 System.out.println(ss.ceiling(6));//6<=ele
		 System.out.println(ss.floor(8));//ele=>8
		 System.out.println(ss.reversed());
		 
		 
	}
}
