package com.java8features;
import java.util.function.BiPredicate;

public class TestJ8BiPredicate {

	public static void main(String[] args) {
		BiPredicate<Integer,Integer> b=(i1,i2)->i1*i2>100;
		System.out.println(b.test(10,20));
		System.out.println(b.test(1,20));
	
		BiPredicate<String,String> s=(s1,s2)->s1.equals(s2);
		System.out.println(s.test("ay","ay"));
		System.out.println(s.test("ay","ayaa"));
		
		
	}

}
