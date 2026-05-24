package com.java8features.stream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStream6 {
	public static void main(String args[]) {
		List<List<String>> lls = Arrays.asList(Arrays.asList("1", "2"), Arrays.asList("2", "9"),
				Arrays.asList("4", "10", "78"), Arrays.asList("1"));
		List<String> s1=lls.stream().flatMap(List::stream).collect(Collectors.toList());
		s1.forEach(System.out::println);
	}

}
