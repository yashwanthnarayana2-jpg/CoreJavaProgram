package com.alltasks;
import java.util.HashSet;
import java.util.Set;

public class Taska50SetCompareSet {

	public static void main(String[] args) {
		 Set<Integer> s=new HashSet<>();
		 s.add(4);
		 s.add(5);
		 s.add(6);
		 s.add(8);
		 s.add(7);
		 Set<Integer> s1=new HashSet<>();
		 s1.add(14);
		 s1.add(15);
		 s1.add(6);
		 s1.add(18);
		 s1.add(7);
        s.removeAll(s1);
        System.out.println(s);
	}

}
