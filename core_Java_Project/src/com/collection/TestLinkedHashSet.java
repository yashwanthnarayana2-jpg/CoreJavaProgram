package com.collection;

import java.util.LinkedHashSet;
import java.util.Set;

public class TestLinkedHashSet {

	public static void main(String[] args) {
		Set<Integer> s = new LinkedHashSet<>();
		//preserved order
		s.add(10);
		s.add(20);
		s.add(30);
		s.add(60);
		s.add(50);
    System.out.println(s);

	}

}
