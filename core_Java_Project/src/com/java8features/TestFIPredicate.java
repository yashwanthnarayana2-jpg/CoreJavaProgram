package com.java8features;

import java.util.function.Predicate;
//predicate<T>->boolean -test(T,t)
public class TestFIPredicate {

	public static void main(String[] args) {
		System.out.println("********even/odd********");
		 Predicate<Integer> p=(i)->i%2==0;
		 System.out.println(p.test(10));
		 System.out.println(p.test(9));
		 System.out.println("*********String********");
		 Predicate<String> ps=(s)->s.length()>5;
		 System.out.println(ps.test("java is simple"));
	}

}
