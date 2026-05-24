package com.collection;
import java.util.SortedSet;
import java.util.TreeSet;

//SortedSort
public class TestSortedSet {

	public static void main(String[] args) {
		 SortedSet<Integer> ss = new TreeSet<>();
		 ss.add(9);
		 ss.add(4);
		 ss.add(5);
		 ss.add(7);
		 ss.add(5);
		 ss.add(2);
		  
		 System.out.println(ss.first());
		 System.out.println(ss.last());
		 System.out.println(ss.headSet(5));//5 exclusive<++
		 System.out.println(ss.tailSet(5));//5 inclusive 5<++
		 System.out.println(ss.subSet(4, 7));//4 inc ,7 excl
		 System.out.println(ss);//asc order
		 System.out.println(ss.reversed());//desc order

	}

}
