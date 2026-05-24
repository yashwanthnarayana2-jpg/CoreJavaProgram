package com.java8features;
import java.util.function.BiFunction;
public class TestJ8BiFunction {

	public static void main(String[] args) {
		 BiFunction<String,String,String> f=(s1,s2)->s1.concat(s2);
		 System.out.println(f.apply("yashu ", " bru"));
		 System.out.println(f.apply("Brother ", "Sister"));

	}
}
