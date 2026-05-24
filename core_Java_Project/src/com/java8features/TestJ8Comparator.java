package com.java8features;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestJ8Comparator {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 10, 30, 60, 90, 50, 3, 90, 3);
		System.out.println("List:"+list);
		// Asc
		Comparator<Integer> c = (o1, o2) -> {
			return o1 < o2 ? -1 : o1 > o2 ? 1 : 0;
		};
		Collections.sort(list, c);
		System.out.println("Ascending order:"+list);
		 
		// Desc
		Comparator<Integer> c1 = (o1, o2) -> {
			return o1 < o2 ? 1 : o1 > o2 ? -1 : 0;
		};
		Collections.sort(list, c1);
		System.out.println("descending order:"+list);
		 
	}

}
