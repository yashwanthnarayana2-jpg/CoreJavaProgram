package com.java8features.stream;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public class TestStream4 {

	public static void main(String[] args) {
		Set<Integer>s=new HashSet<>(Arrays.asList(10,20,40,50,60,70));
		int sum= s.stream()
		 .sorted()
		 .reduce(0,Integer::sum);
        System.out.println(sum);
	}

}
