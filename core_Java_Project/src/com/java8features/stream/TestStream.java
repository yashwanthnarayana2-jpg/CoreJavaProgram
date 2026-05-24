package com.java8features.stream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream {

	public static void main(String[] args) {
		 List<Integer> l=Arrays.asList(10,34,67,89,45,56,34,46);
		List<Integer>l1= l.stream()
		  .filter(i->i%2==0)
		  .collect(Collectors.toList());
       System.out.println(l1);
	}

}
