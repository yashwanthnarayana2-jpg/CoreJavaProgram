package com.java8features;
import java.util.function.BiConsumer;

public class TestJ8BiConsumer {

	public static void main(String[] args) {
		BiConsumer<String, Integer> c = (name, age) -> {
			System.out.println(name);
			System.out.println(age);
		};
		BiConsumer<String, Integer> c1 = (name, no) -> {
			System.out.println(name+"-"+no);
			 
		};
		c.accept("Surya", 18);
		c1.accept("batch",68);
	}

}
