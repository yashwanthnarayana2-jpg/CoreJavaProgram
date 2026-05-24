package com.java8features.stream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream1 {

	public static void main(String[] args) {
		 List<Integer>l=Arrays.asList(10,20,30,50,90,70);
		 
		List<Integer>l1= l.stream()
		 .filter(i->i%2==0)
		 .sorted()
		 .collect(Collectors.toList());
		 l1.forEach(System.out::println);
		 
	}
}
