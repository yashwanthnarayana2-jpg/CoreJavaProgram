package com.java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class TestJ8Predicate1 {
	public static void main(String[] args) {
		List<String> list = new ArrayList<>(Arrays.asList("a", "b", "c"));
		Predicate<String> p1 = s -> s.equals("a");
		Predicate<String> p2 = s -> s.equals("b");
		for (String l : list) {
			if (p1.or(p2).test(l)) {
				System.out.println(l);
			}

		}
		System.out.println("***********************************");
		for (String l : list) {
			if (p1.and(p2).test(l)) {
				System.out.println(l);
			}

		}
		System.out.println("***********************************");
		for (String l : list) {
			if (p1.or(p2).negate().test(l)) {
				System.out.println(l);
			}
		}

	}
}